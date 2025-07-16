# Base image for the build stage
FROM eclipse-temurin:21-jdk-jammy AS builder

# Set the working directory
WORKDIR /build

# Copy only necessary files for the build process
COPY gradlew build.gradle settings.gradle ./
COPY gradle/ gradle/


# Pre-download dependencies to improve build performance
RUN ./gradlew dependencies --no-daemon

# Copy the source code into the build container
COPY src ./src

# Build the Spring Boot application JAR
RUN ./gradlew clean build -x test --no-daemon

# Base image for the runtime stage (JRE with Alpine)
FROM eclipse-temurin:21-jre-alpine

# Create a non-root user for better security
RUN addgroup dravoogroup && adduser --ingroup dravoogroup --disabled-password dravooapp
USER dravooapp

# Set the working directory for the runtime container
WORKDIR /app

# Copy the built JAR from the builder stage
COPY --from=builder /build/build/libs/*.jar app.jar

# Expose the application port
EXPOSE 8092

# Set the entrypoint to run the Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]
