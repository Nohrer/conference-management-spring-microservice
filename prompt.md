
# Prompt for Building a Conference Management Microservices Application

## 1. Project Overview

You are tasked with creating a comprehensive, microservices-based application for managing conferences. The architecture will be built using Java, Spring Boot, and Spring Cloud, with a React/Tailwind CSS frontend for the user interface.

The system will consist of the following core components:
- **Discovery Service (Eureka):** For service registration and discovery.
- **Configuration Service (Spring Cloud Config):** To centralize and manage configuration for all microservices.
- **API Gateway (Spring Cloud Gateway):** A single entry point for all client requests, routing them to the appropriate microservices.
- **Business Microservices:** Two initial services to manage the core business logic. You will be prompted to define these.
- **React Frontend:** A modern, responsive user interface for interacting with the application.

All backend services will use an **H2 in-memory database** for simplicity and will be pre-populated with sample data.

## 2. Backend Development: Spring Boot Microservices

### 2.1. Parent POM (`pom.xml`)

Create a multi-module Maven project. The root `pom.xml` should be of type `pom` and manage the dependencies and modules for the entire project. It should define the Spring Boot and Spring Cloud versions and include modules for each service.

### 2.2. Core Services

**a) Discovery Service (`discovery-service`)**
- **Dependencies:** `spring-cloud-starter-netflix-eureka-server`.
- **Main Class:** Annotate with `@EnableEurekaServer`.
- **Configuration (`application.yml`):**
  - Set a unique port (e.g., `8761`).
  - Disable registration with itself: `eureka.client.register-with-eureka: false` and `eureka.client.fetch-registry: false`.

**b) Configuration Service (`config-service`)**
- **Dependencies:** `spring-cloud-config-server`, `spring-cloud-starter-netflix-eureka-client`.
- **Main Class:** Annotate with `@EnableConfigServer` and `@EnableDiscoveryClient`.
- **Configuration (`application.yml`):**
  - Set a unique port (e.g., `8888`).
  - Point to a Git repository for configuration files (can be a local directory for now).
  - Register with the Eureka server.

**c) API Gateway (`gateway-service`)**
- **Dependencies:** `spring-cloud-starter-gateway`, `spring-cloud-starter-netflix-eureka-client`, `spring-cloud-starter-config`.
- **Main Class:** Annotate with `@EnableDiscoveryClient`.
- **Configuration (`bootstrap.yml` and `application.yml`):**
  - Set a unique port (e.g., `8080`).
  - Configure routes to the business microservices using their service IDs (e.g., `lb://CONFERENCE-SERVICE`). Use predicate-based routing for path matching (e.g., `/api/conferences/**`).
  - Register with the Eureka server and fetch configuration from the config service.

### 2.3. Business Microservices

You will create two business microservices. Please provide the names for `[SERVICE_1_NAME]` and `[SERVICE_2_NAME]` and their corresponding primary entities, `[ENTITY_1_NAME]` and `[ENTITY_2_NAME]`.

**For each microservice (`[SERVICE_NAME]-service`):**

- **Dependencies:** `spring-boot-starter-web`, `spring-boot-starter-data-jpa`, `spring-cloud-starter-netflix-eureka-client`, `spring-cloud-starter-openfeign`, `spring-cloud-starter-config`, `com.h2database`, `lombok`.
- **Main Class:** Annotate with `@EnableDiscoveryClient` and `@EnableFeignClients`.
- **Configuration (`bootstrap.yml` and `application.yml`):**
  - Set a unique application name (e.g., `[SERVICE_NAME]-SERVICE`).
  - Register with Eureka and fetch configuration from the config service.
  - Configure the H2 database (e.g., `spring.h2.console.enabled=true`).

