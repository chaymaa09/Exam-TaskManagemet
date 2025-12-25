package com.example.examen.service;

import java.util.List;

import com.example.examen.dao.entities.Task;
import com.example.examen.dao.entities.User;

public interface ITaskCreationService {
    Task createTask(String taskTitle, String Username);
    Task getTasksForUser(User user);
    List<Task> getAllTasks();
}
