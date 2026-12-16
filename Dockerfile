FROM eclipse-temurin:21-jre
WORKDIR /app
ARG JAR_FILE=target/smartcampus-1.0.0.jar
COPY ${JAR_FILE} app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
