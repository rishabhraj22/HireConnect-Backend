package com.hireconnect.notificationservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hireconnect.notificationservice.entity.Notification;
import com.hireconnect.notificationservice.service.NotificationService;

@RestController
@RequestMapping("/notifications")
@CrossOrigin("*")
public class NotificationController {

    @Autowired
    private NotificationService service;

    @PostMapping("/send")
    public Notification send(@RequestBody Notification notification) {
        return service.sendNotification(notification);
    }

    @GetMapping("/user/{userId}")
    public List<Notification> getByUser(@PathVariable Long userId) {
        return service.getByUser(userId);
    }

    @PutMapping("/read/{id}")
    public Notification markRead(@PathVariable Long id) {
        return service.markAsRead(id);
    }

    @PutMapping("/readall/{userId}")
    public List<Notification> markAll(@PathVariable Long userId) {
        return service.markAllRead(userId);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteNotification(id);
        return "Notification Deleted";
    }

    @GetMapping("/unread/{userId}")
    public long unreadCount(@PathVariable Long userId) {
        return service.getUnreadCount(userId);
    }
}