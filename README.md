# Military Logistics & Inventory Management System

A full-stack military logistics and inventory management application with role-based access control, personnel tracking, equipment management, and AI-powered insights.

This repository contains the source code for the backend APIs, the React frontend, and the Docker-based local development setup.

## Repository Notes
- The project is intended to be committed as source code, configuration, and documentation only.
- Generated build output, local editor metadata, and environment files are ignored via the repository's .gitignore file.
- Local Azure helper folders created by VS Code or modernization tooling are not part of the application itself and should not be pushed to Git.

## Features ✨
- **Personnel Management**: Track soldiers with rank, unit, and deployment status
- **Equipment Management**: Manage weapons, grenades, and protective gear per soldier
- **Inventory Tracking**: Track bullets, ammunition quantities, and equipment conditions
- **Dashboard**: Real-time overview of military operations and resources
- **Role-Based Access**: Secure authentication and authorization
- **Responsive UI**: Modern, mobile-friendly interface

## Tech Stack
- **Frontend**: React, Vite, Axios, React Router
- **Backend**: Spring Boot 3.3, Spring Security, Spring Data JPA
- **Database**: PostgreSQL
- **Authentication**: JWT

## Getting Started

### Prerequisites
- Node.js 16+
- Java 17+
- Maven 3.8+
- Docker (for PostgreSQL)

### Installation & Setup

#### 1. Start PostgreSQL
```bash
docker-compose up -d
```

#### 2. Run the Backend
```bash
cd backend
mvn spring-boot:run
```
The backend will:
- Start on `http://localhost:8080`
- Initialize sample soldiers and equipment automatically
- Create required database tables

#### 3. Run the Frontend
```bash
cd frontend
npm install
npm run dev
```
The frontend will start on `http://localhost:3000`

## Usage

### Access the Application
1. Navigate to `http://localhost:3000`
2. Login with credentials:
   - Username: `admin`
   - Password: `admin123`
3. View dashboard with system statistics
4. Navigate to **Personnel & Equipment** to see soldiers and their gear

### API Endpoints

#### Soldiers
- `GET /api/soldiers` - Get all soldiers
- `GET /api/soldiers/{id}` - Get soldier by ID
- `POST /api/soldiers` - Create new soldier

#### Equipment
- `GET /api/equipment/soldier/{soldierId}` - Get all equipment for a soldier
- `GET /api/equipment/weapons/soldier/{soldierId}` - Get weapons
- `GET /api/equipment/grenades/soldier/{soldierId}` - Get grenades
- `GET /api/equipment/vests/soldier/{soldierId}` - Get vests
- `POST /api/equipment/weapons` - Add weapon
- `POST /api/equipment/grenades` - Add grenade
- `POST /api/equipment/vests` - Add vest

## Project Structure
```
.
├── frontend/           # React frontend application
│   ├── src/
│   │   ├── pages/     # Page components
│   │   ├── components/ # Reusable components
│   │   ├── services/   # API services
│   │   └── styles.css  # Global styles
│   ├── package.json
│   └── vite.config.js
├── backend/            # Spring Boot backend
│   ├── src/main/java/com/military/management/
│   │   ├── controller/ # REST controllers
│   │   ├── service/    # Business logic
│   │   ├── repository/ # Data access
│   │   ├── model/      # JPA entities
│   │   └── config/     # Configuration
│   ├── src/test/      # Backend tests
│   ├── pom.xml
│   └── Dockerfile
├── docker-compose.yml  # PostgreSQL container
├── nginx.conf          # Reverse proxy configuration
├── QUICKSTART.md       # Fast-start commands
├── README.md           # Project overview
├── .gitignore          # Ignored generated/local files
└── .dockerignore       # Docker ignore rules (if present in subfolders)
```

## Sample Data
On first run, the system initializes with:
- 3 sample soldiers (Captain, Sergeant, Private)
- Multiple weapons (M4 Carbine, M16, M9 Beretta)
- Various grenades (Fragmentation, Smoke)
- Body armor vests at different protection levels

## Database Schema

### Soldiers Table
- soldier_id (PK)
- name
- rank
- unit
- deployment_status

### Weapons Table
- id (PK)
- soldier_id (FK)
- gun_type
- gun_model
- bullet_count
- caliber
- condition

### Grenades Table
- id (PK)
- soldier_id (FK)
- grenade_type
- grenade_sub_type
- quantity
- fuse
- condition

### Vests Table
- id (PK)
- soldier_id (FK)
- vest_type
- protection_level
- color
- size
- condition

## Configuration

### Database Connection
Edit `backend/src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/military_db
spring.datasource.username=postgres
spring.datasource.password=postgres
```

### Frontend API Base URL
Edit `frontend/src/services/api.js`:
```javascript
const API_BASE_URL = 'http://localhost:8080/api';
```

## Troubleshooting

### Backend won't start
- Ensure PostgreSQL is running: `docker-compose ps`
- Check Java version: `java -version` (should be 17+)
- Clear Maven cache: `mvn clean`

### Frontend build fails
- Delete `node_modules`: `rm -r node_modules`
- Reinstall dependencies: `npm install`
- Clear npm cache: `npm cache clean --force`

### Can't connect to database
- Verify PostgreSQL container is running: `docker-compose logs postgres`
- Check database name matches configuration (military_db)
- Ensure credentials match docker-compose.yml

## Future Enhancements
- [ ] AI Chatbot integration (Gemini/OpenAI)
- [ ] Advanced reporting (PDF/Excel export)
- [ ] Role-based access control (RBAC)
- [ ] Equipment maintenance tracking
- [ ] Deployment analytics
- [ ] Inventory low-stock alerts
- [ ] Audit logging

## License
Military Grade - Classified
