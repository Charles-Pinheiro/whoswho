package com.transportadora.whoswho.application.dto.branch;

import java.util.UUID;

public record BranchToUserDTO(

        UUID uuid,

        String name
) {
}
