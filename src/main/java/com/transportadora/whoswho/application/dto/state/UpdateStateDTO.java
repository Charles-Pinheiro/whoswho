package com.transportadora.whoswho.application.dto.state;

import jakarta.validation.constraints.Size;

import java.util.UUID;

public record UpdateStateDTO(

        String name,

        @Size(min = 2, max = 2)
        String acronym,

        UUID regionUuid
) {
}
