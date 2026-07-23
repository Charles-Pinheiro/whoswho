package com.transportadora.whoswho.application.usecase;

import com.transportadora.whoswho.application.service.CountryService;
import com.transportadora.whoswho.domain.model.Country;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CountryUseCaseImpl implements CountryUseCase {

    private final CountryService service;

    @Override
    public List<Country> getAll() {
        return service.getAll();
    }

    @Override
    public Country getByUuid(UUID uuid) {
        return service.getByUuid(uuid);
    }

    @Override
    public Country create(Country country) {
        return service.create(country);
    }

    @Override
    public Country update(UUID uuid, Country country) {
        return service.update(uuid, country);
    }

    @Override
    public void delete(UUID uuid) {
        service.delete(uuid);
    }
}
