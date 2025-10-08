FROM eclipse-temurin:21-jre
WORKDIR /app
ARG JAR_FILE=target/car-rent-service-0.0.1-SNAPSHOT.jar
COPY ${JAR_FILE} app.jar
ENV DB_URL=jdbc:postgresql://db:5432/car_rent
ENV DB_USERNAME=car
ENV DB_PASSWORD=car
ENV DB_DRIVER=org.postgresql.Driver
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]


