package com.transportadora.whoswho.application.dto.employee;

import jakarta.validation.constraints.Email;

import java.util.UUID;

public record UpdateEmployeeDTO(

        String name,

        String jobTitle,

        @Email
        String email,

        String phone,

        UUID branchUuid
) {
}
