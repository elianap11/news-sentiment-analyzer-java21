#!/bin/bash
echo "==> Empaquetando la aplicacion (mvn package)..."
mvn clean package -DskipTests

echo "==> Levantando infraestructura con Docker Compose (PostgreSQL, pgAdmin, App)..."
docker-compose up --build
