package com.example.taskmanagement.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.taskmanagement.model.User;
import com.example.taskmanagement.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> all(){
        return userService.findAll();
    }

    @PostMapping
    public User create(@RequestBody User u){
        return userService.save(u);
    }
}
