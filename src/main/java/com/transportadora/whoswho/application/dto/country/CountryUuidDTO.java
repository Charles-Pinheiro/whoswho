package com.transportadora.whoswho.application.dto.country;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CountryUuidDTO(

        @NotNull
        UUID uuid
) {
}
