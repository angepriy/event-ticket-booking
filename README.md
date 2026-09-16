# 🎟️ Event & Ticket Booking API

A backend REST API for managing events, users, bookings, and tickets with JWT-based authentication and role-based authorization.

## 🚀 Project Overview

The Event & Ticket Booking API is a Spring Boot backend application designed to manage the complete event booking workflow.

Users can register and login securely using JWT authentication, browse upcoming events, book tickets, and cancel their bookings.

Administrators can create, update, delete, complete, and cancel events and manage booking-related operations.

## ✨ Features

### 🔐 Authentication & Authorization
- User registration
- User login
- JWT-based authentication
- BCrypt password encryption
- Role-based authorization
- USER and ADMIN roles
- Protected API endpoints

### 🎫 Event Management
- Create events
- Get event by ID
- Search events by name and place
- Pagination
- Sorting
- Update events
- Delete events
- Complete events
- Cancel events
- Automatic available-ticket management

### 📑 Booking Management
- Create bookings
- Generate tickets automatically
- Calculate total booking amount
- View booking details
- View user bookings
- View event bookings
- Cancel bookings
- Restore available tickets after cancellation

### 🎟️ Ticket Management
- Unique ticket number generation
- Attendee details
- Ticket status management
- Individual ticket cancellation
- Prevent cancellation of used tickets

### 🛡️ Error Handling & Validation
- Request validation using Jakarta Validation
- Global exception handling
- Custom error responses
- Resource-not-found handling
- Access-denied handling
- Ticket availability validation

### 📊 API Documentation
- Swagger UI
- OpenAPI documentation
- Interactive API testing

### ⚙️ Backend Utilities
- Request ID generation
- Request logging
- API execution-time tracking
- DTO-based API design
- Entity-to-DTO mapping

## 🛠️ Tech Stack

| Technology | Usage |
|---|---|
| Java | Programming Language |
| Spring Boot | Backend Framework |
| Spring Web | REST APIs |
| Spring Data JPA | Database Access |
| Spring Security | Authentication & Authorization |
| JWT | Token-based Authentication |
| MySQL | Database |
| Maven | Dependency Management |
| Lombok | Boilerplate Reduction |
| Swagger / OpenAPI | API Documentation |
| IntelliJ IDEA | Development Environment |
| Postman | API Testing |

## 🏗️ Project Architecture

```text
Client / Postman
       ↓
Request Logging Filter
       ↓
JWT Authentication Filter
       ↓
Spring Security
       ↓
Request Timing Interceptor
       ↓
Controller
       ↓
DTO + Validation
       ↓
Service Layer
       ↓
Repository Layer
       ↓
MySQL Database