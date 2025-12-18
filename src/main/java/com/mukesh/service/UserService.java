package com.mukesh.service;

import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    public List<Map<String, String>> getAllUsers() {
        return Arrays.asList(
                Map.of("id", "1", "name", "Mukesh", "email", "mukesh@example.com"),
                Map.of("id", "2", "name", "Suganthi", "email", "suganthi@example.com"),
                Map.of("id", "3", "name", "Anbu", "email", "anbu@example.com")
        );
    }
}
