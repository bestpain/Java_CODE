package com.systemdesign.notifications.dto;

import jakarta.validation.constraints.NotEmpty;

public record NotificationIds(@NotEmpty Long[] ids){};

