package com.controladoria.api.domain.service;

import com.controladoria.api.domain.entity.Document;
import com.controladoria.api.domain.entity.Solicitation;
import com.controladoria.api.domain.model.DocumentClassification;
import com.controladoria.api.infra.external.GeminiGateway;
import com.controladoria.api.infra.external.S3Gateway;
import com.controladoria.api.infra.repository.DocumentRepository;
import com.controladoria.api.infra.repository.SolicitationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SolicitationService {

    private final S3Gateway s3Gateway;
    private final GeminiGateway geminiGateway;
    private final FileExtractionService fileExtractionService;
    private final SolicitationRepository solicitationRepository;
    private final DocumentRepository documentRepository;

    @Transactional
    public Document uploadAndClassify(String solicitationId, MultipartFile file) throws IOException {
        // 1. Busca/Cria solicitação
        Solicitation solicitation = solicitationRepository.findById(java.util.UUID.fromString(solicitationId))
                .orElseGet(() -> solicitationRepository.save(new Solicitation()));

        // 2. Upload S3
        String s3Key = s3Gateway.uploadFile(
                file.getOriginalFilename(),
                file.getInputStream(),
                file.getSize(),
                file.getContentType()
        );

        // 3. Extração de Texto (OCR) <-- AQUI A MÁGICA
        String extractedText = fileExtractionService.extractText(file);
        
        // Se o PDF for imagem pura (sem texto selecionável), o Tika pode retornar vazio.
        // Nesse caso, enviamos um aviso, ou usaríamos Tesseract (OCR de imagem), 
        // mas para simplificar, vamos enviar o que tiver.
        if (extractedText.isEmpty()) {
            extractedText = "Nome do arquivo: " + file.getOriginalFilename() + " (Texto não extraído)";
        }

        // 4. Chama IA com o CONTEÚDO REAL
        // Limitamos a 2000 caracteres para não estourar tokens do Gemini na demo
        String textPreview = extractedText.length() > 2000 ? extractedText.substring(0, 2000) : extractedText;
        String classificationResult = geminiGateway.classifyDocument(textPreview);

        // 5. Salva
        Document document = Document.builder()
                .solicitation(solicitation)
                .nomeArquivo(file.getOriginalFilename())
                .mimetype(file.getContentType())
                .s3Key(s3Key)
                .uploadedBy("user-system")
                .uploadedAt(LocalDateTime.now())
                .status("CLASSIFIED")
                .build();

        try {
            document.setClassificacao(DocumentClassification.valueOf(classificationResult));
        } catch (Exception e) {
            document.setClassificacao(DocumentClassification.OUTRO);
        }

        return documentRepository.save(document);
    }
}