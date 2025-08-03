package com.railse.hiring.workforcegmt.WorkForceApplicationgmt.repository;

import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.dto.TaskManagementDto;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.TaskManagement;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.Priority;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.TaskStatus;



import java.util.List;
import java.util.Optional;
public interface TaskRepository {
    Optional<TaskManagement> findById(Long id);
    TaskManagement save(TaskManagement task);
     List<TaskManagement> findAll();
    List<TaskManagement> findByReferenceIdAndReferenceType(Long referenceId, com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.ReferenceType referenceType);

    List<TaskManagement> findByReferenceIdAndStatus(Long referenceId,TaskStatus status);
    List<TaskManagement> findByAssigneeIdIn(List<Long> assigneeIds);
    List<TaskManagement> findByPriority(Priority priority);

}
