package com.transportadora.whoswho.application.dto.state;

import com.transportadora.whoswho.application.dto.region.RegionDTO;

import java.util.UUID;

public record StateDTO(

        UUID uuid,

        String name,

        String acronym,

        RegionDTO region
) {
}
