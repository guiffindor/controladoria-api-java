package com.controladoria.api.domain.service;

import java.io.IOException;

import org.apache.tika.Tika;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class FileExtractionService {

    private final Tika tika;

    public FileExtractionService() {
        this.tika = new Tika();
        this.tika.setMaxStringLength(100 * 1024);
    }

    public String extractText(MultipartFile file) {
        try {
            return tika.parseToString(file.getInputStream());
        } catch (IOException | org.apache.tika.exception.TikaException e) {
            log.error("Erro ao extrair texto do arquivo: {}", file.getOriginalFilename(), e);
            return "";
        }
    }
}