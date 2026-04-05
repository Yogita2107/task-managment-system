package com.taskmanagement.system.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.taskmanagement.system.Entity.RefreshToken;
import com.taskmanagement.system.Entity.User;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

	 Optional<RefreshToken> findByToken(String token);

	    void deleteByUser(User user);
}
