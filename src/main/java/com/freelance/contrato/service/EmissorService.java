package com.freelance.contrato.service;

import com.freelance.contrato.dto.CreateEmissorRequest;
import com.freelance.contrato.entity.Emissor;
import com.freelance.contrato.exception.EmissorNotFoundException;
import com.freelance.contrato.repository.EmissorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmissorService {

    private final EmissorRepository repository;

    public Emissor criar(CreateEmissorRequest request) {
        var emissor = Emissor.builder()
                .nome(request.nome())
                .cpfCnpj(request.cpfCnpj())
                .endereco(request.endereco())
                .email(request.email())
                .telefone(request.telefone())
                .criadoEm(OffsetDateTime.now())
                .build();
        return repository.save(emissor);
    }

    public Emissor buscarPorId(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new EmissorNotFoundException(id));
    }

    public List<Emissor> listarTodos() {
        return repository.findAll();
    }
}
