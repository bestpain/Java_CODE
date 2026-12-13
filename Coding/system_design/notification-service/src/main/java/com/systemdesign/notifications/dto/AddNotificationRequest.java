package com.systemdesign.notifications.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public record AddNotificationRequest(
    @NotBlank(message = "Message can not be empty.")
    @Size(min = 10, max = 150 , message = "Minimum length should be 10.")
    String notificationMsg,
    Instant createdAt
){}

