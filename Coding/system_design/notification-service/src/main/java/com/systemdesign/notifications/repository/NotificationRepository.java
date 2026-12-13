package com.systemdesign.notifications.repository;

import com.systemdesign.notifications.entity.Notification;
import org.aspectj.weaver.ast.Not;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

//    CREATE INDEX idx_notifications_user_ts_id
//    ON notifications(user_id, created_at DESC, notification_id DESC);

    //    @Query("")
    List<Notification> findFirst5ByCreatedAtBeforeOrderByCreatedAtDesc(Instant cts);

    List<Notification> findFirst10ByUserIdAndCreatedAtLessThanEqualAndIsReadFalseOrderByCreatedAtDesc(Long userId, Instant cts);

    //OR (n.createdAt = :lastTimestamp AND n.notificationId < :lastId) this handles nt having same timestamp
    @Query("""
            SELECT n FROM Notification n
            WHERE n.userId = :userId
              AND n.createdAt <= :cts
              AND (
                n.createdAt < :lastTimestamp
                OR (n.createdAt = :lastTimestamp AND n.notificationId < :lastId)
              )
            ORDER BY n.createdAt DESC, n.notificationId DESC
            """)
    List<Notification> findNextNotifications(
            @Param("userId") Long userId,
            @Param("cts") Instant cts,
            @Param("lastTimestamp") Instant lastTimestamp,
            @Param("lastId") Long lastId,
            Pageable pageable
    );

    @Modifying
    @Query("""
                UPDATE Notification n 
                set n.isRead = true 
                WHERE n.notificationId IN :ids AND n.userId = :userId
            """)
    int markAsRead(@Param("ids") Long[] ids, long userId);

    int countByUserIdAndIsReadFalse(long userId);

    int countByUserIdAndIsSeenFalse(int i);

    @Modifying
    @Query("""
    UPDATE Notification n
    SET n.isSeen = true
    WHERE n.userId = :userId
      AND n.notificationId <= :firstId
      AND n.isSeen = false
""")
    int markAllSeenUpTo(
            @Param("userId") Long userId,
            @Param("firstId") Long firstId
    );
}
