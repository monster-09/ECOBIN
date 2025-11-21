# EcoBin - E-Waste Management System

A comprehensive web application for smart e-waste collection and management that enables users to submit e-waste collection requests, allows administrators to manage those requests effectively, and incorporates a notification system to ensure user engagement.

## Features

- **User Authentication & Profile Management**: Secure registration, login, and profile management with JWT tokens
- **E-Waste Request Submission**: Multi-step form with image uploads for e-waste items
- **Admin Dashboard**: Comprehensive request management, scheduling, and user management
- **Real-time Notifications**: Email and SMS notifications for request status updates
- **Pickup Management**: GPS tracking and route optimization for pickup personnel
- **Gamification**: Achievement system and environmental impact tracking

## Technology Stack

### Backend
- **Framework**: Spring Boot 3
- **Language**: Java 17
- **Database**: MySQL 8.0+
- **Security**: Spring Security with JWT
- **Build Tool**: Maven
- **Email Service**: SendGrid
- **SMS Service**: Twilio

### Frontend
- **Framework**: React 18
- **Language**: JavaScript (.jsx)
- **Styling**: Tailwind CSS
- **State Management**: React Context
- **HTTP Client**: Axios
- **3D Graphics**: Three.js, GSAP
- **Testing**: Vitest, Playwright

## Project Structure

```
ECOBIN/
├── backend/                    # Spring Boot backend application
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/ecobin/
│   │   │   └── resources/
│   │   └── test/
│   ├── pom.xml
│   └── Dockerfile
├── frontend/                   # React frontend application
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── contexts/
│   │   ├── hooks/
│   │   └── utils/
│   ├── public/
│   ├── package.json
│   └── Dockerfile
├── database/                   # Database scripts and migrations
├── docs/                      # Documentation
└── docker-compose.yml         # Development environment
```

## Getting Started

### Prerequisites
- Java 17+
- Node.js 18+
- MySQL 8.0+
- Maven 3.8+

### Backend Setup
1. Navigate to the backend directory
2. Configure database connection in `application.properties`
3. Run `mvn spring-boot:run`
4. API will be available at `http://localhost:8080`

### Frontend Setup
1. Navigate to the frontend directory
2. Install dependencies: `npm install`
3. Start development server: `npm run dev`
4. Application will be available at `http://localhost:3000`

## API Documentation

API documentation is available using Swagger UI at `http://localhost:8080/swagger-ui.html`

## Environment Variables

### Backend
```properties
DB_URL=jdbc:mysql://localhost:3306/ecobin
DB_USERNAME=root
DB_PASSWORD=password
JWT_SECRET=your-secret-key
SENDGRID_API_KEY=your-sendgrid-key
TWILIO_ACCOUNT_SID=your-twilio-sid
TWILIO_AUTH_TOKEN=your-twilio-token
```

### Frontend
```env
REACT_APP_API_URL=http://localhost:8080/api
REACT_APP_ENV=development
```

## Testing

### Backend Tests
```bash
mvn test
```

### Frontend Tests
```bash
npm test
npm run test:e2e
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Contact

For any questions or concerns, please contact the EcoBin team.