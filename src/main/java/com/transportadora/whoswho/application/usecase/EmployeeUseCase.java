package com.transportadora.whoswho.application.usecase;

import com.transportadora.whoswho.domain.model.Employee;

import java.util.List;
import java.util.UUID;

public interface EmployeeUseCase {

    List<Employee> getAll();

    Employee getByUuid(UUID uuid);

    Employee create(Employee employee, UUID branchUuid);

    Employee update(UUID uuid, Employee employee, UUID branchUuid);

    void delete(UUID uuid);
}
