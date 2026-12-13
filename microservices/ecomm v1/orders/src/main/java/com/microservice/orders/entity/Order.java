package com.microservice.orders.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Entity
@Table(name = "orders",
        indexes = {
                @Index(
                        name = "idx_orders_user_created",
                        columnList = "user_id, created_at"
                )
        })
@NoArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Setter
    @Column(nullable = false)
    private Long userId;

    @Setter
    @Column
    private Instant createdAt;

    @Setter
    @Column(nullable = false)
    private String productName;

    @Setter
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;
}
