# Math Tuition Hub 🧮 

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-%23005C0F.svg?style=for-the-badge&logo=Thymeleaf&logoColor=white)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3-7952B3?style=for-the-badge&logo=bootstrap&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)

A production-ready, highly cohesive **Role-Based Educational Management System** built with Spring Boot. Designed specifically for tuition centers, this platform bridges the gap between educators and students through dynamic class management, targeted announcements, and streamlined homework tracking.

---

## 🏗️ Architecture & System Design

The application is engineered as a **Modular Monolith**, utilizing a strict **Model-View-Controller (MVC)** design pattern. It is structured to be easily decoupled into distinct microservices (e.g., User Service, Homework Service, Announcement Service) as the application scales.

### Core Architectural Principles:
- **Layered Architecture:** Clear separation of concerns among Controllers (Routing), Services (Business Logic), and Repositories (Data Access).
- **Service-Oriented Design:** Business logic is encapsulated in `@Service` beans, promoting reusability and keeping controllers lightweight.
- **Stateless-Ready:** Currently utilizes secure `HttpSession` for authentication, but structurally prepared for JWT-based stateless authentication.
- **Inversion of Control (IoC):** Heavy reliance on Spring's Dependency Injection (`@Autowired`) for loosely coupled components and high testability.

---

## ✨ Key Features (Recruiter Highlights)

### 🔐 Secure Role-Based Access Control (RBAC)
- **Multi-tenant Design:** Distinct functional flows for `STUDENT` and `TEACHER` roles.
- **Authentication & Security:** Passwords are cryptographically hashed using **BCrypt** (`jbcrypt`) before persistence, ensuring protection against rainbow-table attacks. 
- **Route Protection:** Interceptors and controller-level logic strictly enforce authorization rules, preventing unauthorized access to sensitive endpoints.

### 👥 Advanced Class & Group Management
- **Targeted Communication:** Teachers can dynamically generate "Classes" and enroll specific students.
- **Data Isolation:** Students securely retrieve only the announcements and assignments mapped directly to their enrolled groups using complex SQL `JOIN` queries.

### 📝 Comprehensive Assignment Tracking
- **Multipart File Handling:** Robust handling of image/file uploads for homework assignments using Spring's `MultipartFile`.
- **Asynchronous Interactions:** Vanilla JavaScript Fetch APIs provide seamless "Mark as Done" functionality without requiring full page reloads.
- **Algorithmic UI:** Due dates dynamically calculate time-deltas on the server (Thymeleaf `#temporals`) to render warning badges (e.g., "Overdue", "Due Today").

### 🚀 Modern, Responsive UI/UX
- **Component-Driven UI:** Frontend utilizes Thymeleaf Fragments for DRY (Don't Repeat Yourself) templating (reusable navbars, footers, meta tags).
- **Aesthetics:** Built with Bootstrap 5.3 and custom CSS properties to deliver a sleek, mobile-first, and highly professional layout.

---

## 🛠️ Technology Stack

### Backend
*   **Java 17:** Utilizing modern Java records, switch expressions, and text blocks.
*   **Spring Boot 3.2.x:** Core framework for MVC, embedded Tomcat server, and auto-configuration.
*   **Spring JDBC / JdbcTemplate:** For high-performance, raw SQL query execution mapping directly to POJOs via `BeanPropertyRowMapper`.
*   **JUnit 5 & Mockito:** Comprehensive unit testing suite validating business logic and edge cases.

### Frontend
*   **Thymeleaf:** Server-side Java template engine processing HTML5.
*   **Bootstrap 5.3 & Bootstrap Icons:** For responsive, flexbox-based layouts.
*   **Vanilla JavaScript (ES6+):** Handling dynamic client-side rendering (e.g., relative timestamps, URL parsing, asynchronous Fetch API requests).

### Database & DevOps
*   **H2 Database:** In-memory relational database for rapid development. Configured via `schema.sql` for automated schema initialization.
*   **Docker:** Containerized using a multi-stage `openjdk:17-slim` build, optimizing the image footprint for cloud deployments.

---

## 🚀 Getting Started

### Prerequisites
*   Java Development Kit (JDK) 17
*   Maven 3.8+ (or simply use the provided `./mvnw` wrapper)
*   Docker (Optional, for containerization)

### Local Development Setup

1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd math-tution-hub
   ```

2. **Run Unit Tests:**
   Validate the integrity of the business logic.
   ```bash
   ./mvnw test
   ```

3. **Build the Application:**
   ```bash
   ./mvnw clean package -DskipTests
   ```

4. **Run the Application:**
   ```bash
   ./mvnw spring-boot:run
   ```
   The application will be successfully deployed at `http://localhost:8080`.

*(Note: The embedded H2 database resets upon server termination. All initial DDL commands are executed automatically via `src/main/resources/schema.sql`.)*

---

## ☁️ Production Deployment Strategy

The application is container-ready. To transition from development (H2) to a production environment (e.g., AWS RDS, Supabase PostgreSQL, or Render PostgreSQL):

1. **Update `application.properties`:**
   ```properties
   spring.datasource.url=jdbc:postgresql://<your-db-host>:5432/mathhub
   spring.datasource.username=${DB_USER}
   spring.datasource.password=${DB_PASS}
   spring.datasource.driver-class-name=org.postgresql.Driver
   ```
2. **Build and Push the Docker Image:**
   ```bash
   docker build -t math-tuition-hub:latest .
   docker run -p 8080:8080 -e DB_USER=admin -e DB_PASS=secret math-tuition-hub:latest
   ```

---
*Built to demonstrate scalable Java architecture, secure coding practices, and full-stack proficiency.*
