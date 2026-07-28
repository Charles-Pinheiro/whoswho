package com.transportadora.whoswho.application.facade;

import com.transportadora.whoswho.application.dto.state.CreateStateDTO;
import com.transportadora.whoswho.application.dto.state.StateDTO;
import com.transportadora.whoswho.application.dto.state.UpdateStateDTO;
import com.transportadora.whoswho.application.mapper.StateMapper;
import com.transportadora.whoswho.application.usecase.StateUseCase;
import com.transportadora.whoswho.domain.model.State;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class StateFacade {

    private final StateMapper mapper;
    private final StateUseCase useCase;

    @Transactional(readOnly = true)
    public List<StateDTO> getAll() {
        return mapper.toDTOList(useCase.getAll());
    }

    @Transactional(readOnly = true)
    public StateDTO getByUuid(UUID uuid) {
        return mapper.toDTO(useCase.getByUuid(uuid));
    }

    @Transactional
    public StateDTO create(CreateStateDTO dto) {
        State state = mapper.toEntity(dto);
        state = useCase.create(state, dto.regionUuid());

        return mapper.toDTO(state);
    }

    @Transactional
    public StateDTO update(UUID uuid, UpdateStateDTO dto) {
        State state = mapper.toEntity(dto);
        state = useCase.update(uuid, state, dto.regionUuid());

        return mapper.toDTO(state);
    }

    @Transactional
    public void delete(UUID uuid) {
        useCase.delete(uuid);
    }
}
