package com.railse.hiring.workforcegmt.WorkForceApplicationgmt.dto;

import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.enums.ActivityType;
import lombok.Data;

import java.time.LocalDateTime;
@Data
public class TaskActivityDto {
  private ActivityType type;
  private String description;
  private Long userId;
  private LocalDateTime timestamp;
}
