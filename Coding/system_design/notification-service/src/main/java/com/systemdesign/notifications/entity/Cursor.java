package com.systemdesign.notifications.entity;

import java.time.Instant;

public record Cursor(Instant lastTimeStamp,
                     Long lastId) {
}
