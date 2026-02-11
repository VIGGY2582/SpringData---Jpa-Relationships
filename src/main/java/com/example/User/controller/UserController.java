package com.example.User.controller;

import java.util.*;
import com.example.User.repository.UserRepository;
import com.example.User.entity.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class UserController {
    @Autowired
    private UserRepository userRepository;
    @PostMapping("/addUser")
    public UserEntity addUser (@RequestBody UserEntity user)
    {
        return userRepository.save(user);
    }

    @GetMapping("/users")
    public List<UserEntity> getUsers()
    {
        return userRepository.findAll();
    }
}
