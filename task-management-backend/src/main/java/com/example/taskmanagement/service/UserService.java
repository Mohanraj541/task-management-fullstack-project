package com.example.taskmanagement.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.taskmanagement.model.User;
import com.example.taskmanagement.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public List<User> findAll(){ return userRepository.findAll(); }
    public Optional<User> findByUsername(String username){ return userRepository.findByUsername(username); }
    public User save(User u){ return userRepository.save(u); }
}
