package com.hex.task.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hex.task.dto.PolicyDto;
import com.hex.task.model.Company;
import com.hex.task.model.Policy;
import com.hex.task.repository.CompanyRepository;
import com.hex.task.repository.PolicyRepository;

@Service
public class PolicyService {
    

    @Autowired
    private PolicyRepository policyRepository;
     @Autowired
    private CompanyRepository companyRepository;

    public Policy addPolicy(PolicyDto dto) {
        Company company = companyRepository.findById(dto.companyId())
                .orElseThrow(() -> new RuntimeException("Company not found"));

        Policy policy = new Policy();
        policy.setTitle(dto.title());
        policy.setPremium(dto.premium());
        policy.setTenure(dto.tenure());
        policy.setType(dto.type());
        policy.setCompany(company);

        return policyRepository.save(policy);
    }


}
