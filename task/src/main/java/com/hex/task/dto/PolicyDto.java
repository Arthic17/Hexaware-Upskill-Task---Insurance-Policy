package com.hex.task.dto;

import com.hex.task.enums.Type;

public record PolicyDto(
         String title,
        double premium,
        int tenure,
        Type type,
        int companyId
) {}
