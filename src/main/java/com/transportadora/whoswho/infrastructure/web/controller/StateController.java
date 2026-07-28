package com.transportadora.whoswho.infrastructure.web.controller;

import com.transportadora.whoswho.application.dto.state.CreateStateDTO;
import com.transportadora.whoswho.application.dto.state.StateDTO;
import com.transportadora.whoswho.application.dto.state.UpdateStateDTO;
import com.transportadora.whoswho.application.facade.StateFacade;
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
@RequestMapping("/api/states")
@RequiredArgsConstructor
public class StateController {

    private final StateFacade facade;

    @GetMapping
    public ResponseEntity<List<StateDTO>> getAll() {
        List<StateDTO> response = facade.getAll();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<StateDTO> getByUuid(
            @PathVariable UUID uuid
    ) {
        StateDTO response = facade.getByUuid(uuid);

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<StateDTO> create(
            @RequestBody @Valid CreateStateDTO request
    ) {
        StateDTO response = facade.create(request);

        return ResponseEntity.created(URI.create("/api/states/" + response.uuid())).body(response);
    }

    @PatchMapping("/{uuid}")
    public ResponseEntity<StateDTO> update(
            @PathVariable UUID uuid, @RequestBody @Valid UpdateStateDTO request
    ) {
        StateDTO response = facade.update(uuid, request);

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
