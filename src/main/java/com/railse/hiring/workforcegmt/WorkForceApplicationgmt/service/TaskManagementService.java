package com.railse.hiring.workforcegmt.WorkForceApplicationgmt.service;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.dto.*;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.Priority;

import java.util.List;


public interface TaskManagementService {
    List<TaskManagementDto> createTasks(CreateTaskRequest request);
    List<TaskManagementDto> updateTasks(UpdateTaskRequest request);
    String assignByReference(AssignByReferenceRequest request);
    List<TaskManagementDto> fetchTasksByDate(TaskFetchByDateRequest request);

    TaskManagementDto findTaskById(Long id);

    TaskManagementDto updateTaskPriority(UpdatePriorityRequest updatePriorityRequest);
     List<TaskManagementDto> findTasksByPriority(Priority priority);
     void addComment(Long taskId,String comment,Long userId);
    }


