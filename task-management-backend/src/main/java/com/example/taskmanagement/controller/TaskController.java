package com.example.taskmanagement.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.model.User;
import com.example.taskmanagement.repository.TaskRepository;
import com.example.taskmanagement.repository.UserRepository;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:5173")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;
    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<Task> all(){
        return taskRepository.findAll();
    }

    @PostMapping
    public Task create(@RequestBody Task t){
        if(t.getUser()!=null && t.getUser().getId()!=null){
            User u = userRepository.findById(t.getUser().getId()).orElse(null);
            t.setUser(u);
        }
        return taskRepository.save(t);
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task td){
        Task t = taskRepository.findById(id).orElseThrow();
        t.setTitle(td.getTitle());
        t.setDescription(td.getDescription());
        t.setStatus(td.getStatus());
        t.setDueDate(td.getDueDate());
        if(td.getUser()!=null){
            t.setUser(td.getUser());
        }
        return taskRepository.save(t);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        taskRepository.deleteById(id);
    }
}
