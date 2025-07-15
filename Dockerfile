# ---- Build Stage ----
FROM gradle:8.4-jdk21 AS builder
WORKDIR /app

# Copy source code and build files
COPY --chown=gradle:gradle . .

# Build the application (skip tests for faster build)
RUN gradle clean build -x test --no-daemon

# ---- Runtime Stage ----
FROM eclipse-temurin:21-jre AS runtime
WORKDIR /app

COPY --from=builder /app/build/libs/*.jar ./app.jar

EXPOSE 8092

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
