package com.controladoria.api.infra.external;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.controladoria.api.domain.entity.LegalCase;
import com.controladoria.api.domain.entity.LegalCaseMovement;
import com.controladoria.api.domain.model.ProcessPriority;

@Component
public class DataJudGateway {
    // SIMULAÇÃO PARA TESTES
    // trocar por chamada real com RestTemplate
    public LegalCase findCaseByNumber(String numeroProcesso) {
        LegalCase legalCase = LegalCase.builder()
                .numeroProcesso(numeroProcesso)
                .tribunal("TJMA")
                .orgaoJulgador("1ª Vara Cível de São Luís")
                .classeProcessual("Procedimento Comum")
                .assunto("Dano Moral")
                .situacao("EM ANDAMENTO")
                .dataAjuizamento(LocalDateTime.now().minusMonths(6))
                .prioridade(ProcessPriority.MEDIA)
                .status("ATIVO")
                .lastSyncedAt(LocalDateTime.now())
                .build();

        List<LegalCaseMovement> movements = new ArrayList<>();
        movements.add(LegalCaseMovement.builder()
                .legalCase(legalCase)
                .movementDate(LocalDateTime.now().minusDays(2))
                .description("Conclusos para despacho")
                .build());
        
        legalCase.setMovements(movements);
        legalCase.setMovimentacoes(movements.size());
        
        return legalCase;
    }
}