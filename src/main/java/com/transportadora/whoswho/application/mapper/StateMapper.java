package com.transportadora.whoswho.application.mapper;

import com.transportadora.whoswho.application.dto.state.CreateStateDTO;
import com.transportadora.whoswho.application.dto.state.StateDTO;
import com.transportadora.whoswho.application.dto.state.UpdateStateDTO;
import com.transportadora.whoswho.domain.model.State;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
    componentModel = "spring",
    uses = {
            RegionMapper.class
    },
    injectionStrategy = InjectionStrategy.CONSTRUCTOR,
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface StateMapper {

    StateDTO toDTO(State entity);

    List<StateDTO> toDTOList(List<State> entities);

    State toEntity(CreateStateDTO dto);

    State toEntity(UpdateStateDTO dto);
}
