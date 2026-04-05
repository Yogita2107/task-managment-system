package com.taskmanagement.system.DTO.Request;

import com.taskmanagement.system.Entity.TaskStatus;

import lombok.Data;

@Data
public class TaskUpdateRequest {

	 private String title;

	    private String description;

	    private TaskStatus status;
}
