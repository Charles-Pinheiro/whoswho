package com.transportadora.whoswho.application.dto.region;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateRegionDTO(

        @NotBlank
        String name,

        @NotNull
        UUID countryUuid
) {
}
