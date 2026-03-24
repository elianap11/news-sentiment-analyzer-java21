package com.analisis.news.infrastructure.adapter.out.api;

import com.analisis.news.domain.model.News;
import com.analisis.news.domain.port.out.NewsExternalClientPort;
import com.analisis.news.infrastructure.adapter.out.api.dto.ExternalNewsResponseDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Optional;

@Component
public class NewsExternalClientAdapter implements NewsExternalClientPort {

    private final RestClient restClient;

    public NewsExternalClientAdapter() {
        // Inicializamos RestClient de Spring Boot 3
        this.restClient = RestClient.builder()
                .baseUrl("https://jsonplaceholder.typicode.com") // URL Placeholder de prueba
                .build();
    }

    @Override
    public Optional<News> fetchNewsDetails(String url) {
        try {
            // Simulamos obtener la noticia de una API de agregadores ("posts/1" de Jsonplaceholder)
            ExternalNewsResponseDTO responseDTO = restClient.get()
                    .uri("/posts/1")
                    .retrieve()
                    .body(ExternalNewsResponseDTO.class);

            if (responseDTO != null) {
                // Mapeamos el DTO al Domain Model parcialmente
                News partialNews = News.builder()
                        .content(responseDTO.getBody())
                        .build();
                return Optional.of(partialNews);
            }
        } catch (RestClientException ex) {
            System.err.println("Error obteniendo detalles desde la API externa: " + ex.getMessage());
        }
        return Optional.empty();
    }
}
