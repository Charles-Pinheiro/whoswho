package com.transportadora.whoswho.application.dto.employee;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateEmployeeDTO(

        @NotBlank
        String name,

        @NotBlank
        String jobTitle,

        @NotBlank
        @Email
        String email,

        String phone,

        @NotNull
        UUID branchUuid
) {
}
