package com.transportadora.whoswho.application.usecase;

import com.transportadora.whoswho.application.exception.BusinessException;
import com.transportadora.whoswho.application.exception.ErrorConstants;
import com.transportadora.whoswho.application.service.CountryService;
import com.transportadora.whoswho.application.service.RegionService;
import com.transportadora.whoswho.domain.model.Country;
import com.transportadora.whoswho.domain.model.Region;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class RegionUseCaseImpl implements RegionUseCase {

    private final RegionService service;
    private final CountryService countryService;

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
        Country country = countryService.getByUuid(countryUuid);

        return service.create(region, country);
    }

    @Override
    public Region update(UUID uuid, Region region, UUID countryUuid) {
        Country country = Optional.ofNullable(countryUuid)
                .map(countryService::getByUuid)
                .orElse(null);

        return service.update(uuid, region, country);
    }

    @Override
    public void delete(UUID uuid) {
        service.delete(uuid);
    }
}
