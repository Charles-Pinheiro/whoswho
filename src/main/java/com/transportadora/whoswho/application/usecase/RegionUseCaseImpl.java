package com.transportadora.whoswho.application.usecase;

import com.transportadora.whoswho.application.service.RegionService;
import com.transportadora.whoswho.domain.model.Region;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class RegionUseCaseImpl implements RegionUseCase {

    private final RegionService service;

    @Override
    public List<Region> getAll() {
        return service.getAll();
    }

    @Override
    public Region getByUuid(UUID uuid) {
        return service.getByUuid(uuid);
    }

    @Override
    public Region create(Region region, UUID countryUuid) {
        return service.create(region, countryUuid);
    }

    @Override
    public Region update(UUID uuid, Region region, UUID countryUuid) {
        return service.update(uuid, region, countryUuid);
    }

    @Override
    public void delete(UUID uuid) {
        service.delete(uuid);
    }
}
