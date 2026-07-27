package com.transportadora.whoswho.application.dto.region;

import com.transportadora.whoswho.application.dto.country.CountryUuidDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateRegionDTO(

        @NotBlank
        String name,

        @NotNull
        @Valid
        CountryUuidDTO country
) {
}
