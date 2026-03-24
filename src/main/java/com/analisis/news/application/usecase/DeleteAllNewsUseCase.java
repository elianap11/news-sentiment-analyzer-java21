package com.analisis.news.application.usecase;

import com.analisis.news.domain.port.out.NewsRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteAllNewsUseCase {

    private final NewsRepositoryPort newsRepositoryPort;

    public void execute() {
        System.out.println("Limpiando base de datos de noticias...");
        newsRepositoryPort.deleteAll();
    }
}
