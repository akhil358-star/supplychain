FROM maven:3.9.2-eclipse-temurin-17 as builder
WORKDIR /workspace
COPY . /workspace
RUN mvn -DskipTests package -f pom.xml
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /workspace/target/api-gateway-0.0.1-SNAPSHOT.jar /app/app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
