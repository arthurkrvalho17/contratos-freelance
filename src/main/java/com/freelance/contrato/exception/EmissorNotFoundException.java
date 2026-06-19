package com.freelance.contrato.exception;

import java.util.UUID;

public class EmissorNotFoundException extends NotFoundException {

    public EmissorNotFoundException(UUID id) {
        super("Emissor não encontrado: " + id);
    }
}
