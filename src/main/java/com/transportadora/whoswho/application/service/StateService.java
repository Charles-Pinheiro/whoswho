package com.transportadora.whoswho.application.service;

import com.transportadora.whoswho.domain.model.Region;
import com.transportadora.whoswho.domain.model.State;

import java.util.List;
import java.util.UUID;

public interface StateService {

    List<State> getAll();

    State getByUuid(UUID uuid);

    State create(State state, Region region);

    State update(UUID uuid, State state, Region region);

    void delete(UUID uuid);
}
