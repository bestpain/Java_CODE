package com.systemdesign.notifications.service;

import com.systemdesign.notifications.dto.AddNotificationRequest;
import com.systemdesign.notifications.dto.NotificationIds;
import com.systemdesign.notifications.dto.NotificationResponse;
import com.systemdesign.notifications.entity.Cursor;
import com.systemdesign.notifications.entity.Notification;
import com.systemdesign.notifications.repository.NotificationRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;

@Service
public class NotificationService {

    private NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public NotificationResponse buildResponse(List<Notification> data) {

        if (data.isEmpty()) {
            return new NotificationResponse(data, null);
        }

        Notification last = data.get(data.size() - 1);

        Cursor cursor = new Cursor(
                last.getCreatedAt(),
                last.getNotificationId()
        );

        return new NotificationResponse(data, cursor);
    }

    public NotificationResponse getNotificationsBasedOnTimeStamps(String currentTimeStamp, String lastTimeStamp, Long lastNotificationId) {
        // First request
        Pageable pageable = PageRequest.of(0, 10);

        Instant snapshot = (currentTimeStamp == null)
                ? Instant.now()
                : Instant.parse(currentTimeStamp);

        Instant lastTs = (lastTimeStamp == null)
                ? snapshot
                : Instant.parse(lastTimeStamp);

        Long cursorId = (lastNotificationId == null)
                ? Long.MAX_VALUE
                : lastNotificationId;

        List<Notification> data =
                notificationRepository.findNextNotifications(
                        1111L, snapshot, lastTs, cursorId, pageable);

        return this.buildResponse(data);

//        if (lastTimeStamp == null || lastNotificationId == null) {
//            Instant currentTimeStamp = Optional.ofNullable(currentTime).map(Instant::parse).orElse(Instant.now());
//            return notificationRepository.findFirst10ByUserIdAndCreatedAtLessThanEqualAndIsReadFalseOrderByCreatedAtDesc
//                    (1111L, currentTimeStamp);
//        }
//
//        // Subsequent pages
//        Instant currentTimeStamp = Optional.ofNullable(currentTime).map(Instant::parse).orElse(Instant.now());
//        Instant lastNotificationTimeStamp = Optional.ofNullable(lastTimeStamp).map(Instant::parse).orElse(Instant.now());
//        return notificationRepository.findNextNotifications(1111L,currentTimeStamp, lastNotificationTimeStamp,
//                lastNotificationId,pageable);


    }

//    @Transactional
//    public void addNotificationsForUser(AddNotificationRequest[] notificationsBody) {
//        Arrays.stream(notificationsBody).forEach(this::saveNotification);
//    }
//
//    public void saveNotification(AddNotificationRequest notificationBody) {
//        System.out.println(notificationBody);
//        Notification notification = new Notification();
//        notification.setNotificationMsg(notificationBody.notificationMsg());
//        notification.setUserId(1111);
//        notificationRepository.save(notification);
//    }

    @Transactional
    public void addNotificationsForUser(List<AddNotificationRequest> notificationsBody) {

        List<Notification> list = notificationsBody.stream()
                .map(req -> {
                    Notification n = new Notification();
                    n.setNotificationMsg(req.notificationMsg());
                    n.setUserId(1111);
                    // ✅ Use provided timestamp OR fallback
                    n.setCreatedAt(
                            req.createdAt() != null
                                    ? req.createdAt()
                                    : Instant.now()
                    );

                    return n;
                })
                .toList();

        notificationRepository.saveAll(list);
    }

    @Transactional
    public int markNotificationsAsRead(NotificationIds notificationIds) {
        return notificationRepository.markAsRead(notificationIds.ids(), 1111);
    }

    public int unreadNotificationsCount() {
        return notificationRepository.countByUserIdAndIsSeenFalse(1111);
    }

    @Transactional
    public int markNotificationsAsSeen(Long userId, Long firstId) {
        return notificationRepository.markAllSeenUpTo(userId, firstId);
    }
}
