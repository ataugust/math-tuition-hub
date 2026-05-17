# Math Tuition Hub

A modern, role-based Spring Boot web application designed for a Math Tuition Center. This application allows Teachers to post announcements and assign homework, while Students can view updates, download assignments, and submit their work.

## Technology Stack

*   **Backend:** Java 17, Spring Boot 3.2.x (WebMVC, JDBC)
*   **Database:** H2 (In-memory, for development), MySQL (Production-ready)
*   **Frontend:** Thymeleaf, HTML5, Vanilla JavaScript, Bootstrap 5.3, Bootstrap Icons
*   **Security:** Raw BCrypt password hashing
*   **Containerization:** Docker

## Features

*   **Role-Based Access:** Distinct Dashboards for `STUDENT` and `TEACHER` roles.
*   **Announcements:** Teachers can post global announcements.
*   **Homework Management:** Teachers can upload homework assignments (with images). Students can mark them as "Done".
*   **Dynamic UI:** Responsive Bootstrap 5 layout with dynamic stats, loading spinners, and modern design.

## Prerequisites

*   Java 17
*   Maven 3.8+
*   Docker (Optional, for containerized deployment)

## Setup and Running Locally

1.  **Clone the repository:**
    ```bash
    git clone <repository-url>
    cd math-tution-hub
    ```

2.  **Build the project:**
    ```bash
    ./mvnw clean package -DskipTests
    ```

3.  **Run the application:**
    ```bash
    ./mvnw spring-boot:run
    ```

    The application will be accessible at `http://localhost:8080`.

    *Note: The application uses an in-memory H2 database by default. Data will be reset on every restart. The schema is automatically initialized via `schema.sql`.*

## Running Tests

To run the JUnit 5 tests covering the services:

```bash
./mvnw test
```

## Cloud Deployment (e.g., Render + Supabase PostgreSQL/MySQL)

1.  **Database Configuration:**
    Change the database connection string in `src/main/resources/application.properties` to point to your cloud database (e.g., Supabase PostgreSQL or a managed MySQL database).
    ```properties
    spring.datasource.url=jdbc:mysql://<your-db-host>:3306/mathhub
    spring.datasource.username=<your-db-username>
    spring.datasource.password=<your-db-password>
    spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
    ```

2.  **Docker Deployment (Render):**
    *   Push your code to GitHub.
    *   In Render, create a new "Web Service".
    *   Connect your GitHub repository.
    *   Choose "Docker" as the runtime.
    *   Render will automatically build the image using the provided `Dockerfile` and deploy the application. Ensure you configure your environment variables (Database URL, credentials) in the Render dashboard.

## Folder Structure

*   `src/main/java`: Backend controllers, models, repositories, and services.
*   `src/main/resources/templates`: Thymeleaf HTML views.
*   `src/main/resources/static`: Static assets (CSS, JS, images).
*   `src/main/resources/schema.sql`: Database schema initialization.
*   `uploads/`: Local directory where uploaded homework images are stored.
