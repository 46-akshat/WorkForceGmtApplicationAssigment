package com.railse.hiring.workforcegmt.WorkForceApplicationgmt.service.impl;

import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.exception.ResourceNotFoundException;

import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.dto.*;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.mapper.ITaskManagementMapper;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.TaskActivity;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.TaskManagement;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.ActivityType;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.Priority;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.Task;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.TaskStatus;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.repository.TaskActivityRepository;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.repository.TaskRepository;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.service.TaskManagementService;

import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class TaskManagementServiceImpl implements TaskManagementService {


    private final TaskRepository taskRepository;
    private final ITaskManagementMapper taskMapper;

    private final TaskActivityRepository activityRepository;


    public TaskManagementServiceImpl(TaskRepository taskRepository, ITaskManagementMapper taskMapper,TaskActivityRepository activityRepository) {
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
        this.activityRepository=activityRepository;
    }


    @Override
    public TaskManagementDto findTaskById(Long id) {
        TaskManagement task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        List<TaskActivity> activities=activityRepository.findByTaskId(id);
        activities.sort(Comparator.comparing(TaskActivity::getTimestamp));
        TaskManagementDto taskDto=taskMapper.modelToDto(task);
        List<TaskActivityDto> activityDtos=taskMapper.activityModelListToDtoList(activities);
        taskDto.setActivityHistory(activityDtos);
        return taskDto;
    }


    @Override
    public List<TaskManagementDto> createTasks(CreateTaskRequest createRequest) {
        List<TaskManagement> createdTasks = new ArrayList<>();
        for (CreateTaskRequest.RequestItem item : createRequest.getRequests()) {
            TaskManagement newTask = new TaskManagement();
            newTask.setReferenceId(item.getReferenceId());
            newTask.setReferenceType(item.getReferenceType());
            newTask.setTask(item.getTask());
            newTask.setAssigneeId(item.getAssigneeId());
            newTask.setPriority(item.getPriority());
            newTask.setTaskDeadlineTime(item.getTaskDeadlineTime());
            newTask.setStatus(TaskStatus.ASSIGNED);
            newTask.setDescription("New task created.");
            createdTasks.add(taskRepository.save(newTask));
            logActivity(newTask.getId(),"Task created and assigned:",item.getUserId());
        }


        return taskMapper.modelListToDtoList(createdTasks);
    }
  public void addComment(Long taskId,String comment,Long userId){
        taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task Not Found  with id:" +taskId));
        createcommentactivity(taskId,comment,userId);
  }
    private void logActivity(Long taskid,String description,Long userId) {
        TaskActivity activity=new TaskActivity();
        activity.setTaskId(taskid);
        activity.setType(ActivityType.HISTORY);
        activity.setDescription(description);
        activity.setUserId(userId);
        activity.setTimestamp(LocalDateTime.now());
        activityRepository.save(activity);

    }

    private void createcommentactivity(Long taskId,String description,Long userId){
        TaskActivity activity=new TaskActivity();
        activity.setTaskId(taskId);
        activity.setType(ActivityType.COMMENT);
        activity.setDescription(description);
        activity.setUserId(userId);
        activity.setTimestamp(LocalDateTime.now());
        activityRepository.save(activity);
    }


    @Override
    public List<TaskManagementDto> updateTasks(UpdateTaskRequest updateRequest) {
        List<TaskManagement> updatedTasks = new ArrayList<>();
        for (UpdateTaskRequest.RequestItem item : updateRequest.getRequests()) {
            TaskManagement task = taskRepository.findById(item.getTaskId())
                    .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + item.getTaskId()));


            if (item.getTaskStatus() != null) {
                task.setStatus(item.getTaskStatus());
                logActivity(task.getId(),"Status changed to:" +item.getTaskStatus(),item.getUserId());
            }
            if (item.getDescription() != null) {
                task.setDescription(item.getDescription());
            }
            updatedTasks.add(taskRepository.save(task));
        }
        return taskMapper.modelListToDtoList(updatedTasks);
    }


    @Override
    public String assignByReference(AssignByReferenceRequest request) {
        List<Task> applicableTasks = Task.getTasksByReferenceType(request.getReferenceType());
        List<TaskManagement> existingTasks = taskRepository.findByReferenceIdAndReferenceType(request.getReferenceId(), request.getReferenceType());


        for (Task taskType : applicableTasks) {
            List<TaskManagement> tasksOfType = existingTasks.stream()
                    .filter(t -> t.getTask() == taskType && t.getStatus() != TaskStatus.COMPLETED)
                    .collect(Collectors.toList());


            // BUG #1 is here. It should assign one and cancel the rest.
            // Instead, it reassigns ALL of them.
//            if (!tasksOfType.isEmpty()) {
////                for (TaskManagement taskToUpdate : tasksOfType) {
////                    taskToUpdate.setAssigneeId(request.getAssigneeId());
////                    taskRepository.save(taskToUpdate);
////                }

            for(TaskManagement oldtask:tasksOfType){
                oldtask.setStatus(TaskStatus.CANCELLED);
                 taskRepository.save(oldtask);
                 logActivity(oldtask.getId(), "Task cancelled due to reassignment.",request.getUserId());
                 }
            TaskManagement newTask = new TaskManagement();
                newTask.setReferenceId(request.getReferenceId());
               newTask.setReferenceType(request.getReferenceType());
               newTask.setTask(taskType);
               newTask.setAssigneeId(request.getAssigneeId());
               newTask.setStatus(TaskStatus.ASSIGNED);
               taskRepository.save(newTask);
               logActivity(newTask.getId(), "Task created by reassigment.", request.getUserId());
//
//                if(tasksOfType.size()>1){
//                    for(int i=1;i<tasksOfType.size();i++){
//                        TaskManagement taskToCancel=tasksOfType.get(i);
//                        taskToCancel.setStatus(TaskStatus.CANCELLED);
//                        taskRepository.save(taskToCancel);
//                    }
//                }
//
//            } else {
//                // Create a new task if none exist
//                TaskManagement newTask = new TaskManagement();
//                newTask.setReferenceId(request.getReferenceId());
//                newTask.setReferenceType(request.getReferenceType());
//                newTask.setTask(taskType);
//                newTask.setAssigneeId(request.getAssigneeId());
//                newTask.setStatus(TaskStatus.ASSIGNED);
//                taskRepository.save(newTask);
//            }
        }
        return "Tasks assigned successfully for reference " + request.getReferenceId();
    }


    @Override
    public List<TaskManagementDto> fetchTasksByDate(TaskFetchByDateRequest request) {
        List<TaskManagement> tasks = taskRepository.findByAssigneeIdIn(request.getAssigneeIds());


        // BUG #2 is here. It should filter out CANCELLED tasks but doesn't.
        List<TaskManagement> filteredTasks = tasks.stream()
                .filter(task ->{
                    boolean active=task.getStatus()!=TaskStatus.CANCELLED && task.getStatus()!=TaskStatus.COMPLETED;
                    boolean isinDateRange= task.getTaskDeadlineTime()<= request.getEndDate();
                    // This logic is incomplete for the assignment.
                    // It should check against startDate and endDate.
                    // For now, it just returns all tasks for the assignees.
                    return active && isinDateRange;
                })
                .collect(Collectors.toList());


        return taskMapper.modelListToDtoList(filteredTasks);
    }

    @Override
    public TaskManagementDto updateTaskPriority(UpdatePriorityRequest request){
        TaskManagement task=taskRepository.findById(request.getTaskId())
                .orElseThrow(() -> new ResourceNotFoundException("Task not found  with id:" +request.getTaskId()));
        task.setPriority(request.getNewPriority());
        taskRepository.save(task);
        logActivity(task.getId(),"Priority changed to " +request.getNewPriority(),request.getUserId());

        return  taskMapper.modelToDto(task);
    }

    @Override
    public List<TaskManagementDto> findTasksByPriority(Priority priority){
        List<TaskManagement> tasks=taskRepository.findByPriority(priority);

        return taskMapper.modelListToDtoList(tasks);
    }
}



