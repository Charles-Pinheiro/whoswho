package com.transportadora.whoswho.application.service;

import com.transportadora.whoswho.domain.model.Country;

import java.util.List;
import java.util.UUID;

public interface CountryService {

    List<Country> getAll();

    Country getByUuid(UUID uuid);

    Country create(Country country);

    Country update(UUID uuid, Country country);

    void delete(UUID uuid);
}
