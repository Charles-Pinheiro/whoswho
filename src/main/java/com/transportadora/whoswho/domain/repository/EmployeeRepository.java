package com.transportadora.whoswho.domain.repository;

import com.transportadora.whoswho.domain.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findAllByActiveIsTrue();

    Optional<Employee> findByUuidAndActiveIsTrue(UUID uuid);

    Boolean existsByEmailAndActiveIsTrue(String email);

    Boolean existsByPhoneAndActiveIsTrue(String phone);
}
