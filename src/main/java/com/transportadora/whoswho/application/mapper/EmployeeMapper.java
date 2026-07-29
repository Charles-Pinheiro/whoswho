package com.transportadora.whoswho.application.mapper;

import com.transportadora.whoswho.application.dto.employee.CreateEmployeeDTO;
import com.transportadora.whoswho.application.dto.employee.EmployeeDTO;
import com.transportadora.whoswho.application.dto.employee.UpdateEmployeeDTO;
import com.transportadora.whoswho.domain.model.Employee;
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
public interface EmployeeMapper {

    EmployeeDTO toDTO(Employee entity);

    List<EmployeeDTO> toDTOList(List<Employee> entities);

    Employee toEntity(CreateEmployeeDTO dto);

    Employee toEntity(UpdateEmployeeDTO dto);
}
