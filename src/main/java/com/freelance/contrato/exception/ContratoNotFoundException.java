package com.freelance.contrato.exception;

import java.util.UUID;

public class ContratoNotFoundException extends NotFoundException {

    public ContratoNotFoundException(UUID id) {
        super("Contrato não encontrado: " + id);
    }
}
