package com.hex.task.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hex.task.dto.CustomerPolicyDto;
import com.hex.task.model.Customer;
import com.hex.task.model.CustomerPolicy;
import com.hex.task.model.Policy;
import com.hex.task.repository.CustomerPolicyRepository;
import com.hex.task.repository.CustomerRepository;
import com.hex.task.repository.PolicyRepository;

@Service
public class CustomerPolicyService {

    @Autowired
    private CustomerPolicyRepository customerPolicyRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PolicyRepository policyRepository;

    public CustomerPolicy purchasePolicy(CustomerPolicyDto dto) {
        Customer customer = customerRepository.findById(dto.customerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        Policy policy = policyRepository.findById(dto.policyId())
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        CustomerPolicy customerPolicy = new CustomerPolicy();
        customerPolicy.setCustomer(customer);
          customerPolicy.setPolicy(policy);
        customerPolicy.setDateOfIssue(LocalDate.parse(dto.dateOfIssue()));
        customerPolicy.setDateOfExpiry(LocalDate.parse(dto.dateOfExpiry()));

        return customerPolicyRepository.save(customerPolicy);
    }
}
