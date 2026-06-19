package com.freelance.contrato.controller;

import com.freelance.contrato.dto.CreateEmissorRequest;
import com.freelance.contrato.entity.Emissor;
import com.freelance.contrato.service.EmissorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/emissores")
@RequiredArgsConstructor
public class EmissorController {

    private final EmissorService service;

    @PostMapping
    public ResponseEntity<Emissor> criar(@RequestBody @Valid CreateEmissorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Emissor> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<Emissor>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }
}
