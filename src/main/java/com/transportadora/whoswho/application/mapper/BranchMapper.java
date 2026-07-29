package com.transportadora.whoswho.application.mapper;

import com.transportadora.whoswho.application.dto.branch.BranchDTO;
import com.transportadora.whoswho.application.dto.branch.CreateBranchDTO;
import com.transportadora.whoswho.application.dto.branch.UpdateBranchDTO;
import com.transportadora.whoswho.domain.model.Branch;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
    componentModel = "spring",
    uses = {
            StateMapper.class,
            CountryMapper.class
    },
    injectionStrategy = InjectionStrategy.CONSTRUCTOR,
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface BranchMapper {

    BranchDTO toDTO(Branch entity);

    List<BranchDTO> toDTOList(List<Branch> entities);

    Branch toEntity(CreateBranchDTO dto);

    Branch toEntity(UpdateBranchDTO dto);
}
