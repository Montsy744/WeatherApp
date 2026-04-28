FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /weather_sport
ADD . .
RUN mvn compile package

FROM eclipse-temurin:25-jre
WORKDIR /weather_sport
COPY --from=build /weather_sport/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "/weather_sport/app.jar"]