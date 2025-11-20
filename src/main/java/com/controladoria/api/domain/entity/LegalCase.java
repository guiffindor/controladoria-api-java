package com.controladoria.api.domain.entity;

import com.controladoria.api.domain.model.ProcessPriority;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "legal_cases")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LegalCase {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "numero_processo", nullable = false, unique = true, length = 25)
    private String numeroProcesso;

    @Column(length = 100)
    private String tribunal;

    @Column(name = "orgao_julgador", length = 150)
    private String orgaoJulgador;

    @Column(name = "classe_processual", length = 150)
    private String classeProcessual;

    @Column(length = 200)
    private String assunto;

    @Column(length = 100)
    private String situacao;

    @Column(name = "data_ajuizamento")
    private LocalDateTime dataAjuizamento;

    @Builder.Default
    private Integer movimentacoes = 0;

    @Column(name = "ultima_movimentacao")
    private LocalDateTime ultimaMovimentacao;

    @Column(name = "ultima_movimentacao_descricao")
    private String ultimaMovimentacaoDescricao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private ProcessPriority prioridade = ProcessPriority.BAIXA;

    @Column(length = 50)
    private String status;

    @Column(name = "last_synced_at")
    private LocalDateTime lastSyncedAt;

    @OneToMany(mappedBy = "legalCase", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<LegalCaseMovement> movements;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}