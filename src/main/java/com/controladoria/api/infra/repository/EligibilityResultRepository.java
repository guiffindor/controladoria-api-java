package com.controladoria.api.infra.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.controladoria.api.domain.entity.EligibilityResult;

@Repository
public interface EligibilityResultRepository extends JpaRepository<EligibilityResult, UUID> {
    Optional<EligibilityResult> findBySolicitationId(UUID solicitationId);
}