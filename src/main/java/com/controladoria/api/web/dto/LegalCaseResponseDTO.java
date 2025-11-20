package com.controladoria.api.web.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LegalCaseResponseDTO {
    private String id;
    private String numeroProcesso;
    private String tribunal;
    private String orgaoJulgador;
    private String classeProcessual;
    private String assunto;
    private String situacao;
    private LocalDateTime dataAjuizamento;
    private Integer movimentacoes;
    private LocalDateTime ultimaMovimentacao;
    private String ultimaMovimentacaoDescricao;
    private String prioridade;
    private String status;
    private List<MovementDTO> movements;
    
    @Data
    @Builder
    public static class MovementDTO {
        private LocalDateTime data;
        private String descricao;
    }
}