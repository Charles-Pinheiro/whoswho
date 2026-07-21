package com.transportadora.whoswho.application.facade;

import com.transportadora.whoswho.domain.country.CountryDTO;
import com.transportadora.whoswho.domain.country.CreateCountryDTO;
import com.transportadora.whoswho.domain.country.UpdateCountryDTO;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Component
public class CountryFacade {

    @Transactional(readOnly = true)
    public List<CountryDTO> getAll() {
        return List.of();
    }

    @Transactional(readOnly = true)
    public CountryDTO getByUuid(UUID uuid) {
        return new CountryDTO();
    }

    @Transactional
    public CountryDTO create(CreateCountryDTO dto) {
        return new CountryDTO();
    }

    @Transactional
    public CountryDTO update(UUID uuid, UpdateCountryDTO dto) {
        return new CountryDTO();
    }

    @Transactional
    public void delete(UUID uuid) {
    }
}
