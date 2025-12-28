# Required Dependencies by Service

This document lists the dependencies for each microservice using their common names.

## conference-service
- Data JPA
- Spring Security
- Spring Web
- Spring Cloud Config Client
- Spring Cloud Gateway (WebMVC)
- Eureka Discovery Client
- Spring Cloud OpenFeign
- H2 Database
- Lombok

## keynote-service
- Data JPA
- Spring Data REST
- Spring HATEOAS
- Spring Web
- Spring Cloud Config Client
- Eureka Discovery Client
- Spring Cloud OpenFeign
- H2 Database
- Lombok

## gateway-service
- Spring Boot Actuator
- Spring Cloud Config Client
- Spring Cloud Gateway
- Eureka Discovery Client

## discovery-service
- Eureka Discovery Server
- Lombok

## config-service
- Spring Boot Actuator
- Spring Cloud Config Server
- Eureka Discovery Client
- Lombok
