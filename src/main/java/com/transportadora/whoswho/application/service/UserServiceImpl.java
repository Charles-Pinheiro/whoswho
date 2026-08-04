package com.transportadora.whoswho.application.service;

import com.transportadora.whoswho.application.exception.BusinessException;
import com.transportadora.whoswho.application.exception.ErrorConstants;
import com.transportadora.whoswho.domain.model.Branch;
import com.transportadora.whoswho.domain.model.User;
import com.transportadora.whoswho.domain.model.enumeration.UserRole;
import com.transportadora.whoswho.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public List<User> getAll() {
        return repository.findAllByActiveIsTrue();
    }

    @Override
    public User getByUuid(UUID uuid) {
        return repository.findByUuidAndActiveIsTrue(uuid)
                .orElseThrow(BusinessException.notFound(User.class));
    }

    @Override
    public User create(User user, Branch branch) {
        String normalizedEmail = normalizeEmail(user.getEmail());

        BusinessException.throwIf(
                repository.existsByEmailAndActiveIsTrue(normalizedEmail),
                ErrorConstants.USER_EMAIL_ALREADY_EXISTS,
                HttpStatus.BAD_REQUEST
        );

        validateBranchRequirement(user.getRole(), branch);

        user.setEmail(normalizedEmail);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setBranch(branch);

        return repository.save(user);
    }

    @Override
    public User update(UUID uuid, User user, Branch branch) {
        User toUpdate = getByUuid(uuid);

        String normalizedEmail = Optional.ofNullable(user.getEmail())
                .map(this::normalizeEmail)
                .orElse(null);

        boolean changedEmail = normalizedEmail != null
                && !normalizedEmail.equals(toUpdate.getEmail());

        if (changedEmail) {
            BusinessException.throwIf(
                    repository.existsByEmailAndActiveIsTrue(normalizedEmail),
                    ErrorConstants.USER_EMAIL_ALREADY_EXISTS,
                    HttpStatus.BAD_REQUEST
            );
        }

        UserRole targetRole = Optional.ofNullable(user.getRole())
                .orElse(toUpdate.getRole());

        Branch targetBranch = Optional.ofNullable(branch)
                .orElse(toUpdate.getBranch());

        validateBranchRequirement(targetRole, targetBranch);

        Optional.ofNullable(user.getName()).ifPresent(toUpdate::setName);
        Optional.ofNullable(normalizedEmail).ifPresent(toUpdate::setEmail);
        Optional.ofNullable(user.getRole()).ifPresent(toUpdate::setRole);
        Optional.ofNullable(branch).ifPresent(toUpdate::setBranch);

        return repository.save(toUpdate);
    }

    private void validateBranchRequirement(UserRole role, Branch branch) {
        boolean requiresBranch = role == UserRole.ROLE_ADMIN || role == UserRole.ROLE_USER;

        BusinessException.throwIf(
                requiresBranch && branch == null,
                ErrorConstants.USER_ROLE_REQUIRES_BRANCH,
                HttpStatus.BAD_REQUEST
        );
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase();
    }

    @Override
    public void delete(UUID uuid) {
        User user = getByUuid(uuid);

        user.setActive(Boolean.FALSE);

        repository.save(user);
    }
}
