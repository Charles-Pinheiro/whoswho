package com.transportadora.whoswho.domain.country;

import java.util.UUID;

public record CountryDTO(

        UUID uuid,

        String name,

        String code,

        Boolean active
) {
}
