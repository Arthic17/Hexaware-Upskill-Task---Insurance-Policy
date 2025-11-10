package com.hex.task.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hex.task.dto.PolicyDto;
import com.hex.task.model.Policy;
import com.hex.task.service.PolicyService;

@RestController
@RequestMapping("/api/policy")
public class PolicyController {

    @Autowired
    private PolicyService policyService;

    @PostMapping("/add")
    
    public Policy insertPolicy(@RequestBody PolicyDto dto) {
        return policyService.addPolicy(dto);
    }
}
