package com.transportadora.whoswho.application.dto.country;

import jakarta.validation.constraints.NotBlank;

public record CreateCountryDTO(

        @NotBlank
        String name,

        @NotBlank
        String code
) {
}
