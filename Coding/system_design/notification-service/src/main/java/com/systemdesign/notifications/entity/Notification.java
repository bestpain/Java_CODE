package com.systemdesign.notifications.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;

import java.time.Instant;

@Entity
@Table(name = "notifications")
@NoArgsConstructor
@Getter
//@Table(
//        indexes = {
//                @Index(name = "idx_user_ts_id", columnList = "userId, createdAt DESC, notificationId DESC")
//        }
//)
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long notificationId;

    @Column(nullable = false)
    @NotBlank(message = "Message cant be empty.")
    @Setter
    private String notificationMsg;

    //    @CreationTimestamp
    @Setter
    @Column(nullable = false, updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Instant createdAt;

    private boolean isRead;

    private boolean isSeen;

    @Setter
    private long userId;
}
