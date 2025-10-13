# Home Service Platform - Proof of Concept

A microservices-based platform connecting customers with verified service providers for home services including cleaning, plumbing, electrical work, and more.

## Project Overview

This proof of concept demonstrates a professional home services marketplace with the following key features:
- User registration and authentication (customers, service providers, admins)
- Service provider verification and management
- Service discovery and search functionality
- Booking and scheduling system
- Integrated payment processing
- Reviews and ratings system
- Real-time notifications

## Technology Stack

**Backend:**
- Spring Boot 3.5.5
- Spring Security with JWT authentication
- Spring Data JPA with Hibernate
- PostgreSQL (Supabase) / H2 Database
- Maven for dependency management

**Frontend:**
- React 19
- Vite (build tool)
- React Router for navigation
- Axios for API calls
- Bootstrap + Tailwind CSS for styling

---

## Prerequisites

Before running the application, ensure you have the following installed:

- **Java Development Kit (JDK)**: Version 17 or higher
- **Maven**: Version 3.6 or higher
- **Node.js**: Version 18 or higher
- **npm**: Version 9 or higher
- **PostgreSQL**: (Optional - if not using H2 in-memory database)

---

## Installation & Setup

### Backend Setup (Spring Boot)

1. **Navigate to the backend directory:**
   ```bash
   cd poc/HomeServicePlatform
   ```

2. **Install Maven dependencies:**
   ```bash
   mvn clean install
   ```

3. **Configure the database:**

   **Option A: Using H2 In-Memory Database (Development)**
   - Open `src/main/resources/application.properties`
   - Ensure H2 configuration is uncommented:
     ```properties
     spring.datasource.url=jdbc:h2:mem:testdb
     spring.datasource.driverClassName=org.h2.Driver
     spring.datasource.username=sa
     spring.datasource.password=password
     spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
     spring.h2.console.enabled=true
     ```

   **Option B: Using PostgreSQL/Supabase (Production)**
   - Open `src/main/resources/application.properties`
   - Update the PostgreSQL configuration with your credentials:
     ```properties
     spring.datasource.url=jdbc:postgresql://<your-db-host>:5432/<your-db-name>
     spring.datasource.username=<your-username>
     spring.datasource.password=<your-password>
     spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
     ```

4. **Run the Spring Boot application:**
   ```bash
   mvn spring-boot:run
   ```

   The backend server will start on **http://localhost:8080**

5. **Verify backend is running:**
   - Access the H2 console (if using H2): http://localhost:8080/h2-console
   - Check API health: http://localhost:8080/actuator/health (if actuator is configured)

### Frontend Setup (React + Vite)

1. **Navigate to the frontend directory:**
   ```bash
   cd poc/frontend
   ```

2. **Install npm dependencies:**
   ```bash
   npm install
   ```

3. **Configure API endpoint (if needed):**
   - Check the base URL in your API configuration files
   - By default, the frontend expects the backend at `http://localhost:8080`

4. **Run the development server:**
   ```bash
   npm run dev
   ```

   The frontend will start on **http://localhost:5173**

5. **Access the application:**
   - Open your browser and navigate to http://localhost:5173
   - You should see the registration/login page

---

## Running the Complete Application

To run both frontend and backend simultaneously:

1. **Terminal 1 - Start Backend:**
   ```bash
   cd poc/HomeServicePlatform
   mvn spring-boot:run
   ```
   Wait until you see "Started Application" message

2. **Terminal 2 - Start Frontend:**
   ```bash
   cd poc/frontend
   npm run dev
   ```

3. **Access the application at:** http://localhost:5173

---

## Additional Commands

### Backend Commands

**Run tests:**
```bash
cd poc/HomeServicePlatform
mvn test
```

**Build production JAR:**
```bash
mvn clean package
```

**Run JAR file:**
```bash
java -jar target/HomeServicePlatform-0.0.1-SNAPSHOT.jar
```

### Frontend Commands

**Build for production:**
```bash
cd poc/frontend
npm run build
```

**Preview production build:**
```bash
npm run preview
```

**Lint code:**
```bash
npm run lint
```

---

## Project Structure

```
team-24/
├── poc/
│   ├── HomeServicePlatform/          # Spring Boot Backend
│   │   ├── src/
│   │   │   ├── main/
│   │   │   │   ├── java/            # Java source code
│   │   │   │   └── resources/       # Configuration files
│   │   │   └── test/                # Test files
│   │   ├── pom.xml                  # Maven configuration
│   │   └── README.md
│   │
│   └── frontend/                     # React Frontend
│       ├── src/
│       │   ├── pages/               # Page components
│       │   ├── components/          # Reusable components
│       │   └── main.jsx             # Entry point
│       ├── package.json             # npm configuration
│       └── vite.config.js           # Vite configuration
│
└── report/                          # Project documentation
```

---

## Troubleshooting

### Backend Issues

**Port 8080 already in use:**
```bash
# Find and kill the process using port 8080
lsof -ti:8080 | xargs kill -9
```

**Database connection errors:**
- Verify database credentials in `application.properties`
- Ensure PostgreSQL is running (if using external DB)
- Check firewall settings

**Maven build failures:**
```bash
# Clear Maven cache and rebuild
mvn clean install -U
```

### Frontend Issues

**Port 5173 already in use:**
- Vite will automatically try the next available port
- Or manually specify port in `vite.config.js`

**npm install errors:**
```bash
# Clear npm cache and reinstall
rm -rf node_modules package-lock.json
npm cache clean --force
npm install
```

**API connection errors:**
- Verify backend is running on port 8080
- Check CORS configuration in Spring Boot
- Ensure API base URL is correctly configured

---

## Default Credentials

*(To be configured after initial setup)*

**Admin User:**
- Username: `admin`
- Password: `admin123`

**Test Customer:**
- Username: `customer`
- Password: `customer123`

---

## API Documentation

Once the backend is running, API endpoints are available at:
- Base URL: `http://localhost:8080/api`

---

## Contributing

This is a proof of concept for academic purposes. For information about the architecture and design decisions, please refer to the `/report` directory.

---

## License

This project is developed as part of an academic course requirement.
