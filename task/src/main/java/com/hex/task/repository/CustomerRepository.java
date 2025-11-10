package com.hex.task.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hex.task.model.Customer;

public interface  CustomerRepository extends JpaRepository<Customer, Long> {
    
}