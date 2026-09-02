package com.transportadora.whoswho.application.dto.auth;

public record LoginResponseDTO(

        String token,

        long expiresIn,

        String role
) {
}
