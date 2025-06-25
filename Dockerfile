# Use Eclipse Temurin as base image (JDK 17)
FROM eclipse-temurin:17

# Set working directory
WORKDIR /app

# Copy the built jar into the image
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

# Run the jar file
ENTRYPOINT ["java", "-jar", "app.jar"]