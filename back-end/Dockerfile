FROM maven:3.9-eclipse-temurin-25-alpine AS build
WORKDIR /weather_sport/backend

COPY pom.xml .
RUN mvn dependency:go-offline

COPY src /weather_sport/backend/src
RUN mvn clean package -DskipTests


FROM eclipse-temurin:25-jre-alpine
WORKDIR /weather_sport
COPY --from=build /weather_sport/backend/target/*.jar /weather_sport/backend/app.jar
ENTRYPOINT ["java", "-jar", "/weather_sport/backend/app.jar"]