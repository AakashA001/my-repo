package com.cts.eduLink.service;

import com.cts.eduLink.application.entity.Notification;
import java.util.List;

public interface NotificationService {
    List<Notification> getAllNotifications();
    Notification getNotification(Long id);
    Notification saveNotification(Notification notification);
    void deleteNotification(Long id);
}