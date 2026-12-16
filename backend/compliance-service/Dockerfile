FROM maven:3-eclipse-temurin-27 AS build
WORKDIR /control-presencia
COPY . .
RUN mvn -q -pl backend/compliance-service -am package -DskipTests

FROM eclipse-temurin:27-jre
COPY --from=build /control-presencia/backend/compliance-service/target/app.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
