package com.transportadora.whoswho.application.service;

import com.transportadora.whoswho.application.exception.BusinessException;
import com.transportadora.whoswho.application.exception.ErrorConstants;
import com.transportadora.whoswho.domain.model.Branch;
import com.transportadora.whoswho.domain.model.Employee;
import com.transportadora.whoswho.domain.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    @Override
    public List<Employee> getAll() {
        return repository.findAllByActiveIsTrue();
    }

    @Override
    public Employee getByUuid(UUID uuid) {
        return repository.findByUuidAndActiveIsTrue(uuid)
                .orElseThrow(BusinessException.notFound(Employee.class));
    }

    @Override
    public Employee create(Employee employee, Branch branch) {
        String email = normalizeEmail(employee.getEmail());
        employee.setEmail(email);

        BusinessException.throwIf(
                repository.existsByEmailAndActiveIsTrue(email),
                ErrorConstants.EMPLOYEE_EMAIL_ALREADY_EXISTS,
                HttpStatus.BAD_REQUEST
        );

        validatePhoneUniqueness(employee.getPhone());

        employee.setBranch(branch);

        return repository.save(employee);
    }

    @Override
    public Employee update(UUID uuid, Employee employee, Branch branch) {
        Employee toUpdate = getByUuid(uuid);

        String normalizedEmail = Optional.ofNullable(employee.getEmail())
                .map(this::normalizeEmail)
                .orElse(null);

        boolean changedEmail = normalizedEmail != null
                && !normalizedEmail.equals(toUpdate.getEmail());

        boolean changedPhone = employee.getPhone() != null
                && !employee.getPhone().equals(toUpdate.getPhone());

        if (changedEmail) {
            BusinessException.throwIf(
                    repository.existsByEmailAndActiveIsTrue(normalizedEmail),
                    ErrorConstants.EMPLOYEE_EMAIL_ALREADY_EXISTS,
                    HttpStatus.BAD_REQUEST
            );
        }

        if (changedPhone) {
            validatePhoneUniqueness(employee.getPhone());
        }

        Optional.ofNullable(employee.getName()).ifPresent(toUpdate::setName);
        Optional.ofNullable(employee.getJobTitle()).ifPresent(toUpdate::setJobTitle);
        Optional.ofNullable(normalizedEmail).ifPresent(toUpdate::setEmail);
        Optional.ofNullable(employee.getPhone()).ifPresent(toUpdate::setPhone);
        Optional.ofNullable(branch).ifPresent(toUpdate::setBranch);

        return repository.save(toUpdate);
    }

    @Override
    public void delete(UUID uuid) {
        Employee employee = getByUuid(uuid);

        employee.setActive(Boolean.FALSE);

        repository.save(employee);
    }

    private void validatePhoneUniqueness(String phone) {
        if (phone == null || phone.isBlank()) {
            return;
        }

        BusinessException.throwIf(
                repository.existsByPhoneAndActiveIsTrue(phone),
                ErrorConstants.EMPLOYEE_PHONE_ALREADY_EXISTS,
                HttpStatus.BAD_REQUEST
        );
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase();
    }
}
