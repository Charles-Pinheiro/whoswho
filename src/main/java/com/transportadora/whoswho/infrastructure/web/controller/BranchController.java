package com.transportadora.whoswho.infrastructure.web.controller;

import com.transportadora.whoswho.application.dto.branch.BranchDTO;
import com.transportadora.whoswho.application.dto.branch.CreateBranchDTO;
import com.transportadora.whoswho.application.dto.branch.UpdateBranchDTO;
import com.transportadora.whoswho.application.facade.BranchFacade;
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
@RequestMapping("/api/branches")
@RequiredArgsConstructor
public class BranchController {

    private final BranchFacade facade;

    @GetMapping
    public ResponseEntity<List<BranchDTO>> getAll() {
        List<BranchDTO> response = facade.getAll();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<BranchDTO> getByUuid(
            @PathVariable UUID uuid
    ) {
        BranchDTO response = facade.getByUuid(uuid);

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<BranchDTO> create(
            @RequestBody @Valid CreateBranchDTO request
    ) {
        BranchDTO response = facade.create(request);

        return ResponseEntity.created(URI.create("/api/branches/" + response.uuid())).body(response);
    }

    @PatchMapping("/{uuid}")
    public ResponseEntity<BranchDTO> update(
            @PathVariable UUID uuid, @RequestBody @Valid UpdateBranchDTO request
    ) {
        BranchDTO response = facade.update(uuid, request);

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
