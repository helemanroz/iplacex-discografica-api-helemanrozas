# ---------- Stage 1: Build ----------
FROM gradle:9-jdk25 AS build
WORKDIR /app
COPY . .
RUN gradle bootJar --no-daemon -x test

# ---------- Stage 2: Run ----------
FROM eclipse-temurin:25-jdk
WORKDIR /app
COPY --from=build /app/build/libs/discografia-1.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
