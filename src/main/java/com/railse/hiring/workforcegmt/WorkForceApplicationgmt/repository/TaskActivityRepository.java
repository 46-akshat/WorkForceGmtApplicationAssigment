package com.railse.hiring.workforcegmt.WorkForceApplicationgmt.repository;

import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.TaskActivity;

import java.util.List;

public interface TaskActivityRepository {
    TaskActivity save(TaskActivity activity);
    List<TaskActivity> findByTaskId(Long taskId);


}
