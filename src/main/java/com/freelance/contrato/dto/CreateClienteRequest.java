package com.freelance.contrato.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateClienteRequest(

        @NotBlank String nome,
        @NotBlank String cpfCnpj,
        String endereco,
        String email,
        String telefone
) {}
