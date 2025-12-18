package com.mukesh.controller;

import com.mukesh.service.UserService;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/v1/user/list")
    public List<Map<String, String>> getUsers() {
        // Controller calls Service
        return userService.getAllUsers();
    }
}
