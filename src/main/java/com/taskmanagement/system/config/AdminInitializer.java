package com.taskmanagement.system.config;



import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.taskmanagement.system.Entity.Role;
import com.taskmanagement.system.Entity.User;
import com.taskmanagement.system.Repository.UserRepository;

import lombok.RequiredArgsConstructor;



@Configuration
@RequiredArgsConstructor
public class AdminInitializer {

	
		
	 private final UserRepository userRepository;
	    private final PasswordEncoder passwordEncoder;

	    @Bean
	    CommandLineRunner initAdmin() {
	        return args -> {

	            if (userRepository.findByUsername("admin").isEmpty()) {

	                User admin = User.builder()
	                        .username("admin")
	                        .email("admin@gmail.com")
	                        .password(passwordEncoder.encode("admin123"))
	                        .role(Role.ADMIN)
	                        .createdAt(LocalDateTime.now())
	                        .build();

	                userRepository.save(admin);
	            }
	        };
	    }
}
