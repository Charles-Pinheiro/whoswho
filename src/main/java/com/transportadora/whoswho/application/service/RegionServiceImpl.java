package com.transportadora.whoswho.application.service;

import com.transportadora.whoswho.application.exception.BusinessException;
import com.transportadora.whoswho.application.exception.ErrorConstants;
import com.transportadora.whoswho.domain.model.Country;
import com.transportadora.whoswho.domain.model.Region;
import com.transportadora.whoswho.domain.repository.RegionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RegionServiceImpl implements RegionService {

    private final RegionRepository repository;
    private final CountryService countryService;

    @Override
    public List<Region> getAll() {
        return repository.findAllByActiveIsTrue();
    }

    @Override
    public Region getByUuid(UUID uuid) {
        return repository.findByUuidAndActiveIsTrue(uuid)
                .orElseThrow(BusinessException.notFound(Region.class));
    }

    @Override
    public Region create(Region region, UUID countryUuid) {
        Country country = countryService.getByUuid(countryUuid);
        region.setCountry(country);

        BusinessException.throwIf(
                repository.existsByCountryAndName(country, region.getName()),
                ErrorConstants.REGION_ALREADY_EXISTS,
                HttpStatus.BAD_REQUEST
        );

        return repository.save(region);
    }

    @Override
    public Region update(UUID uuid, Region region, UUID countryUuid) {
        Region toUpdate = getByUuid(uuid);
        Country country = Optional.ofNullable(countryUuid)
                .map(countryService::getByUuid)
                .orElse(toUpdate.getCountry());
        String name = Optional.ofNullable(region.getName()).orElse(toUpdate.getName());

        boolean changedCountry = countryUuid != null && !countryUuid.equals(toUpdate.getCountry().getUuid());
        boolean changedName = region.getName() != null && !region.getName().equals(toUpdate.getName());

        if (changedCountry || changedName) {
            BusinessException.throwIf(
                    repository.existsByCountryAndName(country, name),
                    ErrorConstants.REGION_ALREADY_EXISTS,
                    HttpStatus.BAD_REQUEST
            );
        }

        Optional.ofNullable(region.getName()).ifPresent(toUpdate::setName);
        Optional.ofNullable(countryUuid).ifPresent(ignored -> toUpdate.setCountry(country));

        return repository.save(toUpdate);
    }

    @Override
    public void delete(UUID uuid) {
        Region region = getByUuid(uuid);

        region.setActive(Boolean.FALSE);

        repository.save(region);
    }
}
