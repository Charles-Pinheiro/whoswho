package com.transportadora.whoswho.application.dto.branch;

import com.transportadora.whoswho.application.dto.country.CountryDTO;
import com.transportadora.whoswho.application.dto.state.StateDTO;

import java.util.UUID;

public record BranchDTO(

        UUID uuid,

        String name,

        String city,

        String address,

        String phone,

        StateDTO state,

        CountryDTO country
) {
}
