package com.transportadora.whoswho.application.dto.state;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record CreateStateDTO(

        @NotBlank
        String name,

        @NotBlank
        @Size(min = 2, max = 2)
        String acronym,

        @NotNull
        UUID regionUuid
) {
}
