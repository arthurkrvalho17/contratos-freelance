package com.freelance.contrato.entity;

import com.freelance.contrato.enums.ContratoStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "contrato")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Contrato {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String numero;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emissor_id", nullable = false)
    private Emissor emissor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ContratoStatus status;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String objeto;

    @Column(nullable = false)
    private BigDecimal valorTotal;

    private String formaPagamento;

    private LocalDate prazoEntrega;

    private BigDecimal multaAtrasoPct;

    private LocalDate dataAssinatura;

    private OffsetDateTime pagoEm;

    private String pdfUrl;

    @Column(nullable = false)
    private OffsetDateTime criadoEm;

    @OneToMany(mappedBy = "contrato", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ContratoEtapa> etapas = new ArrayList<>();

    @OneToMany(mappedBy = "contrato", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ContratoClausula> clausulas = new ArrayList<>();
}
