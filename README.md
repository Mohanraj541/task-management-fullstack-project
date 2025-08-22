# Task Management System (Spring Boot + React + SQL)

## Quick Start
### Backend
```bash
cd task-management-backend
mvn spring-boot:run
```

### Frontend
```bash
cd task-management-frontend
npm install
npm run dev
```

Open `http://localhost:5173`

## Switch DB to MySQL
- Edit `task-management-backend/src/main/resources/application.properties`
- Uncomment MySQL settings and set credentials
- Create DB `taskdb`
- Restart backend
