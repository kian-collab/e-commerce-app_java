# ============================================================
#   Dockerfile — Java E-Commerce App
#   Multi-stage build: build JAR, then run in slim image
# ============================================================

# ---- Stage 1: BUILD ----
FROM maven:3.9-eclipse-temurin-17-alpine AS builder

WORKDIR /app

# Copy pom.xml first (caches dependencies if source unchanged)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source and build
COPY src ./src
RUN mvn clean package -DskipTests -B

# ---- Stage 2: RUN ----
FROM eclipse-temurin:17-jre-alpine

# Create non-root user (security best practice)
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

WORKDIR /app

# Copy only the built jar from Stage 1
COPY --from=builder /app/target/ecommerce-app-1.0.0.jar app.jar

# Health check — ECS uses this to know if app is healthy
HEALTHCHECK --interval=30s --timeout=5s --retries=3 \
  CMD wget -qO- http://localhost:8080/health || exit 1

EXPOSE 8080

ENTRYPOINT ["java", \
  "-Djava.security.egd=file:/dev/./urandom", \
  "-Dspring.profiles.active=prod", \
  "-jar", "app.jar"]

