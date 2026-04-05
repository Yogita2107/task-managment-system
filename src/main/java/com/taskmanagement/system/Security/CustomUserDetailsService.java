package com.taskmanagement.system.Security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.taskmanagement.system.Repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

	 private final UserRepository userRepository;

	    @Override
	    public UserDetails loadUserByUsername(String username) {

	        return userRepository.findByUsername(username)
	                .map(CustomUserDetails::new)
	                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
	    }
}
