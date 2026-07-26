package com.transportadora.whoswho.infrastructure.web.controller;

import com.transportadora.whoswho.application.dto.region.CreateRegionDTO;
import com.transportadora.whoswho.application.dto.region.RegionDTO;
import com.transportadora.whoswho.application.dto.region.UpdateRegionDTO;
import com.transportadora.whoswho.application.facade.RegionFacade;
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
@RequestMapping("/api/regions")
@RequiredArgsConstructor
public class RegionController {

    private final RegionFacade facade;

    @GetMapping
    public ResponseEntity<List<RegionDTO>> getAll() {
        List<RegionDTO> response = facade.getAll();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<RegionDTO> getByUuid(
            @PathVariable UUID uuid
    ) {
        RegionDTO response = facade.getByUuid(uuid);

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<RegionDTO> create(
            @RequestBody @Valid CreateRegionDTO request
    ) {
        RegionDTO response = facade.create(request);

        return ResponseEntity.created(URI.create("/api/regions/" + response.uuid())).body(response);
    }

    @PatchMapping("/{uuid}")
    public ResponseEntity<RegionDTO> update(
            @PathVariable UUID uuid, @RequestBody @Valid UpdateRegionDTO request
    ) {
        RegionDTO response = facade.update(uuid, request);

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
