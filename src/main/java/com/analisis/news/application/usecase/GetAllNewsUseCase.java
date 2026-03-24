package com.analisis.news.application.usecase;

import com.analisis.news.domain.model.News;
import com.analisis.news.domain.port.out.NewsRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllNewsUseCase {

    private final NewsRepositoryPort newsRepositoryPort;

    public List<News> getAll() {
        return newsRepositoryPort.findAll();
    }
}
