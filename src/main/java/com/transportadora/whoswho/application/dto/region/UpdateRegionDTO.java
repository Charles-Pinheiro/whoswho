package com.transportadora.whoswho.application.dto.region;

import java.util.UUID;

public record UpdateRegionDTO(

        String name,

        UUID countryUuid
) {
}
