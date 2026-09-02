package com.transportadora.whoswho.infrastructure.web.controller;

import com.transportadora.whoswho.application.dto.auth.LoginRequestDTO;
import com.transportadora.whoswho.application.dto.auth.LoginResponseDTO;
import com.transportadora.whoswho.application.facade.AuthFacade;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    // TODO - AuthController
    //      - login
    //      - logout, se houver blacklist/refresh token
    //      - refresh token, se existir
    //      - consulta do usuário autenticado, como GET /api/auth/me

    private final AuthFacade facade;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @RequestBody @Valid LoginRequestDTO request
    ) {
        LoginResponseDTO response = facade.login(request);

        return ResponseEntity.ok(response);
    }
}
