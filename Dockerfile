FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package

FROM payara/micro:6.2025.10-jdk21
COPY --from=build /app/target/*.war /opt/payara/deployments/ROOT.war
EXPOSE 8080