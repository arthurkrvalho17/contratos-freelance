package com.freelance.contrato.service;

import com.freelance.contrato.dto.CreateContratoRequest;
import com.freelance.contrato.dto.UpdateStatusRequest;
import com.freelance.contrato.entity.Contrato;
import com.freelance.contrato.entity.ContratoClausula;
import com.freelance.contrato.entity.ContratoEtapa;
import com.freelance.contrato.enums.ContratoStatus;
import com.freelance.contrato.exception.ContratoNotFoundException;
import com.freelance.contrato.repository.ContratoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ContratoService {

    private final ContratoRepository repository;
    private final EmissorService emissorService;
    private final ClienteService clienteService;

    @Transactional
    public Contrato criar(CreateContratoRequest request) {
        var emissor = emissorService.buscarPorId(request.emissorId());
        var cliente = clienteService.buscarPorId(request.clienteId());

        var valorTotal = request.etapas().stream()
                .map(e -> e.valor())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        var contrato = Contrato.builder()
                .numero(gerarNumero())
                .emissor(emissor)
                .cliente(cliente)
                .status(ContratoStatus.RASCUNHO)
                .objeto(request.objeto())
                .valorTotal(valorTotal)
                .formaPagamento(request.formaPagamento())
                .prazoEntrega(request.prazoEntrega())
                .multaAtrasoPct(request.multaAtrasoPct())
                .criadoEm(OffsetDateTime.now())
                .build();

        var etapas = request.etapas().stream()
                .map(e -> ContratoEtapa.builder()
                        .contrato(contrato)
                        .ordem(e.ordem())
                        .descricao(e.descricao())
                        .valor(e.valor())
                        .prazoDias(e.prazoDias())
                        .build())
                .toList();
        contrato.getEtapas().addAll(etapas);

        if (request.clausulas() != null) {
            var clausulas = request.clausulas().stream()
                    .map(c -> ContratoClausula.builder()
                            .contrato(contrato)
                            .ordem(c.ordem())
                            .titulo(c.titulo())
                            .texto(c.texto())
                            .build())
                    .toList();
            contrato.getClausulas().addAll(clausulas);
        }

        return repository.save(contrato);
    }

    @Transactional(readOnly = true)
    public Contrato buscarPorId(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new ContratoNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public List<Contrato> listarTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Contrato> listarPorStatus(ContratoStatus status) {
        return repository.findByStatus(status);
    }

    @Transactional
    public Contrato atualizarStatus(UUID id, UpdateStatusRequest request) {
        var contrato = buscarPorId(id);
        contrato.setStatus(request.status());
        return repository.save(contrato);
    }

    private String gerarNumero() {
        var ano = LocalDate.now().getYear();
        var sufixo = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        return "CTR-" + ano + "-" + sufixo;
    }
}
