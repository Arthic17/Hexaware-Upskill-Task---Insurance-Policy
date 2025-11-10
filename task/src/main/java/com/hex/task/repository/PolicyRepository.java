package com.hex.task.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hex.task.model.Policy;

public interface PolicyRepository extends JpaRepository<Policy, Long> {
}
