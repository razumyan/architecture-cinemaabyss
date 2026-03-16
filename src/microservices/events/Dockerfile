FROM maven:3.9.14-sapmachine-17 AS build
COPY ./pom.xml /app/pom.xml
COPY ./src /app/src
WORKDIR /app
RUN mvn clean package

FROM bellsoft/liberica-openjre-alpine:17
COPY --from=build /app/target/*.jar /app.jar

ENV \
 PORT=8002\
 KAFKA_BROKERS=kafka:9092

EXPOSE 8002

CMD ["java", "-jar", "/app.jar"]
