package com.analisis.news.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class News {
    private Long id;
    private String title;
    private String content;
    private String url;
    private Sentiment sentiment;
    private LocalDateTime createdAt;
}
