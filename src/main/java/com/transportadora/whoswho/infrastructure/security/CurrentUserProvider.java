package com.transportadora.whoswho.infrastructure.security;

import com.transportadora.whoswho.application.exception.BusinessException;
import com.transportadora.whoswho.application.exception.ErrorConstants;
import com.transportadora.whoswho.domain.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class CurrentUserProvider {

    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        boolean authenticatedUserNotFound = authentication == null
                || !authentication.isAuthenticated()
                || !(authentication.getPrincipal() instanceof User);

        BusinessException.throwIf(
                authenticatedUserNotFound,
                ErrorConstants.AUTHENTICATED_USER_NOT_FOUND,
                HttpStatus.UNAUTHORIZED
        );

        return (User) authentication.getPrincipal();
    }
}
