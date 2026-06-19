package com.freelance.contrato.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "emissor")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Emissor {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String nome;

    private String cpfCnpj;

    private String endereco;

    @Column(nullable = false)
    private String email;

    private String telefone;

    @Column(nullable = false)
    private OffsetDateTime criadoEm;
}
