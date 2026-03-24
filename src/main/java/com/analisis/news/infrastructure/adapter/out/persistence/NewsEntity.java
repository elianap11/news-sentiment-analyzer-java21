package com.analisis.news.infrastructure.adapter.out.persistence;

import com.analisis.news.domain.model.Sentiment;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "news")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewsEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String content;
    
    private String url;
    
    @Enumerated(EnumType.STRING)
    private Sentiment sentiment;
    
    private LocalDateTime createdAt;
}
