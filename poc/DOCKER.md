# Docker Setup Guide - Home Service Platform

This guide provides comprehensive instructions for running the Home Service Platform using Docker for local development.

## Table of Contents

1. [Prerequisites](#prerequisites)
2. [Quick Start](#quick-start)
3. [Architecture Overview](#architecture-overview)
4. [Configuration](#configuration)
5. [Service Details](#service-details)
6. [Development Workflow](#development-workflow)
7. [Troubleshooting](#troubleshooting)
8. [Advanced Usage](#advanced-usage)

---

## Prerequisites

Before starting, ensure you have the following installed:

- **Docker Desktop** (v20.10 or higher)
  - Download: https://www.docker.com/products/docker-desktop
  - Includes Docker Engine and Docker Compose
- **Git** (for cloning the repository)
- **At least 4GB RAM** allocated to Docker
- **10GB free disk space** for images and volumes

### Verify Installation

```bash
docker --version
# Expected: Docker version 20.10.x or higher

docker-compose --version
# Expected: Docker Compose version 2.x or higher
```

---

## Quick Start

### 1. Clone and Navigate

```bash
cd /path/to/team-24-new/poc
```

### 2. Configure Environment

```bash
# Copy the environment template
cp .env.example .env

# Edit .env with your configuration (optional for default setup)
nano .env
```

### 3. Start All Services

```bash
# Build and start all containers
docker-compose up -d

# View logs
docker-compose logs -f
```

### 4. Access the Application

- **Frontend (React):** http://localhost:5173
- **Backend API:** http://localhost:8080
- **Kafka:** localhost:9092
- **Zookeeper:** localhost:2181

### 5. Stop Services

```bash
# Stop all containers
docker-compose down

# Stop and remove volumes (clears data)
docker-compose down -v
```

---

## Architecture Overview

The Docker setup includes four main services:

```
┌─────────────────────────────────────────────────────┐
│                  Docker Network                     │
│                 (homeservice-network)               │
│                                                     │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐         │
│  │ Frontend │  │ Backend  │  │  Kafka   │         │
│  │  (Vite)  │◄─┤ (Spring) │◄─┤(Confluent)        │
│  │   5173   │  │   8080   │  │   9092   │         │
│  └──────────┘  └──────────┘  └────┬─────┘         │
│                                    │               │
│                               ┌────▼─────┐         │
│                               │Zookeeper │         │
│                               │   2181   │         │
│                               └──────────┘         │
└─────────────────────────────────────────────────────┘
        │                │
        ▼                ▼
   Supabase          Hot Reload
  PostgreSQL        (Dev Mode)
```

### Services

1. **Frontend** - React 19 + Vite development server
2. **Backend** - Spring Boot 3.5.5 application
3. **Kafka** - Event streaming for async bookings
4. **Zookeeper** - Kafka coordination service

---

## Configuration

### Environment Variables

Edit the `.env` file to configure the application:

#### Database Configuration

```env
# Supabase PostgreSQL (default)
SPRING_DATASOURCE_URL=jdbc:postgresql://aws-1-eu-west-2.pooler.supabase.com:5432/postgres?user=...
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=your_password
```

#### Kafka Configuration

```env
# Enable async booking mode
USE_KAFKA=false  # Set to 'true' to enable Kafka-based async processing
```

#### Security

```env
# JWT Secret (CHANGE IN PRODUCTION!)
JWT_SECRET=your_secure_random_key_here
```

### Docker Compose Configuration

The `docker-compose.yml` file defines:
- Service dependencies (startup order)
- Port mappings
- Volume mounts (hot reload)
- Network configuration
- Health checks

---

## Service Details

### Frontend Service

**Technology:** React 19 + Vite
**Port:** 5173
**Hot Reload:** ✅ Enabled

**Mounted Volumes:**
```
- ./frontend/src → /app/src
- ./frontend/public → /app/public
- ./frontend/index.html → /app/index.html
- ./frontend/vite.config.js → /app/vite.config.js
```

**Development Features:**
- Instant hot module replacement (HMR)
- Changes to `.jsx`, `.css` files reflect immediately
- No container restart needed

### Backend Service

**Technology:** Spring Boot 3.5.5 (Java 21)
**Ports:**
- 8080 (Application)
- 5005 (Remote Debug)

**Hot Reload:** ✅ Enabled via Spring DevTools

**Mounted Volumes:**
```
- ./HomeServicePlatform/src → /app/src
- maven-cache → /root/.m2 (dependency cache)
```

**Development Features:**
- Automatic restart on `.java` file changes
- Remote debugging support (attach IDE to port 5005)
- Maven dependency caching

### Kafka Service

**Technology:** Confluent Platform
**Port:** 9092
**Purpose:** Asynchronous booking event processing

**Topics:**
- `booking-create` - New booking events
- `booking-update` - Booking modification events
- `booking-cancel` - Booking cancellation events

### Zookeeper Service

**Port:** 2181
**Purpose:** Kafka cluster coordination

---

## Development Workflow

### Starting Development

1. **Start all services:**
   ```bash
   docker-compose up -d
   ```

2. **Verify services are running:**
   ```bash
   docker-compose ps
   ```

3. **Watch logs:**
   ```bash
   # All services
   docker-compose logs -f

   # Specific service
   docker-compose logs -f backend
   docker-compose logs -f frontend
   ```

### Making Code Changes

#### Frontend Changes

1. Edit files in `poc/frontend/src/`
2. Save the file
3. Browser automatically reloads (HMR)

**Example:**
```bash
# Edit a component
nano frontend/src/pages/Home.jsx

# Changes appear instantly in browser at http://localhost:5173
```

#### Backend Changes

1. Edit files in `poc/HomeServicePlatform/src/`
2. Save the file
3. Spring DevTools restarts application (5-10 seconds)

**Example:**
```bash
# Edit a controller
nano HomeServicePlatform/src/main/java/com/group24/controller/BookingController.java

# Watch logs for restart
docker-compose logs -f backend
# Look for: "Application restarted in X seconds"
```

### Testing Kafka Integration

#### Enable Kafka Mode

1. Edit `.env`:
   ```env
   USE_KAFKA=true
   ```

2. Restart backend:
   ```bash
   docker-compose restart backend
   ```

3. Create a booking and monitor Kafka:
   ```bash
   # Watch backend logs for Kafka messages
   docker-compose logs -f backend | grep "kafka"
   ```

#### Verify Kafka Topics

```bash
# List topics
docker exec -it homeservice-kafka kafka-topics \
  --bootstrap-server localhost:9092 --list

# Consume booking events
docker exec -it homeservice-kafka kafka-console-consumer \
  --bootstrap-server localhost:9092 \
  --topic booking-create \
  --from-beginning
```

### Debugging

#### Remote Debug Backend (IntelliJ IDEA)

1. **Create Remote JVM Debug Configuration:**
   - Run → Edit Configurations
   - Add New Configuration → Remote JVM Debug
   - Host: `localhost`
   - Port: `5005`

2. **Start Debugging:**
   - Set breakpoints in code
   - Click Debug button
   - Make API requests

#### Remote Debug Backend (VS Code)

1. **Create `.vscode/launch.json`:**
   ```json
   {
     "version": "0.2.0",
     "configurations": [
       {
         "type": "java",
         "name": "Debug Backend",
         "request": "attach",
         "hostName": "localhost",
         "port": 5005
       }
     ]
   }
   ```

2. **Start debugging:** Press F5

### Database Management

#### Access PostgreSQL (Supabase)

Use the Supabase dashboard or a PostgreSQL client:

```bash
psql "postgresql://postgres:your_password@aws-1-eu-west-2.pooler.supabase.com:5432/postgres"
```

#### View Database Schema

```bash
# Execute SQL in backend container
docker exec -it homeservice-backend bash -c \
  'psql "$SPRING_DATASOURCE_URL" -c "\dt"'
```

---

## Troubleshooting

### Common Issues

#### 1. Port Already in Use

**Error:** `Bind for 0.0.0.0:8080 failed: port is already allocated`

**Solution:**
```bash
# Find process using the port
lsof -ti:8080 | xargs kill -9  # macOS/Linux
netstat -ano | findstr :8080   # Windows

# Or change port in docker-compose.yml
ports:
  - "8081:8080"  # Use 8081 instead
```

#### 2. Database Connection Failed

**Error:** `Connection refused` or `Unknown database`

**Solution:**
```bash
# Verify .env database credentials
cat .env | grep DATASOURCE

# Test connection manually
docker exec -it homeservice-backend curl -f http://localhost:8080/actuator/health
```

#### 3. Hot Reload Not Working

**Frontend:**
```bash
# Ensure volumes are mounted
docker-compose down -v
docker-compose up -d --force-recreate frontend
```

**Backend:**
```bash
# Check Spring DevTools is active
docker-compose logs backend | grep "DevTools"

# Rebuild if needed
docker-compose up -d --build backend
```

#### 4. Kafka Connection Issues

**Error:** `Failed to connect to Kafka broker`

**Solution:**
```bash
# Verify Kafka is healthy
docker-compose ps kafka

# Check Kafka logs
docker-compose logs kafka

# Restart Kafka stack
docker-compose restart zookeeper kafka backend
```

#### 5. Out of Memory

**Error:** `Cannot allocate memory` or `Java heap space`

**Solution:**
```bash
# Increase Docker memory allocation
# Docker Desktop → Settings → Resources → Memory → 6GB

# Or reduce Maven heap in Dockerfile
CMD ["mvn", "spring-boot:run", "-Dspring-boot.run.jvmArguments='-Xmx512m'"]
```

### View Service Health

```bash
# Check all containers
docker-compose ps

# Check specific service logs
docker-compose logs --tail=50 backend

# Execute shell in container
docker exec -it homeservice-backend bash
```

### Reset Everything

```bash
# Stop all containers
docker-compose down

# Remove all volumes (CAUTION: deletes Kafka data)
docker-compose down -v

# Remove all images (forces rebuild)
docker-compose down --rmi all

# Rebuild from scratch
docker-compose build --no-cache
docker-compose up -d
```

---

## Advanced Usage

### Running Individual Services

```bash
# Start only backend and dependencies
docker-compose up -d zookeeper kafka backend

# Start only frontend
docker-compose up -d frontend
```

### Viewing Resource Usage

```bash
# Real-time stats
docker stats

# Disk usage
docker system df
```

### Backup Kafka Data

```bash
# Backup Kafka volume
docker run --rm -v poc_kafka-data:/data -v $(pwd):/backup \
  alpine tar czf /backup/kafka-backup.tar.gz /data
```

### Production Build (Not Development)

For production deployment, create `docker-compose.prod.yml`:
```yaml
services:
  backend:
    build:
      context: ./HomeServicePlatform
      target: production
    environment:
      SPRING_PROFILES_ACTIVE: prod
```

---

## Commands Reference

### Docker Compose Commands

```bash
# Build images
docker-compose build

# Start services (detached)
docker-compose up -d

# Stop services
docker-compose stop

# Remove containers
docker-compose down

# View logs
docker-compose logs -f [service-name]

# Restart service
docker-compose restart [service-name]

# Rebuild and restart
docker-compose up -d --build [service-name]

# View running containers
docker-compose ps

# Execute command in container
docker-compose exec [service-name] [command]
```

### Docker Commands

```bash
# List all containers
docker ps -a

# Remove stopped containers
docker container prune

# Remove unused images
docker image prune

# Remove unused volumes
docker volume prune

# View logs
docker logs -f [container-name]

# Execute shell
docker exec -it [container-name] bash
```

---

## Next Steps

- **Testing:** Run unit tests inside containers
  ```bash
  docker-compose exec backend mvn test
  docker-compose exec frontend npm test
  ```

- **CI/CD Integration:** Use docker-compose in GitLab CI pipelines

- **Production Deployment:** Create Kubernetes manifests based on Docker setup

---

## Support

For issues or questions:
1. Check logs: `docker-compose logs -f`
2. Review this documentation
3. Consult project README: `../README.md`
4. Contact Team 24 developers

**Last Updated:** 2025-10-23
**Maintained By:** Team 24
**Docker Compose Version:** 3.8
