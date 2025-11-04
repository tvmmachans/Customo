# Customo RoBo - Comprehensive Project Documentation

## Table of Contents
1. [Project Overview](#project-overview)
2. [Architecture Overview](#architecture-overview)
3. [Tech Stack](#tech-stack)
4. [Backend Architecture](#backend-architecture)
5. [Frontend Architecture](#frontend-architecture)
6. [Database Schema](#database-schema)
7. [API Documentation](#api-documentation)
8. [Authentication & Security](#authentication--security)
9. [Core Features & Workflows](#core-features--workflows)
10. [Installation & Setup](#installation--setup)
11. [Configuration](#configuration)
12. [Testing](#testing)
13. [Deployment](#deployment)
14. [Contributing](#contributing)

---

## Project Overview

Customo RoBo is a comprehensive robotics platform that enables users to design, build, and manage custom robots. The platform provides an end-to-end solution for robotics enthusiasts, engineers, and businesses to create custom robotic systems with integrated device management, real-time monitoring, and e-commerce capabilities.

### Core Functionality
- **Custom Robot Building**: Interactive platform for designing and configuring custom robots
- **Device Management**: Real-time monitoring and control of robotic devices
- **E-commerce Integration**: Complete shopping experience for robotics components
- **Service Automation**: Automated maintenance scheduling and service management
- **Real-time Monitoring**: Live device status tracking and telemetry data
- **User Management**: Comprehensive authentication and profile management
- **Order Management**: Full order lifecycle from cart to delivery

### Business Value
- Enables rapid prototyping of custom robotics solutions
- Provides centralized device management for fleets of robots
- Offers marketplace for robotics components and services
- Supports both individual makers and enterprise deployments

---

## Architecture Overview

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Frontend      │    │   Backend       │    │   Database      │
│   (React)       │◄──►│   (Spring Boot) │◄──►│   (H2/Postgre)  │
│                 │    │                 │    │                 │
│ • React 18      │    │ • REST APIs     │    │ • JPA Entities  │
│ • TypeScript    │    │ • JWT Auth      │    │ • Migrations    │
│ • Vite          │    │ • WebSocket     │    │ • Flyway        │
│ • Tailwind CSS  │    │ • Spring Sec    │    │                 │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                       │                       │
         ▼                       ▼                       ▼
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Docker        │    │   Nginx         │    │   Redis         │
│   Containers    │    │   Reverse Proxy │    │   Cache         │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

### System Components
- **Frontend**: Single Page Application (SPA) built with React
- **Backend**: RESTful API server built with Spring Boot
- **Database**: Relational database with JPA/Hibernate ORM
- **Cache**: Redis for session management and caching
- **WebSocket**: Real-time communication for device monitoring
- **Reverse Proxy**: Nginx for load balancing and static file serving

---

## Tech Stack

### Frontend Technologies
- **React 18**: Modern React with hooks and concurrent features
- **TypeScript**: Type-safe development with strict mode
- **Vite**: Fast build tool and development server
- **Tailwind CSS**: Utility-first CSS framework
- **Radix UI**: Accessible component primitives
- **React Router**: Client-side routing
- **TanStack Query**: Data fetching and caching
- **React Hook Form**: Form handling with validation
- **Zod**: Schema validation
- **Framer Motion**: Smooth animations and transitions
- **Sonner**: Toast notifications

### Backend Technologies
- **Spring Boot 3.2.5**: Java web framework
- **Java 17**: Modern Java features (records, pattern matching)
- **Spring Data JPA**: Data persistence layer
- **Hibernate**: ORM framework
- **Spring Security**: Authentication and authorization
- **JWT**: Token-based authentication
- **Spring WebSocket**: Real-time communication
- **Flyway**: Database migration management
- **H2/PostgreSQL**: Database engines
- **Redis**: Caching and session storage
- **Stripe**: Payment processing

### DevOps & Tools
- **Docker**: Containerization
- **Docker Compose**: Multi-container orchestration
- **Maven**: Java dependency management
- **NPM/PNPM**: JavaScript package management
- **ESLint**: Code linting
- **Prettier**: Code formatting
- **Vitest**: Unit testing
- **GitHub Actions**: CI/CD pipelines

---

## Backend Architecture

### Project Structure
```
backend-java/
├── src/main/java/com/customo/backend/
│   ├── CustomoApplication.java          # Main application class
│   ├── config/                          # Configuration classes
│   │   ├── SecurityConfig.java          # Spring Security setup
│   │   ├── JwtAuthenticationFilter.java # JWT filter
│   │   └── WebSocketConfig.java         # WebSocket configuration
│   ├── controller/                      # REST controllers
│   │   ├── AuthController.java          # Authentication endpoints
│   │   ├── ProductController.java       # Product management
│   │   ├── CartController.java          # Shopping cart
│   │   ├── DeviceController.java        # Device management
│   │   ├── PaymentController.java       # Payment processing
│   │   └── GlobalExceptionHandler.java  # Error handling
│   ├── service/                         # Business logic
│   │   ├── AuthService.java             # Authentication logic
│   │   ├── ProductService.java          # Product operations
│   │   ├── DeviceService.java           # Device management
│   │   └── PaymentService.java          # Payment processing
│   ├── repository/                      # Data access layer
│   │   ├── UserRepository.java          # User data access
│   │   ├── ProductRepository.java       # Product data access
│   │   ├── DeviceRepository.java        # Device data access
│   │   └── CartItemRepository.java      # Cart data access
│   ├── entity/                          # JPA entities
│   │   ├── User.java                    # User entity
│   │   ├── Product.java                 # Product entity
│   │   ├── Device.java                  # Device entity
│   │   ├── Order.java                   # Order entity
│   │   └── RefreshToken.java            # Refresh token entity
│   ├── dto/                             # Data transfer objects
│   │   ├── AuthRequest.java             # Login request
│   │   ├── AuthResponse.java            # Authentication response
│   │   ├── ProductDto.java              # Product data
│   │   └── DeviceDto.java               # Device data
│   └── util/                            # Utility classes
│       └── JwtUtil.java                 # JWT token utilities
├── src/main/resources/
│   ├── application.properties           # Application configuration
│   ├── application-prod.properties      # Production config
│   └── db/migration/                    # Database migrations
│       └── V1__Baseline.sql             # Initial schema
└── pom.xml                              # Maven configuration
```

### Key Backend Components

#### 1. Main Application Class
```java
@SpringBootApplication
public class CustomoApplication {
```
backend-java/
├── src/main/java/com/customo/backend/
│   ├── CustomoApplication.java          # Main application class
│   ├── config/                          # Configuration classes
│   │   ├── SecurityConfig.java          # Spring Security setup
│   │   ├── JwtAuthenticationFilter.java # JWT filter
│   │   └── WebSocketConfig.java         # WebSocket configuration
│   ├── controller/                      # REST controllers
│   │   ├── AuthController.java          # Authentication endpoints
│   │   ├── ProductController.java       # Product management
│   │   ├── CartController.java          # Shopping cart
│   │   ├── DeviceController.java        # Device management
│   │   ├── DeviceMonitoringController.java # Device monitoring
│   │   ├── PaymentController.java       # Payment processing
│   │   ├── AdminController.java         # Admin operations
│   │   ├── HealthController.java        # Health checks
│   │   └── GlobalExceptionHandler.java  # Error handling
│   ├── service/                         # Business logic
│   │   ├── AuthService.java             # Authentication logic
│   │   ├── ProductService.java          # Product operations
│   │   ├── DeviceService.java           # Device management
│   │   └── PaymentService.java          # Payment processing
│   ├── repository/                      # Data access layer
│   │   ├── UserRepository.java          # User data access
│   │   ├── ProductRepository.java       # Product data access
│   │   ├── DeviceRepository.java        # Device data access
│   │   └── RefreshTokenRepository.java  # Token management
│   ├── entity/                          # JPA entities
│   │   ├── User.java                    # User model
│   │   ├── Product.java                 # Product model
│   │   ├── Device.java                  # Device model
│   │   ├── Order.java                   # Order model
│   │   └── RefreshToken.java            # Refresh token model
│   ├── dto/                             # Data transfer objects
│   │   ├── AuthRequest.java             # Login request
│   │   ├── AuthResponse.java            # Authentication response
│   │   ├── RegisterRequest.java         # Registration request
│   │   └── ProductDto.java              # Product data
