package com.taskmanagement.system.Controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.taskmanagement.system.DTO.Request.TaskCreateRequest;
import com.taskmanagement.system.DTO.Request.TaskUpdateRequest;
import com.taskmanagement.system.DTO.Response.ApiResponse;
import com.taskmanagement.system.DTO.Response.TaskResponse;
import com.taskmanagement.system.Service.TaskInterface;
	

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
	
	
	private final TaskInterface taskService;

	@PostMapping
	public ResponseEntity<ApiResponse<TaskResponse>> createTask(
	        @RequestBody TaskCreateRequest request) {

	    TaskResponse response = taskService.createTask(request);

	    return ResponseEntity.ok(
	            new ApiResponse<>(true, "Task created successfully", response));
	}
    

	@GetMapping
	public ResponseEntity<List<TaskResponse>> getTasks(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "5") int size) {

	    return ResponseEntity.ok(taskService.getTasks(page, size));
	}

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTask(@PathVariable Long id) {

        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable Long id,
            @RequestBody TaskUpdateRequest request) {

        return ResponseEntity.ok(taskService.updateTask(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {

        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

}
