package com.transportadora.whoswho.application.dto.user;

import com.transportadora.whoswho.domain.model.enumeration.UserRole;
import jakarta.validation.constraints.Email;

import java.util.UUID;

public record UpdateUserDTO(

        String name,

        @Email
        String email,

        UserRole role,

        UUID branchUuid
) {
}
