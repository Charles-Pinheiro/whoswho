package com.transportadora.whoswho.application.usecase;

import com.transportadora.whoswho.domain.model.Country;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CountryUseCaseImpl implements CountryUseCase {

    @Override
    public List<Country> getAll() {
        return List.of();
    }

    @Override
    public Country getByUuid(UUID uuid) {
        return null;
    }

    @Override
    public Country create(Country country) {
        return null;
    }

    @Override
    public Country update(UUID uuid, Country country) {
        return null;
    }

    @Override
    public void delete(UUID uuid) {

    }
}
