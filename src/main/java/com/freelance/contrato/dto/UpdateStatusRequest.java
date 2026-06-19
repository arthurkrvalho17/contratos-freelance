package com.freelance.contrato.dto;

import com.freelance.contrato.enums.ContratoStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest(@NotNull ContratoStatus status) {}
