# Customo RoBo - Comprehensive Project Documentation

## Table of Contents
1. [Project Overview](#project-overview)
2. [Architecture](#architecture)
3. [Technology Stack](#technology-stack)
4. [Backend Implementation](#backend-implementation)
5. [Frontend Implementation](#frontend-implementation)
6. [Database Schema](#database-schema)
7. [API Documentation](#api-documentation)
8. [Security Implementation](#security-implementation)
9. [Installation & Setup](#installation--setup)
10. [Configuration](#configuration)
11. [Usage Guide](#usage-guide)
12. [Testing](#testing)
13. [Deployment](#deployment)
14. [Contributing](#contributing)
15. [Troubleshooting](#troubleshooting)

---

## Project Overview

Customo RoBo is a comprehensive robotics platform that enables users to design, build, and manage custom robots. The platform provides an end-to-end solution for robotics enthusiasts, professionals, and businesses, featuring custom robot building tools, device management, real-time monitoring, e-commerce functionality, and automated service scheduling.

### Core Features
- **Custom Robot Building**: Interactive platform for designing and configuring custom robots
- **Device Management**: Comprehensive device registration, monitoring, and control
- **Real-time Monitoring**: Live device status tracking with telemetry data
- **E-commerce Platform**: Complete shopping experience for robotics components
- **User Authentication**: Secure JWT-based authentication with role-based access
- **Shopping Cart & Checkout**: Full e-commerce functionality with payment integration
- **Order Management**: Complete order lifecycle management
- **Service Automation**: Automated service ticket creation and management
- **Admin Dashboard**: Administrative controls for product and user management

### Business Logic Flow
1. **User Registration/Login**: Users register and authenticate using JWT tokens
2. **Product Browsing**: Users browse products by categories, brands, and search filters
3. **Cart Management**: Add/remove items, update quantities, persist cart state
4. **Checkout Process**: Create orders, process payments via Stripe integration
5. **Device Registration**: Users register their robotic devices for monitoring
6. **Device Monitoring**: Real-time telemetry data collection and visualization
7. **Service Requests**: Automated service ticket creation for device maintenance
8. **Custom Builds**: Design and quote custom robot configurations

---

## Architecture

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Frontend      │    │   Backend API   │    │   Database      │
│   (React)       │◄──►│   (Spring Boot) │◄──►│   (H2/Postgre)  │
│                 │    │                 │    │                 │
│ • React 18      │    │ • REST APIs     │    │ • JPA Entities  │
│ • TypeScript    │    │ • JWT Auth      │    │ • Migrations    │
│ • Vite          │    │ • Services      │    │ • Flyway        │
│ • Tailwind CSS  │    │ • Controllers   │    │                 │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                       │                       │
         ▼                       ▼                       ▼
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   WebSocket     │    │   External APIs │    │   File Storage  │
│   (Real-time)   │    │   (Stripe, etc) │    │   (Cloudinary)  │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

### Layered Architecture
- **Presentation Layer**: React components with TypeScript
- **Application Layer**: React contexts, hooks, and services
- **API Layer**: RESTful endpoints with Spring Boot
- **Service Layer**: Business logic implementation
- **Data Access Layer**: JPA repositories and entities
- **Infrastructure Layer**: Database, caching, external services

---

## Technology Stack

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
- **Java 17**: Modern Java features (records, text blocks, etc.)
- **Spring Data JPA**: Data persistence layer
- **Hibernate**: ORM framework
- **Spring Security**: Authentication and authorization
- **JWT**: Token-based authentication
- **H2 Database**: In-memory database for development
- **PostgreSQL**: Production database
- **Flyway**: Database migration tool
- **WebSocket**: Real-time communication
- **Stripe Java**: Payment processing
- **Redis**: Caching and session management

### Development Tools
- **Maven**: Build automation
- **Docker**: Containerization
- **Docker Compose**: Multi-container orchestration
- **ESLint**: Code linting
- **Prettier**: Code formatting
- **Vitest**: Unit testing
- **JUnit**: Backend testing

---

## Backend Implementation

### Core Components

#### 1. Entities (JPA)
The backend uses JPA entities to represent database tables:

**User Entity** (`User.java`):
```java
@Entity
@Table(name = "users")
public class User {
    @Id
    private String id;
    @Column(unique = true, nullable = false)
    private String email;
    @Column(nullable = false)
    private String password;
    private String firstName, lastName, phone, company;
    private boolean isActive = true;
    private Instant createdAt, updatedAt;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "user_roles", ...)
    private Set<Role> roles = new HashSet<>();
}
```

**Product Entity** (`Product.java`):
```java
@Entity
@Table(name = "products")
public class Product {
    @Id
| Stripe Java | 24.16.0 | Payment processing |

### Development Tools

- **Build Tools**: Maven, Vite
- **Testing**: Vitest, JUnit
- **Code Quality**: ESLint, Prettier, TypeScript strict mode
- **Containerization**: Docker, Docker Compose
- **Version Control**: Git

## 🔧 Backend Details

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
