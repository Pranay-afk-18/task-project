package com.taskmanager.task.project.repository;

import com.taskmanager.task.project.model.User; // ✅ FIXED
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}