package com.hex.task.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hex.task.model.CustomerPolicy;

public interface CustomerPolicyRepository extends JpaRepository<CustomerPolicy, Long> {
}
