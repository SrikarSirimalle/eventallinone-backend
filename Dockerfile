# ================================
# 1️⃣ Build Stage (Maven + JDK)
# ================================
FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app

# Copy pom and dependencies first
COPY pom.xml .
COPY src ./src

# Build jar (skip tests for faster deployment)
RUN mvn clean package -DskipTests


# ================================
# 2️⃣ Runtime Stage (Only JDK to run app)
# ================================
FROM eclipse-temurin:17-jdk
WORKDIR /app

# Copy the generated jar
COPY --from=builder /app/target/*.jar app.jar

# Expose the port (Render assigns PORT dynamically)
EXPOSE 8080

# Run the backend 🚀
ENTRYPOINT ["java", "-jar", "app.jar"]
