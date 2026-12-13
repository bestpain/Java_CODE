package com.systemdesign.notifications.controller;

import com.systemdesign.notifications.dto.*;
import com.systemdesign.notifications.entity.Notification;
import com.systemdesign.notifications.service.NotificationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping("/notifications")
    public ResponseEntity<NotificationResponse> getUserNotifications(@RequestParam(required = false) String currentTimeStamp,
                                                                   @RequestParam(required = false) String lastTimeStamp,
                                                                   @RequestParam(required = false) Long lastId) {
        //call the service layer
        NotificationResponse userNotifications = notificationService.getNotificationsBasedOnTimeStamps
                (currentTimeStamp, lastTimeStamp, lastId);
        return ResponseEntity.ok(userNotifications);
    }

    @PostMapping("/notifications/add")
    public ResponseEntity<Void> addNotificationForUser(
            @RequestBody List<AddNotificationRequest> notificationBody) {

        notificationService.addNotificationsForUser(notificationBody);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/notifications/mark-read")
    public ResponseEntity<MarkReadResponse> markNotificationsAsRead(@RequestBody @Valid NotificationIds notificationIds) {
        int updated = notificationService.markNotificationsAsRead(notificationIds);
        return ResponseEntity.status(HttpStatus.OK).body(new MarkReadResponse(notificationIds.ids().length, updated));
    }

    @GetMapping("/notifications/count")
    public ResponseEntity<NotificationCountResponse> getUnreadNotificationCount() {
        return ResponseEntity.status(HttpStatus.OK).body(new NotificationCountResponse(notificationService.unreadNotificationsCount()));
    }

    @PostMapping("/notifications/mark-seen")
    public ResponseEntity<?> markSeen(@RequestBody MarkSeenRequest request) {

        if (request.firstId() == null) {
            return ResponseEntity.badRequest().body("firstId is required");
        }

        int updatedCount = notificationService
                .markNotificationsAsSeen(1111L, request.firstId());

        return ResponseEntity.ok(Map.of(
                "updatedCount", updatedCount
        ));
    }
}
