package com.hex.task.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hex.task.dto.CustomerPolicyDto;
import com.hex.task.model.CustomerPolicy;
import com.hex.task.service.CustomerPolicyService;

@RestController
@RequestMapping("/api/policy")
public class CustomerPolicyController {

    @Autowired
    private CustomerPolicyService customerPolicyService;

    @PostMapping("/purchase")
    public CustomerPolicy purchasePolicy(@RequestBody CustomerPolicyDto dto) {
        return customerPolicyService.purchasePolicy(dto);
    }
}
