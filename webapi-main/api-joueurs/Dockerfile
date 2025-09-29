FROM maven:3.9.6-amazoncorretto-21 as build
RUN mkdir -p /joueur
WORKDIR /joueur
COPY pom.xml /joueur
COPY src /joueur/src
RUN mvn -f pom.xml clean package

FROM amazoncorretto:21.0.2-alpine3.19
COPY --from=build /joueur/target/*.jar app.jar
EXPOSE 8080/tcp
ENTRYPOINT ["java", "-Dspring.profiles.active=docker", "-jar","/app.jar"]