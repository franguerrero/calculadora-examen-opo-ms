FROM openjdk:21-ea-34-jdk-slim
ARG JAR_FILE=target/calculadora-examen-opo-ms-1.0.0-SNAPSHOT.jar
COPY ${JAR_FILE} app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app.jar"]
