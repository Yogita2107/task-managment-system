package com.taskmanagement.system.Service;

import java.util.List;

import com.taskmanagement.system.DTO.Request.TaskCreateRequest;
import com.taskmanagement.system.DTO.Request.TaskUpdateRequest;
import com.taskmanagement.system.DTO.Response.TaskResponse;

public interface TaskInterface {

	 TaskResponse createTask(TaskCreateRequest request);

	 List<TaskResponse> getTasks(int page, int size);

	    TaskResponse getTaskById(Long id);

	    TaskResponse updateTask(Long id, TaskUpdateRequest request);

	    void deleteTask(Long id);
}
	