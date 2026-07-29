package com.transportadora.whoswho.application.service;

import com.transportadora.whoswho.domain.model.Branch;
import com.transportadora.whoswho.domain.model.Employee;

import java.util.List;
import java.util.UUID;

public interface EmployeeService {

    List<Employee> getAll();

    Employee getByUuid(UUID uuid);

    Employee create(Employee employee, Branch branch);

    Employee update(UUID uuid, Employee employee, Branch branch);

    void delete(UUID uuid);
}
