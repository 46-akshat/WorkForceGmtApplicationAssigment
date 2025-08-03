package com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model;

import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.ActivityType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskActivity {
    private Long id;
    private Long taskId;
    private ActivityType type;
    private String description;
    private long userId;
    private LocalDateTime timestamp;
}
