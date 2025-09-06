# Eclipse Issue Tracker API

A RESTful API for tracking and managing software issues, built with Spring Boot and PostgreSQL.

## Features

- User authentication with JWT
- Role-based access control (Admin, Developer, Tester)
- CRUD operations for issues
- Issue status tracking (Open, In Progress, Resolved, Closed)
- Priority levels (Low, Medium, High, Critical)
- Assignment of issues to users

## Setup

1. Install PostgreSQL and create a database named `eclipse_issue_tracker`
2. Update the database credentials in `application.properties`
3. Run the application using `mvn spring-boot:run`
4. The API will be available at `http://localhost:8080`

## API Endpoints

### Authentication
- `POST /api/auth/login` - Authenticate user and get JWT token

### Users
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `POST /api/users` - Create a new user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

### Issues
- `GET /api/issues` - Get all issues
- `GET /api/issues/{id}` - Get issue by ID
- `POST /api/issues` - Create a new issue
- `PUT /api/issues/{id}` - Update issue
- `DELETE /api/issues/{id}` - Delete issue
- `GET /api/issues/status/{status}` - Get issues by status
- `GET /api/issues/assigned/{userId}` - Get issues assigned to user

## Default Roles

- ADMIN: Full access to all endpoints
- DEVELOPER: Can create and update issues, view users
- TESTER: Can view and create issues

## Technologies Used

- Java 21
- Spring Boot 3.2.0
- Spring Security with JWT
- Spring Data JPA
- PostgreSQL
- Lombok
- Maven

## Database Schema

The application automatically creates these tables:
- `users` - User information and credentials
- `issues` - Issue tracking and assignment