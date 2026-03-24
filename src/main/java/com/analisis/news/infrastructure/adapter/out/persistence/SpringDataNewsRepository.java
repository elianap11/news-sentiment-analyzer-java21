package com.analisis.news.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataNewsRepository extends JpaRepository<NewsEntity, Long> {
}
