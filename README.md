# Car Rent Service (Java 21, Spring Boot)

## We have to add an istruction how to run the application, even if it is standard and simple

Endpoints to trigger:

curl --location 'http://localhost:8080/api/v1/reservations' \
--header 'Content-Type: application/json' \
--data '{"carType":"SEDAN","startDateTime":"2030-01-01T10:00:00","days":3}'

curl --location 'http://localhost:8080/api/v1/availability?carType=VAN&date=2030-01-01'