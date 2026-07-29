package com.transportadora.whoswho.application.dto.employee;

import com.transportadora.whoswho.application.dto.branch.BranchDTO;

import java.util.UUID;

public record EmployeeDTO(

        UUID uuid,

        String name,

        String jobTitle,

        String email,

        String phone,

        BranchDTO branch
) {
}
