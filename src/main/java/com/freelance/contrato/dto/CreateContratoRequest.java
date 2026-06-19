package com.freelance.contrato.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record CreateContratoRequest(

        @NotNull UUID emissorId,
        @NotNull UUID clienteId,
        @NotBlank String objeto,
        String formaPagamento,
        LocalDate prazoEntrega,
        BigDecimal multaAtrasoPct,
        @NotEmpty @Valid List<EtapaRequest> etapas,
        @Valid List<ClausulaRequest> clausulas
) {}
