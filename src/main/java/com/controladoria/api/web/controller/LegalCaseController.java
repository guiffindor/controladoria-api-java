package com.controladoria.api.web.controller;

import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.controladoria.api.domain.entity.LegalCase;
import com.controladoria.api.domain.entity.LegalCaseMovement;
import com.controladoria.api.domain.service.GetLegalCaseService;
import com.controladoria.api.web.dto.GeneralResponseDTO;
import com.controladoria.api.web.dto.LegalCaseResponseDTO;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/processos")
@RequiredArgsConstructor
public class LegalCaseController {

    private final GetLegalCaseService getLegalCaseService;

    @GetMapping("/consultar/{numeroProcesso}")
    public ResponseEntity<GeneralResponseDTO<LegalCaseResponseDTO>> consultar(
            @PathVariable String numeroProcesso) {
        
        try {
            LegalCase legalCase = getLegalCaseService.execute(numeroProcesso);
            LegalCaseResponseDTO response = mapToDTO(legalCase);
            
            return ResponseEntity.ok(new GeneralResponseDTO<>(response, null));
            
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(404)
                    .body(new GeneralResponseDTO<>(null, e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new GeneralResponseDTO<>(null, "Erro interno: " + e.getMessage()));
        }
    }

    // SUBSTITUIR POR MAPSTRUCPT FUTURAMENTE
    private LegalCaseResponseDTO mapToDTO(LegalCase entity) {
        return LegalCaseResponseDTO.builder()
                .id(entity.getId().toString())
                .numeroProcesso(entity.getNumeroProcesso())
                .tribunal(entity.getTribunal())
                .orgaoJulgador(entity.getOrgaoJulgador())
                .classeProcessual(entity.getClasseProcessual())
                .assunto(entity.getAssunto())
                .situacao(entity.getSituacao())
                .dataAjuizamento(entity.getDataAjuizamento())
                .movimentacoes(entity.getMovimentacoes())
                .prioridade(entity.getPrioridade().name())
                .status(entity.getStatus())
                .movements(entity.getMovements().stream().map(this::mapMovement).collect(Collectors.toList()))
                .build();
    }

    private LegalCaseResponseDTO.MovementDTO mapMovement(LegalCaseMovement mov) {
        return LegalCaseResponseDTO.MovementDTO.builder()
                .data(mov.getMovementDate())
                .descricao(mov.getDescription())
                .build();
    }
}