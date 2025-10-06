package com.example.orders.domain.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "orders_table")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private Double total;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Order(String customerName, Double total) {
        this.customerName = customerName;
        this.total = total;
        this.createdAt = LocalDateTime.now();
    }
}
