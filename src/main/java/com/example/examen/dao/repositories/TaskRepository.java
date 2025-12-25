package com.example.examen.dao.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.examen.dao.entities.Task;
import com.example.examen.dao.entities.User;

public interface TaskRepository extends JpaRepository<Task, Long> {
    Task findByUser(User user);
    
}
