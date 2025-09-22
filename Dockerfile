# ---- Build stage ----
    FROM maven:3-eclipse-temurin-21 AS build
    WORKDIR /app
    
    # cache dependencies
    COPY pom.xml .
    RUN mvn -B -q -DskipTests dependency:go-offline
    
    # build app
    COPY src ./src
    RUN mvn -B -q package -DskipTests
    
    # ---- Runtime stage ----
    FROM eclipse-temurin:21-jre-alpine
    WORKDIR /app
    
    ENV JAVA_OPTS="" \
        SERVER_PORT=8080
    
    EXPOSE 8080
    
    # pak de gebouwde jar (bv. BSNValidator-1.0-SNAPSHOT.jar)
    COPY --from=build /app/target/*SNAPSHOT*.jar /app/app.jar
    
    ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar /app/app.jar --server.port=${SERVER_PORT}"]
    