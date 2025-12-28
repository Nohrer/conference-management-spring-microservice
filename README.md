# Conference Management System

A microservices-based conference management application built with Spring Boot, Spring Cloud, and Java. This system provides a scalable architecture for managing conferences and keynote speakers through a distributed set of services.

## Architecture Overview

The application follows a microservices architecture pattern with the following components:

- **Discovery Service**: Service registry using Netflix Eureka for service discovery and registration
- **Configuration Service**: Centralized configuration management using Spring Cloud Config
- **API Gateway**: Single entry point for all client requests with routing and load balancing
- **Conference Service**: Manages conference-related operations and data
- **Keynote Service**: Handles keynote speaker information and management

## Technology Stack

### Backend
- Java 25
- Spring Boot 3.x
- Spring Cloud (Eureka, Config Server, Gateway)
- Spring Data JPA
- Spring Security
- OpenFeign for inter-service communication
- H2 Database (in-memory)
- Maven

### Key Dependencies
- Spring Cloud Netflix Eureka
- Spring Cloud Config
- Spring Cloud Gateway
- Spring Data REST
- Spring HATEOAS
- Lombok

## Project Structure

```
conference-management/
├── config-service/           # Centralized configuration server
├── discovery-service/        # Eureka service registry
├── gateway-service/          # API Gateway
├── conference-service/       # Conference management service
├── keynote-service/         # Keynote speaker management service
├── conference-management-config/  # Configuration files
└── pom.xml                  # Parent POM
```

## Prerequisites

- JDK 25 or higher
- Maven 3.6+
- Git

## Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd conference-management
```

### 2. Build the Project

Build all microservices using Maven:

```bash
mvn clean install
```

### 3. Start the Services

Services must be started in the following order:

#### Step 1: Start Discovery Service (Eureka)

```bash
cd discovery-service
mvn spring-boot:run
```

The Eureka dashboard will be available at: `http://localhost:8761`

#### Step 2: Start Configuration Service

```bash
cd config-service
mvn spring-boot:run
```

Configuration service runs on: `http://localhost:8888`

#### Step 3: Start API Gateway

```bash
cd gateway-service
mvn spring-boot:run
```

Gateway runs on: `http://localhost:8080`

#### Step 4: Start Business Services

Start Conference Service:

```bash
cd conference-service
mvn spring-boot:run
```

Start Keynote Service:

```bash
cd keynote-service
mvn spring-boot:run
```

## Service Ports

| Service | Port | Description |
|---------|------|-------------|
| Discovery Service | 8761 | Eureka server dashboard and API |
| Configuration Service | 8888 | Centralized configuration management |
| API Gateway | 8080 | Main entry point for all requests |
| Conference Service | Dynamic | Registered with Eureka |
| Keynote Service | Dynamic | Registered with Eureka |

## API Endpoints

All requests should go through the API Gateway at `http://localhost:8080`.

### Conference Service

```
GET    /api/conferences/**    - Conference-related endpoints
POST   /api/conferences/**    - Create conference resources
PUT    /api/conferences/**    - Update conference resources
DELETE /api/conferences/**    - Delete conference resources
```

### Keynote Service

```
GET    /api/keynotes/**       - Keynote-related endpoints
POST   /api/keynotes/**       - Create keynote resources
PUT    /api/keynotes/**       - Update keynote resources
DELETE /api/keynotes/**       - Delete keynote resources
```

## Configuration

### Centralized Configuration

Configuration files are stored in the `conference-management-config/` directory and managed by the Config Service. Each microservice has its own configuration file:

- `conference-service.yml`
- `keynote-service.yml`

### Service Discovery

All services register themselves with the Eureka Discovery Service. The Gateway uses Eureka for service discovery and load balancing.

### Database

Services use H2 in-memory databases for data persistence. Database consoles can be accessed through individual service endpoints when H2 console is enabled.

## Development

### Building Individual Services

To build a specific service:

```bash
cd <service-name>
mvn clean package
```

### Running Tests

Execute tests for all services:

```bash
mvn test
```

Or for a specific service:

```bash
cd <service-name>
mvn test
```

## Monitoring

### Eureka Dashboard

Access the Eureka dashboard to view all registered services:

```
http://localhost:8761
```

### Health Checks

Health endpoints are available through Spring Boot Actuator (if enabled):

```
http://localhost:8080/actuator/health
```

## Inter-Service Communication

Services communicate with each other using:
- **OpenFeign**: Declarative REST client for synchronous communication
- **Eureka**: Service discovery for dynamic endpoint resolution
- **Load Balancing**: Client-side load balancing through Spring Cloud LoadBalancer

## Resilience

The Gateway includes Circuit Breaker patterns using Spring Cloud Circuit Breaker for fault tolerance and graceful degradation of services.

## Security

- Spring Security is integrated into the Conference Service
- Additional security configurations can be added as per requirements

## Troubleshooting

### Services Not Registering with Eureka

1. Ensure Discovery Service is running first
2. Check network connectivity to `http://localhost:8761`
3. Verify `eureka.client.service-url.defaultZone` configuration

### Configuration Not Loading

1. Verify Config Service is running
2. Check the Git repository path in Config Service configuration
3. Ensure configuration files exist in the `conference-management-config/` directory

### Gateway Routing Issues

1. Verify target services are registered with Eureka
2. Check Gateway route configurations
3. Ensure service names match Eureka registration names



