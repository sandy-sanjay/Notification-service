package com.notification.notificationservice.controller;

import com.notification.notificationservice.dto.NotificationRequest;
import com.notification.notificationservice.entity.Notification;
import com.notification.notificationservice.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService service;

    @PostMapping
    public Notification create(@RequestBody NotificationRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<Notification> all() {
        return service.getAll();
    }

    @PutMapping("/read/{id}")
    public void markRead(@PathVariable Long id) {
        service.markRead(id);
    }

    @GetMapping("/unread-count")
    public long unreadCount() {
        return service.unreadCount();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
