package com.notification.notificationservice.repository;

import com.notification.notificationservice.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    long countByReadStatusFalse();
}
