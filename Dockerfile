FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /weather_sport
COPY . .
RUN mvn compile package

FROM eclipse-temurin:25-jre
WORKDIR /weather_sport
EXPOSE 8080
COPY --from=build /weather_sport/target/*.jar app.jar
ENTRYPOINT ["mvn", "spring-boot:run"]