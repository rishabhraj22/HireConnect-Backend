package com.hireconnect.notificationservice.service;

import java.util.List;

import com.hireconnect.notificationservice.entity.Notification;

public interface NotificationService {

    Notification sendNotification(Notification notification);

    List<Notification> getByUser(Long userId);

    Notification markAsRead(Long notificationId);

    List<Notification> markAllRead(Long userId);

    void deleteNotification(Long notificationId);

    long getUnreadCount(Long userId);

    void sendEmailAlert(String to, String subject, String body);
}