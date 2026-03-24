package com.analisis.news.domain.port.out;

import com.analisis.news.domain.model.News;
import java.util.List;
import java.util.Optional;

public interface NewsRepositoryPort {
    News save(News news);
    Optional<News> findById(Long id);
    List<News> findAll();
    void deleteAll();
}
