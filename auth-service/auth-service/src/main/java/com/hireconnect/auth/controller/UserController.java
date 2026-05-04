package com.hireconnect.auth.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class UserController {

    @GetMapping
    public List<Map<String, Object>> getAllUsers() {

        List<Map<String, Object>> users = new ArrayList<>();

        Map<String, Object> user1 = new HashMap<>();
        user1.put("id", 1);
        user1.put("name", "Rishabh Raj");
        user1.put("email", "rishabh@gmail.com");

        users.add(user1);

        return users;
    }
}