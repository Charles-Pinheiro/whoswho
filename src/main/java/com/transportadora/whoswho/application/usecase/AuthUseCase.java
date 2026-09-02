package com.transportadora.whoswho.application.usecase;

import com.transportadora.whoswho.application.dto.auth.LoginRequestDTO;
import com.transportadora.whoswho.application.dto.auth.LoginResponseDTO;

public interface AuthUseCase {

    LoginResponseDTO login(LoginRequestDTO request);
}
