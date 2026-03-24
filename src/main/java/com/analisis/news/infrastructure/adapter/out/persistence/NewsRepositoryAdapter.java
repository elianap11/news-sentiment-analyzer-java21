package com.analisis.news.infrastructure.adapter.out.persistence;

import com.analisis.news.domain.model.News;
import com.analisis.news.domain.port.out.NewsRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class NewsRepositoryAdapter implements NewsRepositoryPort {

    private final SpringDataNewsRepository repository;

    @Override
    public News save(News news) {
        NewsEntity entity = NewsEntity.builder()
                .id(news.getId())
                .title(news.getTitle())
                .content(news.getContent())
                .url(news.getUrl())
                .sentiment(news.getSentiment())
                .createdAt(news.getCreatedAt())
                .build();
                
        NewsEntity saved = repository.save(entity);
        
        return News.builder()
                .id(saved.getId())
                .title(saved.getTitle())
                .content(saved.getContent())
                .url(saved.getUrl())
                .sentiment(saved.getSentiment())
                .createdAt(saved.getCreatedAt())
                .build();
    }

    @Override
    public Optional<News> findById(Long id) {
        return repository.findById(id).map(entity -> News.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .content(entity.getContent())
                .url(entity.getUrl())
                .sentiment(entity.getSentiment())
                .createdAt(entity.getCreatedAt())
                .build());
    }

    @Override
    public java.util.List<News> findAll() {
        return repository.findAll().stream()
                .map(entity -> News.builder()
                        .id(entity.getId())
                        .title(entity.getTitle())
                        .content(entity.getContent())
                        .url(entity.getUrl())
                        .sentiment(entity.getSentiment())
                        .createdAt(entity.getCreatedAt())
                        .build())
                .toList();
    }

    @Override
    public void deleteAll() {
        repository.deleteAll();
    }
}
