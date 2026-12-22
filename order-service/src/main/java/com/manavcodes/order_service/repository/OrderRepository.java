package com.manavcodes.order_service.repository;


import com.manavcodes.order_service.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderRepository extends JpaRepository<Order, Long> {
}
