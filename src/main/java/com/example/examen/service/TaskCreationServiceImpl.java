package com.example.examen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.examen.dao.entities.Task;
import com.example.examen.dao.entities.User;
import com.example.examen.dao.repositories.TaskRepository;
import com.example.examen.dao.repositories.UserRepsitory;

@Service
public class TaskCreationServiceImpl implements ITaskCreationService {
    @Autowired
    private UserRepsitory userRepsitory;
    @Autowired
    private TaskRepository taskRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Task createTask(String taskTitle, String username) {
        Task task = new Task();
        task.setTitle(taskTitle);
        
        User user = userRepsitory.findByUsername(username);
        
        if (user == null) {
            user = new User();
            user.setUsername(username);
            user.setPassword(passwordEncoder.encode("123"));
            user.setRole("USER");
            user = userRepsitory.save(user);
        }
        
        task.setUser(user);
        taskRepository.save(task);
        return task;
    }

    @Override
    public Task getTasksForUser(User user){
        Task task = taskRepository.findByUser(user);
        if (task != null){
            return task;
        }else {
            return null;
        }

    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
}
