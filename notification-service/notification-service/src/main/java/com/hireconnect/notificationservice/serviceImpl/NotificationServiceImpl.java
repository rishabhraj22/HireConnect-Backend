package com.hireconnect.notificationservice.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.hireconnect.notificationservice.entity.Notification;
import com.hireconnect.notificationservice.repository.NotificationRepository;
import com.hireconnect.notificationservice.service.NotificationService;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    private NotificationRepository repository;

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public Notification sendNotification(Notification notification) {
        return repository.save(notification);
    }

    @Override
    public List<Notification> getByUser(Long userId) {
        return repository.findByUserId(userId);
    }

    @Override
    public Notification markAsRead(Long notificationId) {
        Notification notification =
                repository.findById(notificationId).orElseThrow();

        notification.setRead(true);

        return repository.save(notification);
    }

    @Override
    public List<Notification> markAllRead(Long userId) {

        List<Notification> list =
                repository.findByUserIdAndRead(userId, false);

        for (Notification n : list) {
            n.setRead(true);
        }

        return repository.saveAll(list);
    }

    @Override
    public void deleteNotification(Long notificationId) {
        repository.deleteByNotificationId(notificationId);
    }

    @Override
    public long getUnreadCount(Long userId) {
        return repository.countByUserIdAndRead(userId, false);
    }

    @Override
    public void sendEmailAlert(String to, String subject, String body) {

        SimpleMailMessage mail = new SimpleMailMessage();

        mail.setTo(to);
        mail.setSubject(subject);
        mail.setText(body);

        mailSender.send(mail);
    }
}