package com.transportadora.whoswho.application.service;

import com.transportadora.whoswho.domain.model.Country;
import com.transportadora.whoswho.domain.model.Region;

import java.util.List;
import java.util.UUID;

public interface RegionService {

    List<Region> getAll();

    Region getByUuid(UUID uuid);

    Region create(Region region, Country country);

    Region update(UUID uuid, Region region, Country country);

    void delete(UUID uuid);
}
