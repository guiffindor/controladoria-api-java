package com.controladoria.api.domain.service;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.controladoria.api.domain.entity.LegalCase;
import com.controladoria.api.infra.external.DataJudGateway;
import com.controladoria.api.infra.repository.LegalCaseRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GetLegalCaseService {

    private final LegalCaseRepository repository;
    private final DataJudGateway dataJudGateway;

    @Transactional
    public LegalCase execute(String numeroProcesso) {
        String cleanNumber = numeroProcesso.replaceAll("\\D", "");
        
        Optional<LegalCase> localCase = repository.findByNumeroProcesso(cleanNumber);
        if (localCase.isPresent()) {
            return localCase.get();
        }

        LegalCase externalCase = dataJudGateway.findCaseByNumber(cleanNumber);
        
        if (externalCase == null) {
            throw new IllegalArgumentException("Processo não encontrado no tribunal.");
        }

        return repository.save(externalCase);
    }
}