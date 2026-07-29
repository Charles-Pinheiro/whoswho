package com.transportadora.whoswho.application.service;

import com.transportadora.whoswho.domain.model.Branch;
import com.transportadora.whoswho.domain.model.Country;
import com.transportadora.whoswho.domain.model.State;

import java.util.List;
import java.util.UUID;

public interface BranchService {

    List<Branch> getAll();

    Branch getByUuid(UUID uuid);

    Branch create(Branch branch, Country country, State state);

    Branch update(UUID uuid, Branch branch, Country country, State state);

    void delete(UUID uuid);
}
