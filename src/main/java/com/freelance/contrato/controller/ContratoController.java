package com.freelance.contrato.controller;

import com.freelance.contrato.dto.CreateContratoRequest;
import com.freelance.contrato.dto.UpdateStatusRequest;
import com.freelance.contrato.entity.Contrato;
import com.freelance.contrato.enums.ContratoStatus;
import com.freelance.contrato.service.ContratoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/contratos")
@RequiredArgsConstructor
public class ContratoController {

    private final ContratoService service;

    @PostMapping
    public ResponseEntity<Contrato> criar(@RequestBody @Valid CreateContratoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contrato> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<Contrato>> listar(@RequestParam(required = false) ContratoStatus status) {
        if (status != null) {
            return ResponseEntity.ok(service.listarPorStatus(status));
        }
        return ResponseEntity.ok(service.listarTodos());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Contrato> atualizarStatus(
            @PathVariable UUID id,
            @RequestBody @Valid UpdateStatusRequest request) {
        return ResponseEntity.ok(service.atualizarStatus(id, request));
    }
}
