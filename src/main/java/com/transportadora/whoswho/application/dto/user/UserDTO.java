package com.transportadora.whoswho.application.dto.user;

import com.transportadora.whoswho.application.dto.branch.BranchToUserDTO;
import com.transportadora.whoswho.domain.model.enumeration.UserRole;

import java.util.UUID;

public record UserDTO(

    UUID uuid,

    String name,

    String email,

    UserRole role,

    BranchToUserDTO branch
) {
}
