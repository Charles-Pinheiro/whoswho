package com.transportadora.whoswho.application.usecase;

import com.transportadora.whoswho.application.service.BranchService;
import com.transportadora.whoswho.application.service.EmployeeService;
import com.transportadora.whoswho.domain.model.Branch;
import com.transportadora.whoswho.domain.model.Employee;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class EmployeeUseCaseImpl implements EmployeeUseCase {

    private final EmployeeService service;
    private final BranchService branchService;

    @Override
    public List<Employee> getAll() {
        return service.getAll();
    }

    @Override
    public Employee getByUuid(UUID uuid) {
        return service.getByUuid(uuid);
    }

    @Override
    public Employee create(Employee employee, UUID branchUuid) {
        Branch branch = branchService.getByUuid(branchUuid);

        return service.create(employee, branch);
    }

    @Override
    public Employee update(UUID uuid, Employee employee, UUID branchUuid) {
        Branch branch = Optional.ofNullable(branchUuid)
                .map(branchService::getByUuid)
                .orElse(null);

        return service.update(uuid, employee, branch);
    }

    @Override
    public void delete(UUID uuid) {
        service.delete(uuid);
    }
}
