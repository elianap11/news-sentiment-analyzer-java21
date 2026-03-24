# AI-Powered News Sentiment Analyzer - Java 21 & Gemini 3

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://jdk.java.net/21/) [![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4+-brightgreen.svg)](https://spring.io/projects/spring-boot) [![Gemini 3 Flash](https://img.shields.io/badge/AI-Gemini%203%20Flash-blue.svg)](https://deepmind.google/technologies/gemini/)

Un moderno analizador de sentimientos de noticias impulsado por Inteligencia Artificial, diseñado priorizando la altísima concurrencia, resiliencia estructural y experiencia del usuario sin fricción.

## 🚀 Tech Stack

- **Java 21**: Aprovechando el ecosistema nativo superligero de **Virtual Threads** (Project Loom) para una concurrencia masiva frente a operaciones bloqueantes de I/O.
- **Spring Boot 3.4+**: Framework principal orquestando módulos asíncronos y contenedores.
- **LangChain4j**: Abstracción poderosa para la integración agnóstica con Modelos de Lenguaje (LLM).
- **Google Gemini 3 Flash Preview**: Motor neural de redacción de última generación ejecutando inferencias ultra-rápidas.
- **Jsoup (Scraping)**: Librería robusta para extracción y parseo seguro de contenido (`body`) directamente desde el DOM web, resguardando desbordes de tokens.
- **H2 Database**: Persistencia en memoria ultraligera para almacenar fluidamente cada inferencia de red neutral.
- **Bootstrap 5 & Vanilla JS**: Frontend reactivo y SPA ligero; un Dashboard colorido con Polling de red en tiempo real.

## 🏗 Arquitectura (Hexagonal)

El sistema ha sido esculpido rigurosamente mediante el modelo de **Arquitectura Hexagonal (Ports and Adapters)**:
- **Flujo de Dominio Aislado**: La lógica intrínseca a través de interfaces dictámenes como `NewsRepositoryPort` y `SentimentAnalyzer` impone las reglas del negocio sin estar casadas a Bases de Datos ni bibliotecas de Google en particular.
- **Desacoplamiento Absoluto de IA**: Las implementaciones externas de LangChain4j actúan como adaptadores prescindibles conectándose a la lógica principal. Esto permite cambiar Gemini silenciosamente por cualquier otro servicio (Ollama, OpenAI, Anthropic) tocando únicamente los Beans pertinentes, mientras el core permanece blindado.

## ✨ Features

- **Procesamiento Asíncrono Masivo**: Las demoras impuestas naturalmente por las consultas LLM se delegan a hilos virtuales, evitando el colapso del Threadpool de Tomcat ante miles de reportes simultáneos.
- **Scraping automático de contenido desde URLs**: Si el operador omite cargar manualmente el texto periodístico, el ecosistema usará la URL para adentrarse sigilosamente `Jsoup` mediante, proveyendo al motor AI el texto limpio.
- **Dashboard en tiempo real con actualización automática**: UI Dashboard con componentes visuales adaptables, un *Auto-refresh* programático y botones nativos para vaciado de registros (Delete All Endpoints).

## ⚙ Instrucciones de Ejecución

1. **Configurar Variable de Entorno**: 
El servicio interrogará la clave confidencial de Gemini desde tu registro de variables ocultas del Sistema Operativo para mayor seguridad.
Inicialízala desde la misma terminal donde vas a arrancar el sistema:

   **Windows (PowerShell):**
   ```powershell
   $env:GOOGLE_AI_GEMINI_KEY="tu-clave-aqui"
   ```
   **Linux / macOS (Bash):**
   ```bash
   export GOOGLE_AI_GEMINI_KEY="tu-clave-aqui"
   ```

2. **Levantar la Aplicación**:
   Compila y despacha la directiva de encendido mediante el wrapper de Maven con:
   ```bash
   mvn spring-boot:run
   ```

3. **Arrancar Visualmente**:
   Navegá desde tu browser hacia la pantalla inicial del dashboard:  
   👉 `http://localhost:8080/index.html`

## 📸 Screenshots

*(Placeholder: Pega aquí la imagen de tu pantalla del UI Dashboard en funcionamiento)*

<!-- 
Ejemplo de inyección de screenshot genérico: 
![Alt text](url-o-ruta-/-a-/-imagen.png) 
-->
