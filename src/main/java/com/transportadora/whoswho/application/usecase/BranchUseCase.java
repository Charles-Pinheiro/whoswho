package com.transportadora.whoswho.application.usecase;

import com.transportadora.whoswho.domain.model.Branch;

import java.util.List;
import java.util.UUID;

public interface BranchUseCase {

    List<Branch> getAll();

    Branch getByUuid(UUID uuid);

    Branch create(Branch branch, UUID countryUuid, UUID stateUuid);

    Branch update(UUID uuid, Branch branch, UUID countryUuid, UUID stateUuid);

    void delete(UUID uuid);
}
