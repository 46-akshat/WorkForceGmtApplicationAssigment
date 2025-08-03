package com.railse.hiring.workforcegmt.WorkForceApplicationgmt.dto;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.Priority;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.ReferenceType;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.Task;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.TaskStatus;
import lombok.Data;

import java.util.List;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class TaskManagementDto {
    private Long id;
    private Long referenceId;
    private ReferenceType referenceType;
    private Task task;
    private String description;
    private TaskStatus status;
    private Long assigneeId;
    private Long taskDeadlineTime;
    private Priority priority;
    private List<TaskActivityDto> activityHistory;
}



