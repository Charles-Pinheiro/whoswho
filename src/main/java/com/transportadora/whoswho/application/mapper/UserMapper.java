package com.transportadora.whoswho.application.mapper;

import com.transportadora.whoswho.application.dto.user.CreateUserDTO;
import com.transportadora.whoswho.application.dto.user.UpdateUserDTO;
import com.transportadora.whoswho.application.dto.user.UserDTO;
import com.transportadora.whoswho.domain.model.User;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
    componentModel = "spring",
    uses = {
            BranchMapper.class
    },
    injectionStrategy = InjectionStrategy.CONSTRUCTOR,
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface UserMapper {

    UserDTO toDTO(User entity);

    List<UserDTO> toDTOList(List<User> entities);

    User toEntity(CreateUserDTO dto);

    User toEntity(UpdateUserDTO dto);
}
