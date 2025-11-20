# Étape 1 : build Maven
FROM maven:3.9.9-eclipse-temurin-21 AS builder
WORKDIR /app

# Copie du pom et des sources
COPY pom.xml .
COPY src ./src

# Build de l'application (JAR)
RUN mvn -B clean package -DskipTests

# Étape 2 : image de runtime plus légère
FROM eclipse-temurin:17-jre

WORKDIR /app

# Copie du jar généré
COPY --from=builder /app/target/*.jar app.jar

# Render met PORT dans l'env, on l'utilise pour server.port via -D
# (On n'est même pas obligé d'EXPOSE, Render fait de la détection de port.)
CMD ["sh", "-c", "java -Dserver.port=${PORT:-10000} -jar app.jar"]
