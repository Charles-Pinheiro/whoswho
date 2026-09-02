package com.transportadora.whoswho.infrastructure.web.controller;

import com.transportadora.whoswho.application.dto.user.CreateUserDTO;
import com.transportadora.whoswho.application.dto.user.UpdateUserDTO;
import com.transportadora.whoswho.application.dto.user.UserDTO;
import com.transportadora.whoswho.application.facade.UserFacade;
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
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserFacade facade;

    @GetMapping
    public ResponseEntity<List<UserDTO>> getAll() {
        List<UserDTO> response = facade.getAll();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<UserDTO> getByUuid(
            @PathVariable UUID uuid
    ) {
        UserDTO response = facade.getByUuid(uuid);

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<UserDTO> create(
            @RequestBody @Valid CreateUserDTO request
    ) {
        UserDTO response = facade.create(request);

        return ResponseEntity.created(URI.create("/api/users/" + response.uuid())).body(response);
    }

    @PatchMapping("/{uuid}")
    public ResponseEntity<UserDTO> update(
            @PathVariable UUID uuid, @RequestBody @Valid UpdateUserDTO request
    ) {
        UserDTO response = facade.update(uuid, request);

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
