package com.taskmanagement.system.DTO.Request;

import com.taskmanagement.system.Entity.TaskStatus;

import jakarta.validation.constraints.NotBlank;

import lombok.Data;

@Data
public class TaskCreateRequest {

	 @NotBlank(message = "Title is required")
	    private String title;

	    private String description;

	    private TaskStatus status;
}
