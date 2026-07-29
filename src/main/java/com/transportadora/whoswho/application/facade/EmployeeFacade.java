package com.transportadora.whoswho.application.facade;

import com.transportadora.whoswho.application.dto.employee.CreateEmployeeDTO;
import com.transportadora.whoswho.application.dto.employee.EmployeeDTO;
import com.transportadora.whoswho.application.dto.employee.UpdateEmployeeDTO;
import com.transportadora.whoswho.application.mapper.EmployeeMapper;
import com.transportadora.whoswho.application.usecase.EmployeeUseCase;
import com.transportadora.whoswho.domain.model.Employee;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class EmployeeFacade {

    private final EmployeeMapper mapper;
    private final EmployeeUseCase useCase;

    @Transactional(readOnly = true)
    public List<EmployeeDTO> getAll() {
        return mapper.toDTOList(useCase.getAll());
    }

    @Transactional(readOnly = true)
    public EmployeeDTO getByUuid(UUID uuid) {
        return mapper.toDTO(useCase.getByUuid(uuid));
    }

    @Transactional
    public EmployeeDTO create(CreateEmployeeDTO dto) {
        Employee employee = mapper.toEntity(dto);
        employee = useCase.create(employee, dto.branchUuid());

        return mapper.toDTO(employee);
    }

    @Transactional
    public EmployeeDTO update(UUID uuid, UpdateEmployeeDTO dto) {
        Employee employee = mapper.toEntity(dto);
        employee = useCase.update(uuid, employee, dto.branchUuid());

        return mapper.toDTO(employee);
    }

    @Transactional
    public void delete(UUID uuid) {
        useCase.delete(uuid);
    }
}
