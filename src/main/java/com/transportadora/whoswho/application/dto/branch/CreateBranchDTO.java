package com.transportadora.whoswho.application.dto.branch;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateBranchDTO(

        @NotBlank
        String name,

        @NotBlank
        String city,

        @NotBlank
        String address,

        @NotBlank
        String phone,

        UUID stateUuid,

        @NotNull
        UUID countryUuid
) {
}
