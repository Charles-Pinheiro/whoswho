package com.transportadora.whoswho.application.dto.country;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCountryDTO(

        @NotBlank
        String name,

        @NotBlank
        @Size(min = 3, max = 3)
        String code
) {
}
