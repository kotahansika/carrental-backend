# SkillHive - Backend (Spring Boot)

## Overview
Minimal Spring Boot backend skeleton for the SkillHive frontend. Contains basic entities, repositories, services, and controllers for Users, Categories, and Projects.

## How to run
1. Install Java 11+ and Maven.
2. Create a MySQL database `skillhive` and update `src/main/resources/application.properties` with your DB username/password.
3. Import this project into **Eclipse** as an existing Maven project or run:
   ```
   mvn spring-boot:run
   ```
4. The server will start on port 8080.

## Available example endpoints
- `POST /api/users/register`  - Register a user
- `POST /api/users/login`     - Simple login (no JWT)
- `GET  /api/categories`      - List categories
- `POST /api/projects`        - Create a project
- `GET  /api/projects`        - List projects

This is a starter skeleton — expand security, validation, DTOs and exception handling for production.
