package com.controladoria.api.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class LegalCaseRequestDTO {
    @NotBlank(message = "O número do processo é obrigatório")
    @Pattern(regexp = "^\\d{20}$", message = "O número do processo deve ter 20 dígitos numéricos")
    private String numeroProcesso;
}