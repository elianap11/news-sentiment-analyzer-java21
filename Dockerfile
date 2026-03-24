# Stage 1: Build the application dependencies and binary
FROM maven:3.9.6-eclipse-temurin-21-alpine AS builder
WORKDIR /app
# Descargar dependencias para ayudar al cache de layers
COPY pom.xml .
RUN mvn dependency:go-offline

# Copiar el código y compilar la aplicación, saltando tests para acelerar la build
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Create the runtime image with minimal JRE
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Agregamos timezone y utilidades comunes en entornos alpine
RUN apk add --no-cache tzdata

# Copiar el empaquetado del Stage 1 (Builder)
COPY --from=builder /app/target/news-sentiment-analysis-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
