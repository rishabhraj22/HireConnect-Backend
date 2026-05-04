package com.hireconnect.websitecontroller.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "AUTH-SERVICE") // 🔥 change if your service name is different
public interface UserClient {

    @GetMapping("/users")
    Object getAllUsers();

    @DeleteMapping("/user/{id}")
    String deleteUser(@PathVariable Long id);
}