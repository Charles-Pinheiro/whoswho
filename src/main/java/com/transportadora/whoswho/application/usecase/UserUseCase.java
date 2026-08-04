package com.transportadora.whoswho.application.usecase;

import com.transportadora.whoswho.domain.model.User;

import java.util.List;
import java.util.UUID;

public interface UserUseCase {

    List<User> getAll();

    User getByUuid(UUID uuid);

    User create(User state, UUID branchUuid);

    User update(UUID uuid, User user, UUID branchUuid);

    void delete(UUID uuid);
}
