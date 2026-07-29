package com.transportadora.whoswho.application.usecase;

import com.transportadora.whoswho.application.service.BranchService;
import com.transportadora.whoswho.application.service.CountryService;
import com.transportadora.whoswho.application.service.StateService;
import com.transportadora.whoswho.domain.model.Branch;
import com.transportadora.whoswho.domain.model.Country;
import com.transportadora.whoswho.domain.model.State;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class BranchUseCaseImpl implements BranchUseCase {

    private final BranchService service;
    private final CountryService countryService;
    private final StateService stateService;

    @Override
    public List<Branch> getAll() {
        return service.getAll();
    }

    @Override
    public Branch getByUuid(UUID uuid) {
        return service.getByUuid(uuid);
    }

    @Override
    public Branch create(Branch branch, UUID countryUuid, UUID stateUuid) {
        Country country = countryService.getByUuid(countryUuid);
        State state = Optional.ofNullable(stateUuid)
                .map(stateService::getByUuid)
                .orElse(null);

        return service.create(branch, country, state);
    }

    @Override
    public Branch update(UUID uuid, Branch branch, UUID countryUuid, UUID stateUuid) {
        Country country = Optional.ofNullable(countryUuid)
                .map(countryService::getByUuid)
                .orElse(null);

        State state = Optional.ofNullable(stateUuid)
                .map(stateService::getByUuid)
                .orElse(null);

        return service.update(uuid, branch, country, state);
    }

    @Override
    public void delete(UUID uuid) {
        service.delete(uuid);
    }
}
