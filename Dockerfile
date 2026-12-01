# ============ ETAPA 1: construcción ============
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copiar primero el pom para aprovechar la caché de dependencias de Docker
COPY pom.xml .
RUN mvn -B -q dependency:go-offline

# Copiar el código fuente y empaquetar (sin ejecutar tests para build más rápido)
COPY src ./src
RUN mvn -B -q clean package -DskipTests

# ============ ETAPA 2: ejecución ============
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app

# Render inyecta la variable PORT (normalmente 10000); el app la lee en application.properties
ENV PORT=8080
ENV JAVA_OPTS=""

# Crear directorio persistente para H2 (Render puede montar un disk aquí)
RUN mkdir -p /app/data

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar --server.port=${PORT}"]
