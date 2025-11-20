package com.controladoria.api.infra.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.controladoria.api.domain.entity.Document;

@Repository
public interface DocumentRepository extends JpaRepository<Document, UUID> {
    List<Document> findBySolicitationId(UUID solicitationId);
}