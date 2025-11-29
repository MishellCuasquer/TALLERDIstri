# ==========================================
# ETAPA 1: COMPILACION
# ==========================================
FROM maven:3.9.5-eclipse-temurin-17 AS builder

WORKDIR /app

# Copiar archivo de configuración de Maven
COPY ./pom.xml ./pom.xml

# Descargar dependencias (se cachea si pom.xml no cambia)
RUN mvn dependency:go-offline -B

# Copiar el código fuente
COPY ./src ./src

# Compilar la aplicación
RUN mvn clean package -DskipTests

# ==========================================
# ETAPA 2: IMAGEN DE PRODUCCION
# ==========================================
FROM eclipse-temurin:17-jre

# Información del proyecto
LABEL maintainer="Movie API Team"
LABEL description="Movie API - RESTful API for Movie Management"
LABEL version="1.0.0"

WORKDIR /app

# Copiar el JAR compilado desde la etapa anterior
COPY --from=builder /app/target/*.jar app.jar

# Exponer el puerto de la aplicación
EXPOSE 3001

# Variables de entorno opcionales
ENV SPRING_PROFILES_ACTIVE=default
ENV JAVA_OPTS="-Xms256m -Xmx512m"

# Comando de inicio de la aplicación
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]