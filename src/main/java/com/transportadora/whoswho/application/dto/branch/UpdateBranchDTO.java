package com.transportadora.whoswho.application.dto.branch;

import java.util.UUID;

public record UpdateBranchDTO(

        String name,

        String city,

        String address,

        String phone,

        UUID stateUuid,

        UUID countryUuid
) {
}
