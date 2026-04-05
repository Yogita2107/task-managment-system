package com.taskmanagement.system.Controller;

import org.springframework.web.bind.annotation.RestController;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.taskmanagement.system.Entity.User;
import com.taskmanagement.system.Repository.UserRepository;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

	
	    private final UserRepository userRepository;

	    // ADMIN only
	    @PreAuthorize("hasRole('ADMIN')")
	    @GetMapping
	    public ResponseEntity<List<User>> getAllUsers() {
	        return ResponseEntity.ok(userRepository.findAll());
	    }
	}

