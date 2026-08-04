package com.transportadora.whoswho.application.usecase;

import com.transportadora.whoswho.application.service.BranchService;
import com.transportadora.whoswho.application.service.UserService;
import com.transportadora.whoswho.domain.model.Branch;
import com.transportadora.whoswho.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UserUseCaseImpl implements UserUseCase {

    private final UserService service;
    private final BranchService branchService;

    @Override
    public List<User> getAll() {
        return service.getAll();
    }

    @Override
    public User getByUuid(UUID uuid) {
        return service.getByUuid(uuid);
    }

    @Override
    public User create(User state, UUID branchUuid) {
        Branch branch = Optional.ofNullable(branchUuid)
                .map(branchService::getByUuid)
                .orElse(null);

        return service.create(state, branch);
    }

    @Override
    public User update(UUID uuid, User user, UUID branchUuid) {
        Branch branch = Optional.ofNullable(branchUuid)
                .map(branchService::getByUuid)
                .orElse(null);

        return service.update(uuid, user, branch);
    }

    @Override
    public void delete(UUID uuid) {
        service.delete(uuid);
    }
}
