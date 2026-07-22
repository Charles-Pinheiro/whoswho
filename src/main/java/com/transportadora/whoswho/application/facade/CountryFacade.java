package com.transportadora.whoswho.application.facade;

import com.transportadora.whoswho.application.dto.country.CountryDTO;
import com.transportadora.whoswho.application.dto.country.CreateCountryDTO;
import com.transportadora.whoswho.application.dto.country.UpdateCountryDTO;
import com.transportadora.whoswho.application.mapper.CountryMapper;
import com.transportadora.whoswho.application.usecase.CountryUseCase;
import com.transportadora.whoswho.domain.model.Country;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CountryFacade {

    private final CountryMapper mapper;
    private final CountryUseCase useCase;

    @Transactional(readOnly = true)
    public List<CountryDTO> getAll() {
        return mapper.toDTOList(useCase.getAll());
    }

    @Transactional(readOnly = true)
    public CountryDTO getByUuid(UUID uuid) {
        return mapper.toDTO(useCase.getByUuid(uuid));
    }

    @Transactional
    public CountryDTO create(CreateCountryDTO dto) {
        Country country = mapper.toEntity(dto);
        country = useCase.create(country);

        return mapper.toDTO(country);
    }

    @Transactional
    public CountryDTO update(UUID uuid, UpdateCountryDTO dto) {
        Country country = mapper.toEntity(dto);
        country = useCase.update(uuid, country);

        return mapper.toDTO(country);
    }

    @Transactional
    public void delete(UUID uuid) {
        useCase.delete(uuid);
    }
}
