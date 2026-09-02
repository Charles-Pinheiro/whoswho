package com.transportadora.whoswho.application.usecase;

import com.transportadora.whoswho.application.dto.auth.LoginRequestDTO;
import com.transportadora.whoswho.application.dto.auth.LoginResponseDTO;
import com.transportadora.whoswho.application.service.UserService;
import com.transportadora.whoswho.domain.model.User;
import com.transportadora.whoswho.infrastructure.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthUseCaseImpl implements AuthUseCase {

    @Value("${security.jwt.expiration-ms}")
    private long expirationMs;

    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final JwtService jwtService;

    @Override
    public LoginResponseDTO login(LoginRequestDTO request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
        );

        User user = userService.getByEmail(request.email());

        String token = jwtService.generateToken(user);

        return new LoginResponseDTO(
                token,
                expirationMs,
                user.getRole().name()
        );
    }
}
