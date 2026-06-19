package com.freelance.contrato.repository;

import com.freelance.contrato.entity.Contrato;
import com.freelance.contrato.enums.ContratoStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ContratoRepository extends JpaRepository<Contrato, UUID> {

    List<Contrato> findByStatus(ContratoStatus status);
}
