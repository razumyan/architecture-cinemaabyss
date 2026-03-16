FROM maven:3.9.14-sapmachine-17 AS build
COPY ./pom.xml /app/pom.xml
COPY ./src /app/src
WORKDIR /app
RUN mvn clean package

FROM bellsoft/liberica-openjre-alpine:17
COPY --from=build /app/target/*.jar /app.jar

ENV \
 PORT=8000\
 MONOLITH_URL=http://monolith:8080\
 MOVIES_SERVICE_URL=http://movies-service:8081\
 EVENTS_SERVICE_URL=http://events-service:8082\
 GRADUAL_MIGRATION=true\
 MOVIES_MIGRATION_PERCENT=50

EXPOSE 8000

CMD ["java", "-jar", "/app.jar"]
