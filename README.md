# Finance Dashboard Backend

## Objective
This project is developed for the Zorvyn Backend Developer Intern assignment.

It is a backend application for managing users, financial records, and dashboard summary data.

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman

## Features
- User Management
- Financial Record CRUD
- Filter Records by Type
- Filter Records by Category
- Filter Records by Date Range
- Dashboard Summary
- Recent Activity
- Category Summary
- Validation
- Global Exception Handling

## Project Structure
- controller
- service
- dao
- repository
- entity
- dto
- responsestructure
- util
- exception

## API Endpoints

### User APIs
- POST /users
- GET /users
- GET /users/{id}
- PUT /users/{id}
- PATCH /users/{id}/status/{active}

### Financial Record APIs
- POST /records
- GET /records
- GET /records/{id}
- PUT /records/{id}
- DELETE /records/{id}

### Filter APIs
- GET /records/type/{type}
- GET /records/category/{category}
- GET /records/date-range?startDate=dd-mm-yyyy&endDate=dd-mm-yyyy
- GET /records/type/{type}/category/{category}

### Dashboard APIs
- GET /dashboard/summary
- GET /dashboard/recent-activity
- GET /dashboard/category-summary

## How to Run
1. Open the project in STS / Eclipse
2. Make sure MySQL is running
3. Update database username and password in `application.properties`
4. Run `FinanceDashboardApplication.java`
5. Test APIs using Postman

## Sample User JSON
```json
{
  "name": "Finance Admin",
  "email": "financeadmin@gmail.com",
  "role": "ADMIN",
  "active": true
}