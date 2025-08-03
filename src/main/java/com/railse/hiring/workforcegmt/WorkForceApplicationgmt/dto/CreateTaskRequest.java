package com.railse.hiring.workforcegmt.WorkForceApplicationgmt.dto;


import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.Priority;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.ReferenceType;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.Task;
import lombok.Data;


import java.util.List;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class CreateTaskRequest {
    private List<RequestItem> requests;


    @Data
    @JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
    public static class RequestItem {
        private Long referenceId;
        private ReferenceType referenceType;
        private Task task;
        private Long assigneeId;
        private Priority priority;
        private Long taskDeadlineTime;
        private Long userId;
    }
}






