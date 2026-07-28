package com.transportadora.whoswho.application.usecase;

import com.transportadora.whoswho.domain.model.Region;

import java.util.List;
import java.util.UUID;

public interface RegionUseCase {

    List<Region> getAll();

    Region getByUuid(UUID uuid);

    Region create(Region region, UUID countryUuid);

    Region update(UUID uuid, Region region, UUID countryUuid);

    void delete(UUID uuid);
}
