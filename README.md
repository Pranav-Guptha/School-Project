# School Project - Code Editor

## Overview
This is a collaborative online code editor for schools, allowing students and teachers to write and execute code in real-time. It features a modern React frontend with a robust Spring Boot backend.

## Features
- **Real-time Code Editing**: Powered by Monaco Editor.
- **Code Execution**: Execute code directly in the browser (supports multiple languages).
- **Authentication**: Secure JWT-based authentication for students and teachers.
- **Notice Board**: Admin-managed notices.
- **Modern UI**: Built with React, TailwindCSS, and Chakra UI/MUI.

## Tech Stack

### Frontend
- **Framework**: React 18 (Vite)
- **Editor**: Monaco Editor (`@monaco-editor/react`)
- **Styling**: TailwindCSS, Styled Components, Chakra UI, Material UI
- **HTTP Client**: Axios
- **State/Routing**: React Router DOM

### Backend
- **Framework**: Spring Boot 3.2.3
- **Language**: Java 17
- **Database**:
    - MySQL (Primary Relational DB)
- **Security**: Spring Security + JWT
- **Build Tool**: Maven

## Prerequisites
Ensure you have the following installed:
- **Node.js**: v18+
- **Java Development Kit (JDK)**: 17
- **MySQL**: Running on port `33062` (or update `application.properties`)
- **MongoDB**: Running on port `27017`

## Setup Instructions

### 1. Clone the Repository
```bash
git clone <repository-url>
cd "School Project"
```

### 2. Backend Setup
Navigate to the backend directory:
```bash
cd backend-java
```

**Configuration**:
Check `src/main/resources/application.properties` to verify database credentials.
Default settings:
- MySQL Port: `33062`
- Database Name: `school_project_db`
- User/Pass: `root` / `password`

**Run the Application**:
```bash
./mvnw spring-boot:run
```
 The backend will start on `http://localhost:8080`.

### 3. Frontend Setup
Navigate to the frontend directory:
```bash
cd frontend
```

**Install Dependencies**:
```bash
npm install
```

**Start Development Server**:
```bash
npm run dev
```
The frontend will start on `http://localhost:5173` (default Vite port).

## Usage
1. Open your browser and navigate to the frontend URL.
2. Register a new account or log in.
3. Use the editor to write and run code.
4. Check the notices section for updates.
