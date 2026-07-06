FROM openjdk:22-jdk

# Set the working directory
WORKDIR /app


# Copy the built jar file (update the jar name if needed)
COPY target/todolist-0.0.1-SNAPSHOT.jar app.jar

# Copy .env file if present
COPY .env .env

# Expose the port your app runs on (default Spring Boot is 8080)
EXPOSE 8080

# Run the jar file
ENTRYPOINT ["java", "-jar", "app.jar"]