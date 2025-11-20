package com.controladoria.api.infra.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.controladoria.api.domain.entity.LegalCase;

@Repository
public interface LegalCaseRepository extends JpaRepository<LegalCase, UUID> {
    Optional<LegalCase> findByNumeroProcesso(String numeroProcesso);
    @Query("SELECT l FROM LegalCase l WHERE l.lastSyncedAt IS NULL OR l.lastSyncedAt < :staleBefore")
    List<LegalCase> findStaleCases(LocalDateTime staleBefore);
}