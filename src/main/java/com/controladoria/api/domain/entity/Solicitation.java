package com.controladoria.api.domain.entity;

import com.controladoria.api.domain.model.SolicitationPriority;
import com.controladoria.api.domain.model.SolicitationStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "solicitacoes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Solicitation {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private SolicitationStatus status = SolicitationStatus.PENDENTE;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private SolicitationPriority prioridade = SolicitationPriority.BAIXA;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> pescador;

    @Column(length = 120)
    private String municipio;

    @Column(length = 2)
    private String estado;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> analysis;

    @OneToMany(mappedBy = "solicitation", cascade = CascadeType.ALL)
    private List<Document> documentos;

    @OneToOne(mappedBy = "solicitation", cascade = CascadeType.ALL)
    private EligibilityResult eligibilityResult;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}