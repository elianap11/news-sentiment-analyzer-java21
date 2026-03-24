package com.analisis.news.infrastructure.adapter.out.ai;

import com.analisis.news.application.port.SentimentAnalyzer;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfiguration {

    @Bean
    public ChatLanguageModel chatLanguageModel() {
        System.out.println("Conectando con el motor de última generación: Gemini 3 Flash Preview");
        
        // Obtenemos la key directo del entorno del SO (evitamos fallos de variables en application.properties)
        String apiKey = System.getenv("GOOGLE_AI_GEMINI_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            System.err.println("PRECAUCIÓN: GOOGLE_AI_GEMINI_KEY no está definida en las variables de entorno de tu terminal local.");
        }

        return GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gemini-3-flash-preview")
                .build();
    }

    @Bean
    public SentimentAnalyzer sentimentAnalyzer(ChatLanguageModel chatLanguageModel) {
        return AiServices.builder(SentimentAnalyzer.class)
                .chatLanguageModel(chatLanguageModel)
                .build();
    }
}