**a) Service 1: `[SERVICE_1_NAME]` (e.g., `conference`)**
- **Entity (`[ENTITY_1_NAME].java`, e.g., `Conference.java`):**
  - Define fields relevant to the entity (e.g., `id`, `title`, `date`, `keynoteId`).
  - Use JPA annotations (`@Entity`, `@Id`, `@GeneratedValue`).
- **Repository (`[ENTITY_1_NAME]Repository.java`):**
  - Extend `JpaRepository<[ENTITY_1_NAME], Long>`.
- **DTOs (`[ENTITY_1_NAME]RequestDTO.java`, `[ENTITY_1_NAME]ResponseDTO.java`):**
  - Use DTOs to separate internal and external representations.
- **Mapper (`[ENTITY_1_NAME]Mapper.java`):**
  - Create a component to map between entities and DTOs.
- **Service (`[ENTITY_1_NAME]Service.java`):**
  - Implement the core business logic for CRUD operations.
  - Use a Feign client to communicate with `[SERVICE_2_NAME]`.
- **Controller (`[ENTITY_1_NAME]Controller.java`):**
  - Create a `@RestController` with endpoints for CRUD operations (e.g., `GET /api/[service_1_plural]`, `POST /api/[service_1_plural]`).
- **Feign Client (`[SERVICE_2_NAME]ServiceClient.java`):**
  - An interface annotated with `@FeignClient(name = "[SERVICE_2_NAME]-SERVICE")` to call endpoints from the other service.

**b) Service 2: `[SERVICE_2_NAME]` (e.g., `keynote`)**
- **Entity (`[ENTITY_2_NAME].java`, e.g., `Keynote.java`):**
  - Define fields (e.g., `id`, `firstName`, `lastName`, `email`).
- **Repository, DTO, Mapper, Service, Controller:**
  - Implement these components similarly to `[SERVICE_1_NAME]`. The controller should expose endpoints that `[SERVICE_1_NAME]` can consume.

### 2.4. Data Seeding

In each business microservice, create a `CommandLineRunner` bean to insert sample data into the H2 database on application startup. This ensures the application is immediately usable for demonstration.

**Example (`DataInitializer.java`):**
```java
@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private [ENTITY_NAME]Repository repository;

    @Override
    public void run(String... args) throws Exception {
        // Create and save sample entities
    }
}
```

## 3. Frontend Development: React + Tailwind CSS

Create a new directory `frontend` at the root of the project.

### 3.1. Setup

- Use `create-react-app` or Vite to bootstrap a new React application.
- Install and configure Tailwind CSS for styling.
- Install `axios` for making API requests to the backend gateway.

### 3.2. Components and Features

- **Layout:** Create a main layout component with a navigation bar.
- **CRUD for `[SERVICE_1_NAME]`:**
  - **List View:** A page that fetches and displays all `[service_1_plural]` in a table.
  - **Create View:** A form to create a new `[entity_1_name]`.
  - **Details View:** A page to show the details of a single `[entity_1_name]`, including related data fetched from `[SERVICE_2_NAME]`.
  - **Edit/Delete:** Buttons on the list or details view to update or delete an `[entity_1_name]`.
- **CRUD for `[SERVICE_2_NAME]`:**
  - Implement similar CRUD pages for `[entity_2_name]`.

### 3.3. API Interaction

- All API calls from the React application should go to the API Gateway's address (e.g., `http://localhost:8080`).
- Use `axios` to perform `GET`, `POST`, `PUT`, and `DELETE` requests corresponding to the backend endpoints.

## 4. Running the Application

Provide instructions on how to run the entire system:
1.  Start the **Discovery Service**.
2.  Start the **Configuration Service**.
3.  Start the **API Gateway**.
4.  Start the **Business Microservices** (`[SERVICE_1_NAME]-service` and `[SERVICE_2_NAME]-service`).
5.  Navigate to the `frontend` directory and run the React development server.

The final application should allow a user to perform full CRUD operations on both `[entity_1_name]` and `[entity_2_name]` through a clean, modern web interface.
