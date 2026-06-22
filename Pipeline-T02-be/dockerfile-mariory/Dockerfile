# ETAPA 1: BUILD
FROM maven:3.9-amazoncorretto-25 AS build

WORKDIR /app

COPY . .

RUN mvn clean package -DskipTests

# ETAPA 2: RUN
FROM eclipse-temurin:25-jre

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8085

ENTRYPOINT ["java", "-jar", "app.jar"]