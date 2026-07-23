package com.transportadora.whoswho.application.dto.country;

import jakarta.validation.constraints.Size;

public record UpdateCountryDTO(

        String name,

        @Size(min = 3, max = 3)
        String code
) {
}
