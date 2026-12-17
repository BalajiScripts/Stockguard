package com.stockguard.stockguard.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.stockguard.stockguard.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}