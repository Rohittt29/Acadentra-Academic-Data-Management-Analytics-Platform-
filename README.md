# Acadentra - Academic Data Management Platform

**📌 Note:** This project was upgraded to **Java 21 (LTS)** as part of a modernization effort. All tests pass and the application builds successfully on the new runtime.

**🔗 GitHub Repository:** Add your repo URL here after pushing (e.g. `https://github.com/your-username/acadentra`).


## Tech Stack
- **Backend:** Java 17, Spring Boot 3.2, Spring Data JPA, Hibernate, Maven
- **Database:** MySQL
- **Frontend:** HTML5, CSS3, Thymeleaf (Server-Side Rendering)

## Requirements
- Java 17+
- Maven
- MySQL Server

## Folder Structure
```text
Acadentra/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/acadentra/
│   │   │       ├── controller/
│   │   │       │   ├── DashboardController.java
│   │   │       │   ├── StudentController.java
│   │   │       │   └── SubjectController.java
│   │   │       ├── dto/
│   │   │       │   ├── DashboardSummary.java
│   │   │       │   ├── EnrollmentForm.java
│   │   │       │   └── StudentDto.java
│   │   │       ├── entity/
│   │   │       │   ├── Enrollment.java
│   │   │       │   ├── Student.java
│   │   │       │   └── Subject.java
│   │   │       ├── exception/
│   │   │       │   └── GlobalExceptionHandler.java
│   │   │       ├── repository/
│   │   │       │   ├── EnrollmentRepository.java
│   │   │       │   ├── StudentRepository.java
│   │   │       │   └── SubjectRepository.java
│   │   │       ├── service/
│   │   │       │   ├── DashboardService.java
│   │   │       │   ├── StudentService.java
│   │   │       │   └── SubjectService.java
│   │   │       └── AcadentraApplication.java
│   │   └── resources/
│   │       ├── static/css/
│   │       │   └── style.css
│   │       ├── templates/
│   │       │   ├── fragments/layout.html
│   │       │   ├── students/
│   │       │   │   ├── add-marks.html
│   │       │   │   ├── add-student.html
│   │       │   │   ├── edit-student.html
│   │       │   │   ├── list.html
│   │       │   │   └── view-student.html
│   │       │   ├── subjects/
│   │       │   │   ├── add-subject.html
│   │       │   │   └── list.html
│   │       │   ├── error.html
│   │       │   └── index.html
│   │       └── application.properties
│   └── test/
├── .gitignore
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Setup & Run Instructions

### 1. Database Setup
Ensure you have MySQL running. Create a new database named `acadentra`:
```sql
CREATE DATABASE acadentra;
```
*Note: Ensure your root user has password `root`. If it is different, modify `src/main/resources/application.properties`.*

### 2. Run the Application
You can run the application directly using the Maven wrapper included in the project:
**Windows (PowerShell/CMD):**
```bash
.\mvnw.cmd spring-boot:run
```
**Linux/Mac:**
```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`.

**Note:** The application contains a `CommandLineRunner` in `AcadentraApplication.java` that will automatically insert mock subjects, students, and marks into the database the very first time it connects to an empty database.

## Deployment Steps (Render / Railway)

### Deploying to Render
1. Push your `Acadentra` folder to a GitHub repository.
2. In Render, create a new "Web Service" and link your GitHub repository.
3. For the **Environment**, choose `Docker` or `Java` (If using Docker, you will need to add a standard Dockerfile. Since Render supports Java via Docker, the best way is to add a simple `Dockerfile`).
4. **Environment Variables:**
   Add these environment variables in your Render web service configuration:
   - `MYSQL_URL` : the connection string provided by your managed MySQL database (e.g. `jdbc:mysql://<host>:<port>/<db>?useSSL=false`)
   - `MYSQL_USER` : Database username
   - `MYSQL_PASSWORD` : Database password

### Database on Render/Railway
Render does not offer managed MySQL by default (they use PostgreSQL). 
To stick to MySQL, you can create a free MySQL database on **Railway** or **Aiven**.
Copy the credentials from the railway MySQL service and add them to your Render/Railway Web Service Environment variables.
