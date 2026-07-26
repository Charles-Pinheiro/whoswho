package com.transportadora.whoswho.application.mapper;

import com.transportadora.whoswho.application.dto.region.CreateRegionDTO;
import com.transportadora.whoswho.application.dto.region.RegionDTO;
import com.transportadora.whoswho.application.dto.region.UpdateRegionDTO;
import com.transportadora.whoswho.domain.model.Region;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
    componentModel = "spring",
    injectionStrategy = InjectionStrategy.CONSTRUCTOR,
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface RegionMapper {

    @Mapping(target = "countryUuid", source = "country.uuid")
    @Mapping(target = "countryName", source = "country.name")
    RegionDTO toDTO(Region entity);

    List<RegionDTO> toDTOList(List<Region> entities);

    Region toEntity(CreateRegionDTO dto);

    Region toEntity(UpdateRegionDTO dto);
}
