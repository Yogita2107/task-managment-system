package com.taskmanagement.system.DTO.Response;

import java.time.LocalDateTime;

import com.taskmanagement.system.Entity.TaskStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TaskResponse {

	private Long id;

    private String title;

    private String description;

    private TaskStatus status;

    private String createdBy;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
