package com.freelance.contrato.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CreateEmissorRequest(

        @NotBlank String nome,
        String cpfCnpj,
        String endereco,
        @NotBlank @Email String email,
        String telefone
) {}
