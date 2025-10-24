# Development Dockerfile for Spring Boot Backend
# Hot reload enabled via Spring DevTools

FROM eclipse-temurin:21-jdk

# Set working directory
WORKDIR /app

# Install Maven (using the same version as in pom.xml parent)
RUN apt-get update && \
    apt-get install -y maven && \
    rm -rf /var/lib/apt/lists/*

# Copy Maven wrapper and pom.xml for dependency caching
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# Download dependencies (this layer will be cached)
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src

# Expose Spring Boot port
EXPOSE 8080

# Spring DevTools will automatically restart the application when files change
# Run in debug mode with remote debug port for IDE attachment
CMD ["mvn", "spring-boot:run", "-Dspring-boot.run.jvmArguments='-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005'"]
