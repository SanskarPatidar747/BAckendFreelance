# Use Eclipse Temurin Java 17
FROM eclipse-temurin:17-jdk-alpine

# Set working directory
WORKDIR /app

# Copy jar from target folder
COPY target/notes-app-backend-1.0.0.jar app.jar

# Expose port (Render will override)
EXPOSE 8080

# Run the app
CMD ["java", "-jar", "app.jar"]
