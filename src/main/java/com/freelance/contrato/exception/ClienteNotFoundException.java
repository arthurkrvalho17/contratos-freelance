package com.freelance.contrato.exception;

import java.util.UUID;

public class ClienteNotFoundException extends NotFoundException {

    public ClienteNotFoundException(UUID id) {
        super("Cliente não encontrado: " + id);
    }
}
