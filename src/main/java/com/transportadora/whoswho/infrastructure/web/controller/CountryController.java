package com.transportadora.whoswho.infrastructure.web.controller;

import com.transportadora.whoswho.application.dto.country.CountryDTO;
import com.transportadora.whoswho.application.dto.country.CreateCountryDTO;
import com.transportadora.whoswho.application.dto.country.UpdateCountryDTO;
import com.transportadora.whoswho.application.facade.CountryFacade;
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
@RequestMapping("/api/countries")
@RequiredArgsConstructor
public class CountryController {

    private final CountryFacade facade;

    @GetMapping
    public ResponseEntity<List<CountryDTO>> getAll() {
        List<CountryDTO> response = facade.getAll();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<CountryDTO> getByUuid(
            @PathVariable UUID uuid
    ) {
        CountryDTO response = facade.getByUuid(uuid);

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<CountryDTO> create(
            @RequestBody @Valid CreateCountryDTO request
    ) {
        CountryDTO response = facade.create(request);

        return ResponseEntity.created(URI.create("/api/countries/" + response.uuid())).body(response);
    }

    @PatchMapping("/{uuid}")
    public ResponseEntity<CountryDTO> update(
            @PathVariable UUID uuid, @RequestBody @Valid UpdateCountryDTO request
    ) {
        CountryDTO response = facade.update(uuid, request);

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
