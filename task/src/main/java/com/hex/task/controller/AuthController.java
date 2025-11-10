package com.hex.task.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hex.task.model.User;
import com.hex.task.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
 @Autowired
    private UserService userService;
    

     @GetMapping("/login")
    public User login(Principal principal){
        String username = principal.getName();
       User user = (User) userService.loadUserByUsername(username); 
        return user;
    }
}