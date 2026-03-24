package com.analisis.news.infrastructure.adapter.out.api.dto;

import lombok.Data;

@Data
public class ExternalNewsResponseDTO {
    private String title;
    private String body; // Asumiremos "body" como el contenido textual
}
