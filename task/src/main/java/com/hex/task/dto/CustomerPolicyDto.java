package com.hex.task.dto;

public record CustomerPolicyDto(
        Long customerId,
        Long policyId,
        String dateOfIssue,
        String dateOfExpiry
) {}
