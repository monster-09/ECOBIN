# EcoBin - E-Waste Management System

A clean, modern web application for smart e-waste collection and management built with Spring Boot backend and React frontend.

## 🚀 Quick Start

### Prerequisites
- **Java 17+**
- **Node.js 18+**
- **MySQL 8.0+**
- **Maven 3.8+**

### 1. Database Setup
```bash
# Install MySQL if not installed
# Ubuntu/Debian:
sudo apt update && sudo apt install mysql-server

# Create database and import schema
mysql -u root -p < database/schema.sql
```

### 2. Backend Setup (IntelliJ IDEA)
1. Open IntelliJ IDEA
2. File → Open → Select `backend` directory
3. IntelliJ will detect Maven project automatically
4. Right-click `EcoBinApplication.java` → "Run 'EcoBinApplication.main()'"
5. Backend will start on http://localhost:8080

### 3. Frontend Setup (VS Code)
1. Open VS Code
2. File → Open Folder → Select `ECOBIN` directory
3. Open terminal in VS Code: `cd frontend && npm install`
4. Run: `npm run dev`
5. Frontend will start on http://localhost:3000

### 4. Test the Application
1. **Login with admin account:**
   - Email: admin@ecobin.com
   - Password: admin123

2. **Register new user:**
   - Go to http://localhost:3000/register
   - Fill form and create account
   - Login with new credentials

## 📁 Project Structure

```
ECOBIN/
├── backend/                    # Spring Boot backend
│   ├── src/main/java/com/ecobin/
│   │   ├── EcoBinApplication.java     # Main application
│   │   ├── config/SecurityConfig.java  # Security configuration
│   │   ├── controller/AuthController.java
│   │   ├── dto/                       # Data transfer objects
│   │   ├── entity/                    # JPA entities
│   │   │   ├── User.java
│   │   │   └── EwasteRequest.java
│   │   ├── repository/               # JPA repositories
│   │   └── service/AuthService.java
│   ├── src/main/resources/
│   │   └── application.properties     # Configuration
│   └── pom.xml                      # Maven dependencies
│
├── frontend/                   # React frontend
│   ├── src/
│   │   ├── App.jsx                # Main app component
│   │   ├── pages/                 # Page components
│   │   │   ├── Login.jsx
│   │   │   ├── Register.jsx
│   │   │   └── Dashboard.jsx
│   │   ├── utils/api.js            # API configuration
│   │   └── main.jsx                # Entry point
│   ├── package.json               # Dependencies
│   └── vite.config.js              # Vite configuration
│
└── database/
    └── schema.sql                # Database schema
```

## ✅ Features Implemented

### Backend (Spring Boot)
- ✅ JWT authentication with secure token generation
- ✅ User registration and login
- ✅ Role-based authorization (USER, ADMIN, PICKUP_PERSONNEL)
- ✅ JPA entities with proper table mappings
- ✅ RESTful API endpoints
- ✅ Spring Security configuration
- ✅ CORS configuration for React frontend

### Frontend (React)
- ✅ Modern React 18 with Vite
- ✅ Tailwind CSS for styling
- ✅ JWT token management
- ✅ Protected routes
- ✅ Form validation
- ✅ Responsive design
- ✅ Clean component structure

### Database
- ✅ MySQL 8.0 with proper relationships
- ✅ Users table with role-based access
- ✅ E-waste requests with comprehensive fields
- ✅ Proper indexing and constraints
- ✅ Default admin user

## 🔧 Configuration

### Backend Configuration (`application.properties`)
```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/ecobin
spring.datasource.username=root
spring.datasource.password=password

# JWT
jwt.secret=mySecretKey123456789012345678901234567890
jwt.expiration=86400000
```

### Frontend Environment
- API calls are proxied to http://localhost:8080/api
- JWT tokens stored in localStorage
- CORS configured for localhost:3000

## 🎯 Default Login Credentials

**Admin Account:**
- Email: admin@ecobin.com
- Password: admin123

## 🚀 Development Workflow

1. **Start MySQL service**
2. **Open IntelliJ IDEA** → Run backend
3. **Open VS Code** → Run frontend
4. **Both auto-reload on changes**

The application is clean, properly structured, and ready for production use! 🌟