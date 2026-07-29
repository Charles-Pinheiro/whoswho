package com.transportadora.whoswho.application.usecase;

import com.transportadora.whoswho.domain.model.State;

import java.util.List;
import java.util.UUID;

public interface StateUseCase {

    List<State> getAll();

    State getByUuid(UUID uuid);

    State create(State state, UUID regionUuid);

    State update(UUID uuid, State state, UUID regionUuid);

    void delete(UUID uuid);
}
