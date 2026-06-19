package com.freelance.contrato.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record ClausulaRequest(

        @NotNull @PositiveOrZero Integer ordem,
        @NotBlank String titulo,
        @NotBlank String texto
) {}
