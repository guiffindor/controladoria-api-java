package com.controladoria.api.infra.external;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Component
@Slf4j // <--- (1) Cria automaticamente o logger
public class GeminiGateway {

    private final RestClient restClient;
    private final String apiKey;

    public GeminiGateway(@Value("${app.gemini.api-key}") String apiKey) {
        this.apiKey = apiKey;
        this.restClient = RestClient.create();
    }

    @SuppressWarnings("unchecked")
    public String classifyDocument(String textContent) {
        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=" + apiKey;

        var requestBody = Map.of(
            "contents", List.of(
                Map.of("parts", List.of(
                    Map.of("text", "Classifique este documento. Responda APENAS com uma das categorias: CERTIFICADO_DE_REGULARIDADE, CAEPF, DECLARACAO_DE_RESIDENCIA, CNIS, TERMO_DE_REPRESENTACAO, PROCURACAO, GPS_E_COMPROVANTE, BIOMETRIA, CIN, CPF, REAP, OUTRO. \n\nTexto:\n" + textContent)
                ))
            )
        );

        try {
            Map<String, Object> response = restClient.post()
                    .uri(url)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(requestBody)
                    .retrieve()
                    .body(new ParameterizedTypeReference<Map<String, Object>>() {});

            if (response == null) return "ERRO_RESPOSTA_NULA";

            List<Map<String, Object>> candidates = (List<Map<String, Object>>) response.get("candidates");
            if (candidates == null || candidates.isEmpty()) return "ERRO_SEM_CANDIDATOS";

            Map<String, Object> firstCandidate = candidates.get(0);
            Map<String, Object> content = (Map<String, Object>) firstCandidate.get("content");
            
            List<Map<String, Object>> parts = (List<Map<String, Object>>) content.get("parts");
            if (parts == null || parts.isEmpty()) return "ERRO_SEM_PARTES";

            Map<String, Object> firstPart = parts.get(0);
            
            String text = (String) firstPart.get("text");
            return text != null ? text.trim() : "ERRO_TEXTO_NULO";

        } catch (Exception e) {
            // (2) Jeito correto: Grava o erro no log do servidor
            log.error("Erro ao classificar documento com Gemini", e);
            return "ERRO_CLASSIFICACAO";
        }
    }
}