FROM maven:3.9-eclipse-temurin-25-alpine AS build
WORKDIR /weather_sport
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src /weather_sport/src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:25-jre-alpine
WORKDIR /weather_sport
COPY --from=build /weather_sport/target/*.jar /weather_sport/app.jar
ENTRYPOINT ["java", "-jar", "/weather_sport/app.jar"]