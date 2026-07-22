package com.transportadora.whoswho.application.dto.country;

import java.util.UUID;

public record CountryDTO(

        UUID uuid,

        String name,

        String code,

        Boolean active
) {
}
