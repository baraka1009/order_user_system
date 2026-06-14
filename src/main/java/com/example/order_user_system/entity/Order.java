package com.example.order_user_system.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // User who placed the order
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Delivery address
    @ManyToOne
    @JoinColumn(name = "address_id")
    private Address address;

    private Double totalPrice;

    private String paymentMethod;

    private String status;

    private LocalDateTime createdAt;
}