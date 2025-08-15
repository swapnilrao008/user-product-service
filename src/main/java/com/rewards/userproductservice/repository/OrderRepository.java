package com.rewards.userproductservice.repository;

import com.rewards.userproductservice.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
