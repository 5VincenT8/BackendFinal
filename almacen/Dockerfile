FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app

COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .
RUN chmod +x mvnw
RUN ./mvnw -q -DskipTests dependency:go-offline

COPY src src
RUN ./mvnw -q -DskipTests package

FROM eclipse-temurin:17-jre
WORKDIR /app

RUN apt-get update && apt-get install -y tzdata
ENV TZ=America/Lima
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

RUN addgroup --system spring && adduser --system --group spring

#COPY --from=build /app/target/*.jar app.jar


COPY --from=build /app/target/almacen-0.0.1-SNAPSHOT.jar app.jar
RUN chown spring:spring app.jar
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
