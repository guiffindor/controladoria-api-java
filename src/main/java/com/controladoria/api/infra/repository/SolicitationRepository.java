package com.controladoria.api.infra.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.controladoria.api.domain.entity.Solicitation;

@Repository
public interface SolicitationRepository extends JpaRepository<Solicitation, UUID> {
}