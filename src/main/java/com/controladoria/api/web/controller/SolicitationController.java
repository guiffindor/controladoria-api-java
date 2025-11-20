package com.controladoria.api.web.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.controladoria.api.domain.entity.Document;
import com.controladoria.api.domain.service.SolicitationService;
import com.controladoria.api.web.dto.GeneralResponseDTO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/solicitacoes")
@RequiredArgsConstructor
@Slf4j
public class SolicitationController {

    private final SolicitationService solicitationService;

    @PostMapping(value = "/{id}/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<GeneralResponseDTO<String>> uploadDocument(
            @PathVariable String id,
            @RequestParam("file") MultipartFile file) {
        
        try {
            Document doc = solicitationService.uploadAndClassify(id, file);
            return ResponseEntity.ok(new GeneralResponseDTO<>("Documento salvo com ID: " + doc.getId(), null));
            
        } catch (Exception e) {
            log.error("Erro ao fazer upload do documento para a solicitação {}", id, e);
            
            return ResponseEntity.internalServerError()
                    .body(new GeneralResponseDTO<>(null, "Erro no upload: " + e.getMessage()));
        }
    }
}