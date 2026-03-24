package com.analisis.news.infrastructure.adapter.in.web;

import com.analisis.news.application.usecase.ProcessNewsUseCase;
import com.analisis.news.domain.model.News;
import com.analisis.news.infrastructure.adapter.in.web.dto.NewsRequestDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/news")
@RequiredArgsConstructor
public class NewsController {

    private final ProcessNewsUseCase processNewsUseCase;
    private final com.analisis.news.application.usecase.GetAllNewsUseCase getAllNewsUseCase;
    private final com.analisis.news.application.usecase.DeleteAllNewsUseCase deleteAllNewsUseCase;

    @DeleteMapping
    public ResponseEntity<Void> deleteAllNews() {
        deleteAllNewsUseCase.execute();
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<java.util.List<News>> getAllNews() {
        return ResponseEntity.ok(getAllNewsUseCase.getAll());
    }

    @PostMapping
    public ResponseEntity<String> processNews(@Valid @RequestBody NewsRequestDTO request) {
        // Mapeamos el DTO de la API al dominio (sólo la información inicial)
        News news = News.builder()
                .title(request.getTitle())
                .url(request.getUrl())
                .content(request.getContent()) // Cargar contenido inyectado por user
                .createdAt(LocalDateTime.now())
                .build();
                
        // El caso de uso se encarga de ejecutar la recolección y análisis de manera asíncrona (Virtual Threads)
        processNewsUseCase.processAsync(news);
        
        return ResponseEntity.accepted().body("El procesamiento de la noticia ha comenzado en segundo plano.");
    }
}
