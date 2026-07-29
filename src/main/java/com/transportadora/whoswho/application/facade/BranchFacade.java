package com.transportadora.whoswho.application.facade;

import com.transportadora.whoswho.application.dto.branch.BranchDTO;
import com.transportadora.whoswho.application.dto.branch.CreateBranchDTO;
import com.transportadora.whoswho.application.dto.branch.UpdateBranchDTO;
import com.transportadora.whoswho.application.mapper.BranchMapper;
import com.transportadora.whoswho.application.usecase.BranchUseCase;
import com.transportadora.whoswho.domain.model.Branch;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class BranchFacade {

    private final BranchMapper mapper;
    private final BranchUseCase useCase;

    @Transactional(readOnly = true)
    public List<BranchDTO> getAll() {
        return mapper.toDTOList(useCase.getAll());
    }

    @Transactional(readOnly = true)
    public BranchDTO getByUuid(UUID uuid) {
        return mapper.toDTO(useCase.getByUuid(uuid));
    }

    @Transactional
    public BranchDTO create(CreateBranchDTO dto) {
        Branch branch = mapper.toEntity(dto);
        branch = useCase.create(branch, dto.countryUuid(), dto.stateUuid());

        return mapper.toDTO(branch);
    }

    @Transactional
    public BranchDTO update(UUID uuid, UpdateBranchDTO dto) {
        Branch branch = mapper.toEntity(dto);
        branch = useCase.update(uuid, branch, dto.countryUuid(), dto.stateUuid());

        return mapper.toDTO(branch);
    }

    @Transactional
    public void delete(UUID uuid) {
        useCase.delete(uuid);
    }
}
