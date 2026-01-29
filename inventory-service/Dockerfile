# --- Étape 1 : Build (Compilation) ---
FROM maven:3.9.6-eclipse-temurin-21-alpine AS build
WORKDIR /app

# Optimisation : Copier le pom.xml et télécharger les dépendances d'abord (cache Docker)
COPY pom.xml .
RUN mvn dependency:go-offline

# Copier le code source et compiler
COPY src ./src
RUN mvn clean package -DskipTests

# --- Étape 2 : Runtime (Exécution) ---
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Création d'un utilisateur non-root pour plus de sécurité
RUN addgroup -S spring && adduser -S spring -G spring
USER spring

# Récupérer uniquement le JAR compilé de l'étape précédente
COPY --from=build /app/target/*.jar app.jar

# Variables d'environnement par défaut
ENV APP_PROFILE=prod
ENV CONFIG_SERVER_URL=http://config-service:9999

# Exposition du port (Sera surchargé par la config du config-service)
EXPOSE 8080

ENTRYPOINT ["java", "-Dspring.profiles.active=${APP_PROFILE}", "-jar", "app.jar"]
