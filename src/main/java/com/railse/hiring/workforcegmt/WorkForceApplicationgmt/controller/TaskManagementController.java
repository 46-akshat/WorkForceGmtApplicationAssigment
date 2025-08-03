package com.railse.hiring.workforcegmt.WorkForceApplicationgmt.controller;

import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.TaskManagement;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.Priority;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.response.Response;

import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.dto.*;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.repository.TaskRepository;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.service.TaskManagementService;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/task-mgmt")
public class TaskManagementController {


    private final TaskManagementService taskManagementService;

    private final TaskRepository taskRepository;


    public TaskManagementController(TaskManagementService taskManagementService, TaskRepository taskRepository) {
        this.taskManagementService = taskManagementService;
        this.taskRepository = taskRepository;
    }


    @GetMapping("/{id}")
    public Response<TaskManagementDto> getTaskById(@PathVariable Long id) {
        return new Response<>(taskManagementService.findTaskById(id));
    }

    @GetMapping("/all-tasks")
    public List<TaskManagement> getAllTasks() {
        return taskRepository.findAll(); // Assuming your repo has a findAll() method
    }

    @PostMapping("/create")
    public Response<List<TaskManagementDto>> createTasks(@RequestBody CreateTaskRequest request) {
        return new Response<>(taskManagementService.createTasks(request));
    }


    @PostMapping("/update")
    public Response<List<TaskManagementDto>> updateTasks(@RequestBody UpdateTaskRequest request) {
        return new Response<>(taskManagementService.updateTasks(request));
    }


    @PostMapping("/assign-by-ref")
    public Response<String> assignByReference(@RequestBody AssignByReferenceRequest request) {
        return new Response<>(taskManagementService.assignByReference(request));
    }


    @PostMapping("/fetch-by-date/v2")
    public Response<List<TaskManagementDto>> fetchByDate(@RequestBody TaskFetchByDateRequest request) {
        return new Response<>(taskManagementService.fetchTasksByDate(request));
    }

    @PutMapping("/update-priority")
    public Response<TaskManagementDto> updatePriority(@RequestBody UpdatePriorityRequest request) {
        TaskManagementDto updatedtasks = taskManagementService.updateTaskPriority(request);
        return new Response<>(updatedtasks);
    }

    @GetMapping("/priority/{priority}")
    public Response<List<TaskManagementDto>> findTasksByPriority(@PathVariable Priority priority) {
        List<TaskManagementDto> tasks = taskManagementService.findTasksByPriority(priority);
        return new Response<>(tasks);
    }

    @PostMapping("/{taskId}/comments")
    public ResponseEntity<Void> addComment(@PathVariable Long taskId, @RequestBody AddCommentRequest request) {
        taskManagementService.addComment(taskId, request.getComment(), request.getUserId());
        return ResponseEntity.ok().build();
    }
}



