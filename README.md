# Todo API - Spring Boot

This project is a RESTful API for task management (To-Do List), developed using Spring Boot. It demonstrates backend development principles, including clean architecture, validation, error handling, and data transfer patterns.

---

## Overview

The API allows clients to create, retrieve, update, and delete tasks. It is designed following a layered architecture, ensuring separation of concerns and maintainability.

---

## Technologies Used

- Java 17+
- Spring Boot
- Spring Data JPA
- H2 Database (in-memory)
- Maven
- Jakarta Bean Validation

---

## Project Architecture

The application follows a standard layered design:


controller  → handles HTTP requests
service     → contains business logic
repository  → interacts with the database
model       → entity representing database structure
dto         → data transfer objects (input/output)
exception   → global error handling

```

---

## Features

The API supports the following operations:

- Create a new task
- Retrieve all tasks
- Retrieve a task by ID
- Update an existing task
- Delete a task

---

## Implemented Concepts

This project includes:

- Full CRUD operations
- Input validation using Jakarta Validation (`@NotBlank`)
- Global exception handling
- Use of DTOs for separation between API and persistence layers
- Conversion between entity and DTO objects
- Layered architecture pattern

---

## API Endpoints

| Method | Endpoint        | Description              |
|--------|-----------------|--------------------------|
| POST   | /tasks          | Create a new task        |
| GET    | /tasks          | Retrieve all tasks       |
| GET    | /tasks/{id}     | Retrieve task by ID      |
| PUT    | /tasks/{id}     | Update a task            |
| DELETE | /tasks/{id}     | Delete a task            |

---

## Example Request

### Create a task

```json
POST /tasks
{
  "title": "Study Spring Boot",
  "description": "Complete the API project",
  "status": "PENDING"
}
```

---

## Example Response

**JSON**

**{**

**  "id": 1,**

**  "title": "Study Spring Boot",**

**  "description": "Complete the API project",**

**  "status": "PENDING",**

**  "createdAt": "...",**

**  "updatedAt": "..."**

**}**

Mostrar mais linhas

---

## Validation Example

### Invalid input:

**JSON**

**{**

**  "title": "",**

**  "status": ""**

**}**

Mostrar mais linhas

### Response:

**JSON**

**{**

**  "title": "Title is mandatory",**

**  "status": "Status is mandatory"**

**}**

Mostrar mais linhas

---

## Running the Application

1. Clone the repository:

**Shell**

**git clone https://github.com/your-username/todo-api.git**

Mostrar mais linhas

1. Navigate to the project directory:

**Shell**

**cd todo-api**

Mostrar mais linhas

1. Run the application:

**Shell**

**./mvnw spring-boot:run**

**``**

Mostrar mais linhas

---

## Database

This project uses the H2 in-memory database for development and testing.

Data is not persisted between application restarts.

---

## Possible Improvements

* Replace H2 with a persistent database such as PostgreSQL
* Add API documentation (Swagger/OpenAPI)
* Implement authentication and authorisation
* Deploy the application to a cloud platform

---

## About the Project

This project was developed as part of backend learning, focusing on:

* REST API design
* Data persistence with JPA
* Validation and error handling
* Clean architecture principles

---

## Author

Vinicius Prata Lima
