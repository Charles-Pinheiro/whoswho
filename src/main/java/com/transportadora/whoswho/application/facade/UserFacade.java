package com.transportadora.whoswho.application.facade;

import com.transportadora.whoswho.application.dto.user.CreateUserDTO;
import com.transportadora.whoswho.application.dto.user.UpdateUserDTO;
import com.transportadora.whoswho.application.dto.user.UserDTO;
import com.transportadora.whoswho.application.mapper.UserMapper;
import com.transportadora.whoswho.application.usecase.UserUseCase;
import com.transportadora.whoswho.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UserFacade {

    private final UserUseCase useCase;
    private final UserMapper mapper;

    @Transactional(readOnly = true)
    public List<UserDTO> getAll() {
        return mapper.toDTOList(useCase.getAll());
    }

    @Transactional(readOnly = true)
    public UserDTO getByUuid(UUID uuid) {
        return mapper.toDTO(useCase.getByUuid(uuid));
    }

    @Transactional
    public UserDTO create(CreateUserDTO dto) {
        User user = mapper.toEntity(dto);
        user = useCase.create(user, dto.branchUuid());

        return mapper.toDTO(user);
    }

    @Transactional
    public UserDTO update(UUID uuid, UpdateUserDTO dto) {
        User user = mapper.toEntity(dto);
        user = useCase.update(uuid, user, dto.branchUuid());

        return mapper.toDTO(user);
    }

    @Transactional
    public void delete(UUID uuid) {
        useCase.delete(uuid);
    }
}
