package com.analisis.news.domain.port.out;

import com.analisis.news.domain.model.News;
import java.util.Optional;

public interface NewsExternalClientPort {
    /**
     * Obtiene los detalles de la noticia (como el contenido textual completo) 
     * a partir de la URL suministrada.
     */
    Optional<News> fetchNewsDetails(String url);
}
