package com.transportadora.whoswho.application.dto.region;

import com.transportadora.whoswho.application.dto.country.CountryUuidDTO;

public record UpdateRegionDTO(

        String name,

        CountryUuidDTO country
) {
}
