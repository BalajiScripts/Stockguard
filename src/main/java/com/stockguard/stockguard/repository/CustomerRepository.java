package com.stockguard.stockguard.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.stockguard.stockguard.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // Spring Data JPA automatically implements this query based on the method name
    boolean existsByEmail(String email);
}