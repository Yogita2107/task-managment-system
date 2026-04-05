package com.taskmanagement.system.Repository;



import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.taskmanagement.system.Entity.Task;
import com.taskmanagement.system.Entity.User;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
	
	Page<Task> findByCreatedBy(User user, Pageable pageable);
}
