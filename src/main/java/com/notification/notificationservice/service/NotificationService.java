package com.notification.notificationservice.service;

import com.notification.notificationservice.dto.NotificationRequest;
import com.notification.notificationservice.entity.Notification;
import com.notification.notificationservice.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository repository;

    public Notification create(NotificationRequest request) {
        Notification n = new Notification();
        n.setOrderId(request.getOrderId());
        n.setMessage(request.getMessage());
        n.setReadStatus(false);
        return repository.save(n);
    }

    public List<Notification> getAll() {
        return repository.findAll();
    }

    public void markRead(Long id) {
        Notification n = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
        n.setReadStatus(true);
        repository.save(n);
    }

    public long unreadCount() {
        return repository.countByReadStatusFalse();
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
