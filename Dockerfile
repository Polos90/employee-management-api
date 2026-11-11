# Build and test the application with Java 17 and Maven.
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B clean package

# Run the packaged application on a Java 17 runtime.
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/employee-management-api-2.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
