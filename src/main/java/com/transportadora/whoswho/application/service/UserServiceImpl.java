package com.transportadora.whoswho.application.service;

import com.transportadora.whoswho.application.exception.BusinessException;
import com.transportadora.whoswho.application.exception.ErrorConstants;
import com.transportadora.whoswho.domain.model.Branch;
import com.transportadora.whoswho.domain.model.User;
import com.transportadora.whoswho.domain.model.enumeration.UserRole;
import com.transportadora.whoswho.domain.repository.UserRepository;
import com.transportadora.whoswho.infrastructure.security.CurrentUserProvider;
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
    private final CurrentUserProvider currentUserProvider;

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
    public User getByEmail(String email) {
        return repository.findByEmailAndActiveIsTrue(email)
                .orElseThrow(BusinessException.notFound(User.class));
    }

    @Override
    public User create(User user, Branch branch) {
        User authenticated = getAuthenticatedUser();

        if (isAdmin(authenticated)) {
            validateAdminCanCreate(
                    authenticated,
                    user.getRole(),
                    branch
            );
        }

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
        User authenticated = getAuthenticatedUser();

        if (isAdmin(authenticated)) {
            validateAdminCanManageTarget(
                    authenticated,
                    user
            );
        }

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

    @Override
    public void delete(UUID uuid) {
        User authenticated = getAuthenticatedUser();

        User user = getByUuid(uuid);

        if (isAdmin(authenticated)) {
            validateAdminCanManageTarget(authenticated, user);
        }

        user.setActive(Boolean.FALSE);

        repository.save(user);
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

    private User getAuthenticatedUser() {
        return currentUserProvider.getCurrentUser();
    }
    private boolean isSuperAdmin(User user) {
        return user.getRole() == UserRole.ROLE_SUPER_ADMIN;
    }
    private boolean isAdmin(User user) {
        return user.getRole() == UserRole.ROLE_ADMIN;
    }

    private Branch getAdminBranch(User admin) {
        BusinessException.throwIf(
                admin.getBranch() == null,
                ErrorConstants.ADMIN_MUST_HAVE_BRANCH,
                HttpStatus.FORBIDDEN
        );
        return admin.getBranch();
    }

    private void validateAdminCanManageTarget(User admin, User target) {
        Branch adminBranch = getAdminBranch(admin);

        boolean targetIsUser = target.getRole() == UserRole.ROLE_USER;
        boolean sameBranch = target.getBranch() != null
                && target.getBranch().getUuid().equals(adminBranch.getUuid());

        BusinessException.throwIf(
                !targetIsUser || !sameBranch,
                ErrorConstants.ADMIN_CAN_ONLY_MANAGE_USERS,
                HttpStatus.FORBIDDEN
        );
    }

    private void validateAdminCanCreate(
            User admin,
            UserRole requestedRole,
            Branch requestedBranch
    ) {
        Branch adminBranch = getAdminBranch(admin);

        boolean allowedRole = requestedRole == UserRole.ROLE_USER;
        boolean sameBranch = requestedBranch != null
                && requestedBranch.getUuid().equals(adminBranch.getUuid());

        BusinessException.throwIf(
                !allowedRole || !sameBranch,
                ErrorConstants.ADMIN_CAN_ONLY_MANAGE_USERS,
                HttpStatus.FORBIDDEN
        );
    }
}
