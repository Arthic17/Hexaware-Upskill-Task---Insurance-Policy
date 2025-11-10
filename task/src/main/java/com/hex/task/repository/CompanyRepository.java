package com.hex.task.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hex.task.model.Company;

public interface  CompanyRepository extends JpaRepository<Company, Integer> {
    
}
