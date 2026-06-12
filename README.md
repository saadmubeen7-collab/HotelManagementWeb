# Hotel Management System

## Project Overview

Hotel Management System is a Java web application developed using Spring MVC, JDBC, JPA (Hibernate), JSP, Servlets, Filters, and MySQL.

The system allows administrators, customers, and receptionists to perform hotel management operations such as room management, booking management, payment processing, check-in/check-out operations, and report viewing.

---

## Technologies Used

### Backend

- Java 17
- Spring MVC
- JDBC
- JPA (Hibernate)
- Jakarta Servlet API

### Frontend

- JSP
- JSTL
- HTML
- CSS

### Database

- MySQL

### Build Tool

- Maven

### Server

- Apache Tomcat

---

## Project Architecture

The application follows a layered architecture:

### Controller Layer

Handles incoming HTTP requests and navigation.

Examples:

- AdminController
- CustomerController
- ReceptionController
- PaymentController
- AuthController

### Service Layer

Contains business logic.

Examples:

- BookingService
- CustomerService
- RoomService
- PaymentService

### Repository Layer

Responsible for database access.

Examples:

- BookingRepository
- CustomerRepository
- RoomRepository
- PaymentRepository

### Entity Layer

Represents database tables.

Examples:

- Customer
- Room
- Booking
- Payment

---

## User Roles

### Admin

Admin can:

- Manage rooms
- View room information
- Access reports
- View dashboard statistics

### Customer

Customer can:

- Register account
- Login
- Create bookings
- View booking history
- View payments
- Complete payments

### Receptionist

Receptionist can:

- View pending check-ins
- View pending check-outs
- Perform guest check-in
- Perform guest check-out
- Monitor daily operations

---

## Major Features

### Authentication

- User login
- User logout
- Session management

### Authorization

Role-based access control implemented using AuthenticationFilter.

Protected areas:

- /admin/*
- /customer/*
- /reception/*

Unauthorized access redirects users to a 403 page.

---

## Room Management

Admin can:

- Add room
- Update room
- Delete room
- View room status

Room statuses:

- AVAILABLE
- OCCUPIED
- MAINTENANCE

---

## Booking Management

Customers can create bookings.

Validation includes:

- No past bookings
- Valid check-in/check-out dates
- Room availability checks
- Prevention of overlapping bookings

Booking statuses:

- PENDING
- CONFIRMED
- CHECKED_IN
- CHECKED_OUT
- CANCELLED

---

## Payment Management

Payment workflow:

Create Booking
→ Booking Status = PENDING

Create Payment
→ Payment Status = PENDING

Complete Payment
→ Payment Status = COMPLETED
→ Booking Status = CONFIRMED

Payment statuses:

- PENDING
- COMPLETED
- FAILED
- REFUNDED

---

## Reception Operations

### Check-In

When receptionist performs check-in:

- Booking status changes to CHECKED_IN
- Room status changes to OCCUPIED

### Check-Out

When receptionist performs check-out:

- Booking status changes to CHECKED_OUT
- Room status changes to AVAILABLE

---

## Security Features

### Session-Based Authentication

Users must be logged in to access protected pages.

### Role-Based Authorization

Users cannot access pages belonging to other roles.

Examples:

- Customer cannot access Admin pages
- Receptionist cannot access Admin pages
- Unauthorized URL manipulation is blocked

### Global Exception Handling

Implemented using:

- @ControllerAdvice
- @ExceptionHandler

Provides centralized exception handling across the application.

---

## Dashboard Statistics

### Admin Dashboard

Displays:

- Total Rooms
- Available Rooms
- Occupied Rooms

### Reception Dashboard

Displays:

- Pending Check-Ins
- Pending Check-Outs
- Total Daily Operations
- Available Rooms
- Occupied Rooms

---

## Database Tables

### customers

Stores customer information.

### rooms

Stores room information and room status.

### bookings

Stores booking records.

### payments

Stores payment records.

---

## Future Enhancements

- BCrypt password encryption
- Invoice generation
- Email notifications
- Advanced reporting
- Search and filtering
- Pagination support
- Spring Security integration

---

## Author

Saad Sharief

Academic Project developed using Spring MVC, JDBC, Hibernate/JPA, JSP, and MySQL.
