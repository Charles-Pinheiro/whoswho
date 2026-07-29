package com.transportadora.whoswho.application.service;

import com.transportadora.whoswho.application.exception.BusinessException;
import com.transportadora.whoswho.application.exception.ErrorConstants;
import com.transportadora.whoswho.domain.model.Branch;
import com.transportadora.whoswho.domain.model.Country;
import com.transportadora.whoswho.domain.model.State;
import com.transportadora.whoswho.domain.repository.BranchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BranchServiceImpl implements BranchService {

    private final BranchRepository repository;

    @Override
    public List<Branch> getAll() {
        return repository.findAllByActiveIsTrue();
    }

    @Override
    public Branch getByUuid(UUID uuid) {
        return repository.findByUuidAndActiveIsTrue(uuid)
                .orElseThrow(BusinessException.notFound(Branch.class));
    }

    @Override
    public Branch create(Branch branch, Country country, State state) {
        validateStateCountry(state, country);

        BusinessException.throwIf(
                repository.existsByName(branch.getName()),
                ErrorConstants.BRANCH_NAME_ALREADY_EXISTS,
                HttpStatus.BAD_REQUEST
        );

        BusinessException.throwIf(
                repository.existsByAddress(branch.getAddress()),
                ErrorConstants.BRANCH_ADDRESS_ALREADY_EXISTS,
                HttpStatus.BAD_REQUEST
        );

        branch.setCountry(country);
        branch.setState(state);

        return repository.save(branch);
    }

    @Override
    public Branch update(UUID uuid, Branch branch, Country country, State state) {
        Branch toUpdate = getByUuid(uuid);

        Country targetCountry = Optional.ofNullable(country)
                .orElse(toUpdate.getCountry());

        State targetState = Optional.ofNullable(state)
                .orElse(toUpdate.getState());

        validateStateCountry(targetState, targetCountry);

        boolean changedName = branch.getName() != null
                && !branch.getName().equals(toUpdate.getName());

        boolean changedAddress = branch.getAddress() != null
                && !branch.getAddress().equals(toUpdate.getAddress());

        if (changedName) {
            BusinessException.throwIf(
                    repository.existsByName(branch.getName()),
                    ErrorConstants.BRANCH_NAME_ALREADY_EXISTS,
                    HttpStatus.BAD_REQUEST
            );
        }

        if (changedAddress) {
            BusinessException.throwIf(
                    repository.existsByAddress(branch.getAddress()),
                    ErrorConstants.BRANCH_ADDRESS_ALREADY_EXISTS,
                    HttpStatus.BAD_REQUEST
            );
        }

        Optional.ofNullable(branch.getName()).ifPresent(toUpdate::setName);
        Optional.ofNullable(branch.getCity()).ifPresent(toUpdate::setCity);
        Optional.ofNullable(branch.getAddress()).ifPresent(toUpdate::setAddress);
        Optional.ofNullable(branch.getPhone()).ifPresent(toUpdate::setPhone);
        Optional.ofNullable(country).ifPresent(toUpdate::setCountry);
        Optional.ofNullable(state).ifPresent(toUpdate::setState);

        return repository.save(toUpdate);
    }

    @Override
    public void delete(UUID uuid) {
        Branch branch = getByUuid(uuid);

        branch.setActive(Boolean.FALSE);

        repository.save(branch);
    }

    private void validateStateCountry(State state, Country country) {
        if (state == null) {
            return;
        }

        BusinessException.throwIf(
                !state.getRegion().getCountry().getUuid().equals(country.getUuid()),
                ErrorConstants.BRANCH_STATE_DOES_NOT_BELONG_TO_COUNTRY,
                HttpStatus.BAD_REQUEST
        );
    }
}
