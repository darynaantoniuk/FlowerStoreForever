# ---------- Build stage ----------
FROM eclipse-temurin:21-jdk-jammy AS build

# Set working directory
WORKDIR /app

# Copy Maven wrapper & project files first (for dependency caching)
COPY mvnw ./
COPY .mvn .mvn
COPY pom.xml ./

# Download dependencies (so they get cached)
RUN ./mvnw dependency:go-offline -B

# Copy the source code
COPY src ./src

# Build the application (skip tests for faster builds)
RUN ./mvnw clean package -DskipTests

# ---------- Runtime stage ----------
FROM eclipse-temurin:21-jre-jammy

# Working directory inside container
WORKDIR /app

# Copy only the built JAR from the previous stage
COPY --from=build /app/target/FlowerStoreContinue-0.0.1-SNAPSHOT.jar app.jar

# Expose default Spring Boot port
EXPOSE 8080

# Run the app
ENTRYPOINT ["java", "-jar", "app.jar"]
