package com.taskmanagement.system.Service.impl;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.taskmanagement.system.DTO.Request.TaskCreateRequest;
import com.taskmanagement.system.DTO.Request.TaskUpdateRequest;
import com.taskmanagement.system.DTO.Response.TaskResponse;
import com.taskmanagement.system.Entity.Role;
import com.taskmanagement.system.Entity.Task;
import com.taskmanagement.system.Entity.User;
import com.taskmanagement.system.Repository.TaskRepository;
import com.taskmanagement.system.Repository.UserRepository;
import com.taskmanagement.system.Service.TaskInterface;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskInterface {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {

        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public TaskResponse createTask(TaskCreateRequest request) {

        User user = getCurrentUser();

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus())
                .createdBy(user)
                .createdAt(LocalDateTime.now())
                .build();

        taskRepository.save(task);

        return mapToResponse(task);
    }

    @Override
    public List<TaskResponse> getTasks(int page, int size) {

        User user = getCurrentUser();

        Pageable pageable = PageRequest.of(page, size);

        Page<Task> tasks;

        if (user.getRole() == Role.ADMIN) {
            tasks = taskRepository.findAll(pageable);
        } else {
            tasks = taskRepository.findByCreatedBy(user, pageable);
        }

        return tasks.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TaskResponse getTaskById(Long id) {

        User user = getCurrentUser();

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (user.getRole() != Role.ADMIN &&
                !task.getCreatedBy().getId().equals(user.getId())) {

            throw new RuntimeException("Unauthorized");
        }

        return mapToResponse(task);
    }

    @Override
    public TaskResponse updateTask(Long id, TaskUpdateRequest request) {

        User user = getCurrentUser();

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (user.getRole() != Role.ADMIN &&
                !task.getCreatedBy().getId().equals(user.getId())) {

            throw new RuntimeException("Unauthorized");
        }

        if (request.getTitle() != null)
            task.setTitle(request.getTitle());

        if (request.getDescription() != null)
            task.setDescription(request.getDescription());

        if (request.getStatus() != null)
            task.setStatus(request.getStatus());

        task.setUpdatedAt(LocalDateTime.now());

        taskRepository.save(task);

        return mapToResponse(task);
    }

    @Override
    public void deleteTask(Long id) {

        User user = getCurrentUser();

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (user.getRole() != Role.ADMIN &&
                !task.getCreatedBy().getId().equals(user.getId())) {

            throw new RuntimeException("Unauthorized");
        }

        taskRepository.delete(task);
    }

    private TaskResponse mapToResponse(Task task) {

        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .createdBy(task.getCreatedBy().getUsername())
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .build();
    }
}