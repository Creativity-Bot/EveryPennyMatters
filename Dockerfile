FROM maven:3.9.9-eclipse-temurin-17
WORKDIR /app

COPY pom.xml .
COPY mvnw ./
COPY .mvn ./.mvn
RUN chmod +x mvnw && ./mvnw -DskipTests dependency:go-offline

COPY src ./src

EXPOSE 8080
CMD ["./mvnw", "-DskipTests", "spring-boot:run"]
