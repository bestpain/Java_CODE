package com.systemdesign.notifications.dto;

import com.systemdesign.notifications.entity.Cursor;
import com.systemdesign.notifications.entity.Notification;

import java.util.List;


public record NotificationResponse(List<Notification> data,
                                   Cursor nextCursor) {
}
