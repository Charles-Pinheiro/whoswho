package com.transportadora.whoswho.application.facade;

import com.transportadora.whoswho.application.dto.auth.LoginRequestDTO;
import com.transportadora.whoswho.application.dto.auth.LoginResponseDTO;
import com.transportadora.whoswho.application.usecase.AuthUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class AuthFacade {

    private final AuthUseCase useCase;

    @Transactional(readOnly = true)
    public LoginResponseDTO login(LoginRequestDTO request) {
        return useCase.login(request);
    }
}
