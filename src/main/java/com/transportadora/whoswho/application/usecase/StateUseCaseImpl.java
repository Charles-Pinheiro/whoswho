package com.transportadora.whoswho.application.usecase;

import com.transportadora.whoswho.application.service.RegionService;
import com.transportadora.whoswho.application.service.StateService;
import com.transportadora.whoswho.domain.model.Region;
import com.transportadora.whoswho.domain.model.State;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class StateUseCaseImpl implements StateUseCase {

    private final StateService service;
    private final RegionService regionService;

    @Override
    public List<State> getAll() {
        return service.getAll();
    }

    @Override
    public State getByUuid(UUID uuid) {
        return service.getByUuid(uuid);
    }

    @Override
    public State create(State state, UUID regionUuid) {
        Region region = regionService.getByUuid(regionUuid);

        return service.create(state, region);
    }

    @Override
    public State update(UUID uuid, State state, UUID regionUuid) {
        Region region = Optional.ofNullable(regionUuid)
                .map(regionService::getByUuid)
                .orElse(null);

        return service.update(uuid, state, region);
    }

    @Override
    public void delete(UUID uuid) {
        service.delete(uuid);
    }
}
