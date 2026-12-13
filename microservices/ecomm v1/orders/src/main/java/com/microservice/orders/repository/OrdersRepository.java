package com.microservice.orders.repository;

import com.microservice.orders.entity.Order;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OrdersRepository extends JpaRepository<Order, UUID> {

    public List<Order> findByUserId(Long userId);

    public List<Order> findByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);

    public List<Order> findByUserIdInOrderByCreatedAtDesc(List<Long> userId);

    @Query(value = """
        SELECT *
        FROM (
            SELECT o.*,
                   ROW_NUMBER() OVER(
                       PARTITION BY user_id
                       ORDER BY created_at DESC
                   ) rn
            FROM orders o
            WHERE o.user_id IN (:userIds)
        ) t
        WHERE rn <= :limit
        ORDER BY user_id, created_at DESC
        """,
            nativeQuery = true)
    List<Order> findLatestOrders(
            @Param("userIds") List<Long> userIds,
            @Param("limit") Integer limit);
}
