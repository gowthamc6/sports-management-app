# Sports Management App

A Spring Boot web application for managing athletes, structured with a layered architecture (`Controller`, `service`, `repo`, `model`), Spring Data JPA/Hibernate, MySQL, and HTML templates under `src/main/resources/templates/`.

## Project Structure

```text
sports-management-app/
├── src/
│   ├── main/
│   │   ├── java/com/academy/
│   │   │   ├── Controller/
│   │   │   │   └── AthleteController.java
│   │   │   ├── model/
│   │   │   │   └── Athlete.java
│   │   │   ├── repo/
│   │   │   ├── service/
│   │   │   │   ├── AthleteService.java
│   │   │   │   └── IAthleteService.java
│   │   │   └── SportsManagementAppApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       ├── templates/
│   │       │   ├── athlete-form.html
│   │       │   └── athlete-list.html
│   │       └── application.properties
│   └── test/
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Tech Stack

- **Backend:** Java, Spring Boot
- **Persistence:** Spring Data JPA / Hibernate
- **Database:** MySQL
- **Views:** HTML templates (`athlete-list.html`, `athlete-form.html`)
- **Build Tool:** Maven (Maven Wrapper included)

## Configuration

The app reads database credentials from environment variables so secrets are not committed to Git:

| Property | Value |
| --- | --- |
| `spring.application.name` | `sports-management-app` |
| `server.port` | `8484` |
| `spring.datasource.url` | `${DB_URL}` |
| `spring.datasource.username` | `${DB_USERNAME}` |
| `spring.datasource.password` | `${DB_PASSWORD}` |
| `spring.jpa.hibernate.ddl-auto` | `update` |
| `spring.jpa.show-sql` | `true` |
| `spring.jpa.properties.hibernate.format_sql` | `true` |

## Getting Started

### Prerequisites

- JDK version matching `pom.xml`
- MySQL Server running locally (or remotely)
- Git (optional, for cloning)

### 1. Clone the repository

```bash
git clone [https://github.com/gowthamc6/sports-management-app.git](https://github.com/gowthamc6/sports-management-app.git)
cd sports-management-app
```

### 2. Create a MySQL database

Create an empty MySQL schema before starting the app (for example, `sports_management_db`). With `spring.jpa.hibernate.ddl-auto=update`, Hibernate updates the tables automatically on startup.

### 3. Set environment variables

Configure the following three variables with your MySQL connection details:

- **IntelliJ IDEA:** Go to **Run** → **Edit Configurations...** → **Environment variables**, then add:
  ```text
  DB_URL=jdbc:mysql://localhost:3306/sports_management_db;DB_USERNAME=root;DB_PASSWORD=your_mysql_password
  ```
- **Windows PowerShell:**
  ```powershell
  $env:DB_URL="jdbc:mysql://localhost:3306/sports_management_db"
  $env:DB_USERNAME="root"
  $env:DB_PASSWORD="your_mysql_password"
  ```
- **macOS / Linux:**
  ```bash
  export DB_URL="jdbc:mysql://localhost:3306/sports_management_db"
  export DB_USERNAME="root"
  export DB_PASSWORD="your_mysql_password"
  ```

### 4. Run the application

- **From IntelliJ IDEA:** Run `SportsManagementAppApplication.java`.
- **From terminal (Windows):**
  ```powershell
  .\mvnw.cmd spring-boot:run
  ```
- **From terminal (macOS / Linux):**
  ```bash
  ./mvnw spring-boot:run
  ```

The server starts on `http://localhost:8484`. Refer to `AthleteController.java` for the configured URL mappings to open the athlete list and form pages.

## Author

- **Gowtham C** — [@gowthamc6](https://github.com/gowthamc6)
