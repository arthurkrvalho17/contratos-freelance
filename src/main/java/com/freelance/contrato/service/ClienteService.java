package com.freelance.contrato.service;

import com.freelance.contrato.dto.CreateClienteRequest;
import com.freelance.contrato.entity.Cliente;
import com.freelance.contrato.exception.ClienteNotFoundException;
import com.freelance.contrato.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository repository;

    public Cliente criar(CreateClienteRequest request) {
        var cliente = Cliente.builder()
                .nome(request.nome())
                .cpfCnpj(request.cpfCnpj())
                .endereco(request.endereco())
                .email(request.email())
                .telefone(request.telefone())
                .criadoEm(OffsetDateTime.now())
                .build();
        return repository.save(cliente);
    }

    public Cliente buscarPorId(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException(id));
    }

    public List<Cliente> listarTodos() {
        return repository.findAll();
    }
}
