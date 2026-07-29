package com.transportadora.whoswho.application.service;

import com.transportadora.whoswho.application.exception.BusinessException;
import com.transportadora.whoswho.application.exception.ErrorConstants;
import com.transportadora.whoswho.domain.model.Region;
import com.transportadora.whoswho.domain.model.State;
import com.transportadora.whoswho.domain.repository.StateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StateServiceImpl implements StateService {

    private final StateRepository repository;

    @Override
    public List<State> getAll() {
        return repository.findAllByActiveIsTrue();
    }

    @Override
    public State getByUuid(UUID uuid) {
        return repository.findByUuidAndActiveIsTrue(uuid)
                .orElseThrow(BusinessException.notFound(State.class));
    }

    @Override
    public State create(State state, Region region) {
        String acronym = state.getAcronym().toUpperCase();
        state.setAcronym(acronym);
        state.setRegion(region);

        BusinessException.throwIf(
                repository.existsByRegionAndName(region, state.getName()),
                ErrorConstants.STATE_NAME_ALREADY_EXISTS,
                HttpStatus.BAD_REQUEST
        );

        BusinessException.throwIf(
                repository.existsByRegionAndAcronym(region, acronym),
                ErrorConstants.STATE_ACRONYM_ALREADY_EXISTS,
                HttpStatus.BAD_REQUEST
        );

        return repository.save(state);
    }

    @Override
    public State update(UUID uuid, State state, Region region) {
        State toUpdate = getByUuid(uuid);

        Region targetRegion = Optional.ofNullable(region)
                .orElse(toUpdate.getRegion());

        String targetName = Optional.ofNullable(state.getName())
                .orElse(toUpdate.getName());

        String targetAcronym = Optional.ofNullable(state.getAcronym())
                .map(String::toUpperCase)
                .orElse(toUpdate.getAcronym());

        boolean changedRegion = region != null
                && !region.getUuid().equals(toUpdate.getRegion().getUuid());

        boolean changedName = state.getName() != null
                && !state.getName().equals(toUpdate.getName());

        boolean changedAcronym = state.getAcronym() != null
                && !targetAcronym.equals(toUpdate.getAcronym());

        if (changedRegion || changedName) {
            BusinessException.throwIf(
                    repository.existsByRegionAndName(targetRegion, targetName),
                    ErrorConstants.STATE_NAME_ALREADY_EXISTS,
                    HttpStatus.BAD_REQUEST
            );
        }

        if (changedRegion || changedAcronym) {
            BusinessException.throwIf(
                    repository.existsByRegionAndAcronym(targetRegion, targetAcronym),
                    ErrorConstants.STATE_ACRONYM_ALREADY_EXISTS,
                    HttpStatus.BAD_REQUEST
            );
        }

        Optional.ofNullable(state.getName()).ifPresent(toUpdate::setName);
        Optional.ofNullable(state.getAcronym()).ifPresent(acronym -> toUpdate.setAcronym(acronym.toUpperCase()));
        Optional.ofNullable(region).ifPresent(toUpdate::setRegion);

        return repository.save(toUpdate);
    }

    @Override
    public void delete(UUID uuid) {
        State state = getByUuid(uuid);

        state.setActive(Boolean.FALSE);

        repository.save(state);
    }
}
