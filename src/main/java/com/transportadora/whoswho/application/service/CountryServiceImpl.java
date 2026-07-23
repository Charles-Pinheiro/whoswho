package com.transportadora.whoswho.application.service;

import com.transportadora.whoswho.application.exception.BusinessException;
import com.transportadora.whoswho.application.exception.ErrorConstants;
import com.transportadora.whoswho.domain.model.Country;
import com.transportadora.whoswho.domain.repository.CountryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryService {

    private final CountryRepository repository;

    @Override
    public List<Country> getAll() {
        return repository.findAllByActiveIsTrue();
    }

    @Override
    public Country getByUuid(UUID uuid) {
        return repository.findByUuid(uuid)
                .orElseThrow(BusinessException.notFound(Country.class));
    }

    @Override
    public Country create(Country country) {
        BusinessException.throwIf(
                repository.existsByCode(country.getCode()),
                ErrorConstants.COUNTRY_CODE_ALREADY_EXISTS,
                HttpStatus.BAD_REQUEST
        );

        country.setCode(country.getCode().toUpperCase());

        return repository.save(country);
    }

    @Override
    public Country update(UUID uuid, Country country) {
        Country toUpdate = getByUuid(uuid);

        Optional.ofNullable(country.getName()).ifPresent(toUpdate::setName);

        BusinessException.throwIf(
                repository.existsByCode(country.getCode()),
                ErrorConstants.COUNTRY_CODE_ALREADY_EXISTS,
                HttpStatus.BAD_REQUEST
        );

        if (country.getCode() != null) {
            toUpdate.setCode(country.getCode().toUpperCase());
        }

        return repository.save(toUpdate);
    }

    @Override
    public void delete(UUID uuid) {
        Country country = getByUuid(uuid);

        country.setActive(Boolean.FALSE);

        repository.save(country);
    }
}
