# Quick Start Guide

## Prerequisites
Make sure you have installed:
- Docker & Docker Compose
- Node.js (v16 or higher)
- Java JDK 17+
- Maven 3.8+

## Installation & Running (5 minutes)

### Step 1: Start Database
```bash
docker-compose up -d
```
This starts PostgreSQL on port 5432. You can verify it's running:
```bash
docker-compose ps
```

### Step 2: Start Backend (Terminal 1)
```bash
cd backend
mvn spring-boot:run
```
Wait for the message: ✓ Sample military personnel and equipment initialized successfully!
Backend runs on: http://localhost:8080

### Step 3: Start Frontend (Terminal 2)
```bash
cd frontend
npm install
npm run dev
```
Frontend runs on: http://localhost:3000

## Login
- **URL**: http://localhost:3000
- **Username**: admin
- **Password**: admin123

## Features to Explore

### 1. View Dashboard
- See system statistics
- View officer headcount
- Access mission control chatbot

### 2. View Personnel & Equipment
- Click "Personnel & Equipment" in navigation
- Select a soldier from the list
- View all equipment:
  - **Weapons**: Guns, bullets, caliber
  - **Grenades**: Types, quantities, fuse times
  - **Vests**: Protection level, size, condition

## Sample Data
The system comes pre-loaded with:
- **3 Soldiers**: Captain James Miller, Sergeant Sarah Johnson, Private David Lee
- **Multiple Weapons**: M4 Carbine, M16A4, M9 Beretta
- **Grenades**: Fragmentation (M67), Smoke grenades
- **Vests**: Body armor with different protection levels

## API Endpoints

### Get all soldiers
```bash
curl http://localhost:8080/api/soldiers
```

### Get soldier with equipment
```bash
curl http://localhost:8080/api/equipment/soldier/1
```

### Add new weapon
```bash
curl -X POST http://localhost:8080/api/equipment/weapons \
  -H "Content-Type: application/json" \
  -d '{
    "soldier": {"id": 1},
    "gunType": "Rifle",
    "gunModel": "M4 Carbine",
    "bulletCount": 300,
    "caliber": "5.56mm"
  }'
```

## Troubleshooting

### Backend fails to start
```bash
# Check if port 8080 is in use
lsof -i :8080

# Check if PostgreSQL is running
docker-compose logs postgres

# Check Java version (must be 17+)
java -version
```

### Frontend fails to build
```bash
# Clear cache and reinstall
rm -rf node_modules package-lock.json
npm install
npm run build
```

### Can't connect to database
```bash
# Check PostgreSQL container
docker-compose ps

# View logs
docker-compose logs postgres

# Restart containers
docker-compose restart
```

## Next Steps
- [ ] Add more soldiers and equipment
- [ ] Create new REST endpoints for additional operations
- [ ] Implement role-based access control (RBAC)
- [ ] Add equipment maintenance tracking
- [ ] Integrate AI chatbot (Gemini/OpenAI)
- [ ] Build reporting (PDF/Excel export)
