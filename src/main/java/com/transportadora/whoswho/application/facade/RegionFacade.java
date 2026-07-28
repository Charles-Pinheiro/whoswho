package com.transportadora.whoswho.application.facade;

import com.transportadora.whoswho.application.dto.region.CreateRegionDTO;
import com.transportadora.whoswho.application.dto.region.RegionDTO;
import com.transportadora.whoswho.application.dto.region.UpdateRegionDTO;
import com.transportadora.whoswho.application.mapper.RegionMapper;
import com.transportadora.whoswho.application.usecase.RegionUseCase;
import com.transportadora.whoswho.domain.model.Region;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class RegionFacade {

    private final RegionMapper mapper;
    private final RegionUseCase useCase;

    @Transactional(readOnly = true)
    public List<RegionDTO> getAll() {
        return mapper.toDTOList(useCase.getAll());
    }

    @Transactional(readOnly = true)
    public RegionDTO getByUuid(UUID uuid) {
        return mapper.toDTO(useCase.getByUuid(uuid));
    }

    @Transactional
    public RegionDTO create(CreateRegionDTO dto) {
        Region region = mapper.toEntity(dto);
        region = useCase.create(region, dto.countryUuid());

        return mapper.toDTO(region);
    }

    @Transactional
    public RegionDTO update(UUID uuid, UpdateRegionDTO dto) {
        Region region = mapper.toEntity(dto);
        region = useCase.update(uuid, region, dto.countryUuid());

        return mapper.toDTO(region);
    }

    @Transactional
    public void delete(UUID uuid) {
        useCase.delete(uuid);
    }
}
