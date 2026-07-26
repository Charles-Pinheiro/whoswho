package com.transportadora.whoswho.application.dto.region;

import com.transportadora.whoswho.application.dto.country.CountryDTO;

import java.util.UUID;

public record RegionDTO(

        UUID uuid,

        String name,

        CountryDTO country
) {
}
