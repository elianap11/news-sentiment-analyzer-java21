package com.analisis.news.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class NewsRequestDTO {
    @NotBlank(message = "El título no puede estar vacío")
    private String title;
    
    @NotBlank(message = "La URL no puede estar vacía")
    private String url;
    
    private String content; // Permite el envío crudo del artículo
}
