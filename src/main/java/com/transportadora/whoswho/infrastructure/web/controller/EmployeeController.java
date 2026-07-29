package com.transportadora.whoswho.infrastructure.web.controller;

import com.transportadora.whoswho.application.dto.employee.CreateEmployeeDTO;
import com.transportadora.whoswho.application.dto.employee.EmployeeDTO;
import com.transportadora.whoswho.application.dto.employee.UpdateEmployeeDTO;
import com.transportadora.whoswho.application.facade.EmployeeFacade;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeFacade facade;

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAll() {
        List<EmployeeDTO> response = facade.getAll();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<EmployeeDTO> getByUuid(
            @PathVariable UUID uuid
    ) {
        EmployeeDTO response = facade.getByUuid(uuid);

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> create(
            @RequestBody @Valid CreateEmployeeDTO request
    ) {
        EmployeeDTO response = facade.create(request);

        return ResponseEntity.created(URI.create("/api/employees/" + response.uuid())).body(response);
    }

    @PatchMapping("/{uuid}")
    public ResponseEntity<EmployeeDTO> update(
            @PathVariable UUID uuid, @RequestBody @Valid UpdateEmployeeDTO request
    ) {
        EmployeeDTO response = facade.update(uuid, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID uuid
    ) {
        facade.delete(uuid);

        return ResponseEntity.noContent().build();
    }
}
