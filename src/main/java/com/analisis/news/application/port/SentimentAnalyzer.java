package com.analisis.news.application.port;

import com.analisis.news.domain.model.Sentiment;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

/**
 * Puerto de Aplicación para el análisis de sentimiento impulsado por IA.
 * Lo alojamos en la capa de Application para evitar atar el Dominio directamente
 * a las anotaciones de un framework de IA específico.
 */
public interface SentimentAnalyzer {

    @UserMessage("Analizá el sentimiento del siguiente texto y responde únicamente con una de estas tres palabras: POSITIVE, NEGATIVE o NEUTRAL. Texto: {{text}}")
    Sentiment analyze(@V("text") String text);
}
