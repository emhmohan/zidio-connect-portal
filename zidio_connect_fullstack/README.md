
# ZIDIO Connect — Full Stack Demo (Spring Boot + H2 + Static frontend)

## What this package contains
- `backend/` (Maven/Spring Boot project)
  - REST APIs for auth, jobs, applications
  - H2 file-based DB (data persisted under `data/` folder)
  - File upload saves resumes into `uploads/`
- `db/mysql_schema.sql` — MySQL schema for production
- `README.md` — this file
- `LICENSE` — MIT

## Quick start (local demo, easiest)
Requirements: Java 11+, Maven

1. Extract the zip.
2. Open a terminal in the project root (where `pom.xml` is).
3. Run:
   ```bash
   mvn spring-boot:run
   ```
4. Open http://localhost:8080 in your browser.
5. Use Register → create a Student account → Login → Student dashboard → Apply (upload a resume).

## Notes
- H2 console is enabled at http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:file:./data/zidio_db`
  - Username: `sa` (no password)
- To use MySQL in production, update `src/main/resources/application.properties` with your MySQL URL and credentials and run `mvn clean package`.

## Project extensions (recommended for submission)
- Add JWT-based authentication and role-based access control.
- Replace H2 with MySQL and deploy to a cloud host.
- Add email notifications and admin analytics dashboards.
