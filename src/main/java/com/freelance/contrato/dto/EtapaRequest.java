package com.freelance.contrato.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record EtapaRequest(

        @NotNull @PositiveOrZero Integer ordem,
        @NotBlank String descricao,
        @NotNull @Positive BigDecimal valor,
        Integer prazoDias
) {}
