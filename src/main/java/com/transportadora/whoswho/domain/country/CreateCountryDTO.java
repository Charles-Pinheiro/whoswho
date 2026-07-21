package com.transportadora.whoswho.domain.country;

import jakarta.validation.constraints.NotBlank;

public record CreateCountryDTO(

        @NotBlank
        String name,

        @NotBlank
        String code
) {
}
