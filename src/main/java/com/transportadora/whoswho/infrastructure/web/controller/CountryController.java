package com.transportadora.whoswho.infrastructure.web.controller;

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
import java.util.UUID;

@RestController
@RequestMapping("/api/countries")
@RequiredArgsConstructor
public class CountryController {

    @GetMapping
    public ResponseEntity<String> getAll() {
        return ResponseEntity.ok("response");
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<String> getByUuid(
            @PathVariable UUID uuid
    ) {
        return ResponseEntity.ok("response");
    }

    @PostMapping
    public ResponseEntity<String> create(
            @RequestBody @Valid String request
    ) {
        return ResponseEntity.created(URI.create("/tasks/" + "response.uuid")).body("response");
    }

    @PatchMapping("/{uuid}")
    public ResponseEntity<String> update(
            @PathVariable UUID uuid, @RequestBody @Valid String request
    ) {
        return ResponseEntity.ok("response");
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<String> delete(
            @PathVariable UUID uuid
    ) {
        return ResponseEntity.ok("response");
    }
}
