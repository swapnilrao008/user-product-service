package com.rewards.userproductservice.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.web.bind.annotation.GetMapping;

@Entity
@Getter
@Setter
@Table(name = "orders")
//@Builder
//@NoArgsConstructor
//@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long Id;

    private Long userId;
    private Long productId;
    private int quantity;
    private double totalPrice;
    private int rewardPointsUsed;
    private double remainingBalance;

}
