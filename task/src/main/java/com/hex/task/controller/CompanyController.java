package com.hex.task.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hex.task.dto.CompanyDto;
import com.hex.task.service.CompanyService;

@RestController
@RequestMapping("/api/company")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    @PostMapping("/sign-up")
    public ResponseEntity<?> signUp(@RequestBody CompanyDto companyDto) {
        companyService.signUp(companyDto);
        return ResponseEntity.created(URI.create("")).body("Company SignUp Success");
    }
}
