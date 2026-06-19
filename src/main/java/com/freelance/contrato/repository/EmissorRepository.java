package com.freelance.contrato.repository;

import com.freelance.contrato.entity.Emissor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EmissorRepository extends JpaRepository<Emissor, UUID> {
}
