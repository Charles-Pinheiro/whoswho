package com.transportadora.whoswho.application.mapper;

import com.transportadora.whoswho.application.dto.country.CountryDTO;
import com.transportadora.whoswho.application.dto.country.CountryUuidDTO;
import com.transportadora.whoswho.application.dto.country.CreateCountryDTO;
import com.transportadora.whoswho.application.dto.country.UpdateCountryDTO;
import com.transportadora.whoswho.domain.model.Country;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
    componentModel = "spring",
    injectionStrategy = InjectionStrategy.CONSTRUCTOR,
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface CountryMapper {

    CountryDTO toDTO(Country entity);

    List<CountryDTO> toDTOList(List<Country> entities);

    Country toEntity(CreateCountryDTO dto);

    Country toEntity(UpdateCountryDTO dto);

    Country toEntity(CountryUuidDTO dto);
}
