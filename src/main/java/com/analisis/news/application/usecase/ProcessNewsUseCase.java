package com.analisis.news.application.usecase;

import com.analisis.news.application.port.SentimentAnalyzer;
import com.analisis.news.domain.model.News;
import com.analisis.news.domain.model.Sentiment;
import com.analisis.news.domain.port.out.NewsExternalClientPort;
import com.analisis.news.domain.port.out.NewsRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProcessNewsUseCase {

    private final NewsRepositoryPort newsRepositoryPort;
    private final NewsExternalClientPort newsExternalClientPort;
    private final SentimentAnalyzer sentimentAnalyzer;

    public void processAsync(News requestNews) {
        Thread.startVirtualThread(() -> {
            System.out.println("Procesando noticia en virtual thread: " + Thread.currentThread());

            // 1. Scraping Dinámico con Jsoup si no hay body explícito
            if (requestNews.getContent() == null || requestNews.getContent().trim().isEmpty()) {
                System.out.println("Escaneando contenido dinámicamente con Jsoup desde: " + requestNews.getUrl());
                try {
                    Document doc = Jsoup.connect(requestNews.getUrl())
                                        .userAgent("Mozilla/5.0")
                                        .timeout(10000)
                                        .get();
                    
                    // Extraer texto plano purgando los tags HTML
                    String extractedText = doc.body().text();
                    
                    // Truncamiento preventivo para respetar los límites de contexto (Tokens)
                    if (extractedText.length() > 6000) {
                        extractedText = extractedText.substring(0, 6000);
                    }
                    requestNews.setContent(extractedText);
                } catch (Exception e) {
                    System.err.println("Error al scrapear la URL, usando texto por defecto");
                    requestNews.setContent("Contenido del artículo inalcanzable. El titular reportado es: " + requestNews.getTitle());
                }
            } else {
                System.out.println("Omitiendo scraping Jsoup: Conservando el contenido real ingresado en el POST.");
            }

            // 2. Invocación Asincrónica de Análisis de Sentimiento con Gemini 3 Flash
            try {
                String textToAnalyze = requestNews.getContent();
                // Acortar el log de consola por legibilidad usando substr lógico
                System.out.println("Enviando a Gemini: " + (textToAnalyze.length() > 100 ? textToAnalyze.substring(0, 100) + "..." : textToAnalyze));
                
                Sentiment detectedSentiment = sentimentAnalyzer.analyze(textToAnalyze);
                requestNews.setSentiment(detectedSentiment);
                System.out.println("LLM devolvió sentimiento: " + detectedSentiment.name());
            } catch (Exception ex) {
                System.err.println("Error en llamada a Gemini. Verificá tu API KEY de Google y las conectividades locales de red. Excepción del proveedor: " + ex.getMessage());
                requestNews.setSentiment(Sentiment.NEUTRAL);
            }

            // 3. Persistencia Unificada (H2 DB)
            newsRepositoryPort.save(requestNews);
            System.out.println("Flujo completado asincrónicamente y persistido con éxito.");
        });
    }
}
