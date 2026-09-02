package com.transportadora.whoswho.application.service;

import com.transportadora.whoswho.domain.model.Branch;
import com.transportadora.whoswho.domain.model.User;

import java.util.List;
import java.util.UUID;

public interface UserService {

    List<User> getAll();

    User getByUuid(UUID uuid);

    User getByEmail(String email);

    User create(User user, Branch branch);

    User update(UUID uuid, User user, Branch branch);

    void delete(UUID uuid);
}
