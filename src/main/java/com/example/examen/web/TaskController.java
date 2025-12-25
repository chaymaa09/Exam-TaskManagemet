package com.example.examen.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.examen.dao.entities.Task;
import com.example.examen.dao.entities.User;
import com.example.examen.dao.repositories.TaskRepository;
import com.example.examen.dao.repositories.UserRepsitory;
import com.example.examen.service.ITaskCreationService;


@Controller
public class TaskController {

    @Autowired
    private ITaskCreationService taskCreationService;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepsitory userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/tasks/createForm")
    public String callCreationForm(Authentication authentication){
        return"createTask";
    }

    @PostMapping("/tasks/create")
    public String createTask(Authentication authentication, Model model,
                             @RequestParam("title") String title) {

        String username = authentication.getName();

        Task task = taskCreationService.createTask(title, username);

        if(task != null) {
            model.addAttribute("task", task);
            return "success";
        }
        return "redirect:/tasks/createForm";
    }


    @GetMapping("/tasks")
    public String listTasks(Authentication authentication, Model model) {

        String username = authentication.getName();

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));

        User user = userRepository.findByUsername(username);

        if (isAdmin && user == null) {
            user = new User();
            user.setUsername(username);
            user.setPassword(passwordEncoder.encode("admin"));
            user.setRole("ROLE_ADMIN");

            userRepository.save(user);
        }

        if (isAdmin) {
            model.addAttribute("tasks", taskCreationService.getAllTasks());
            return "tasksAdmin";
        } else {
            if (user != null) {
                model.addAttribute("userTask", taskCreationService.getTasksForUser(user));
            } else {
                model.addAttribute("userTask", null);
            }
            return "taskUser";
        }
    }

}
