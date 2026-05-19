FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app
ARG JAR_FILE=target/transfer-0.0.1-SNAPSHOT.jar
COPY ${JAR_FILE} app.jar

EXPOSE 8092

ENV SPRING_PROFILES_ACTIVE=docker

ENTRYPOINT ["java", "-jar", "app.jar"]
