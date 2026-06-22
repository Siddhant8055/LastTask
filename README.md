# 📝 Chronicle: A Full-Stack Modern Blog Platform

Chronicle is a modern, lightweight, full-stack blogging platform. It combines a robust **Spring Boot** backend with a dynamic **React + Vite** frontend. The platform provides secure user authentication, interactive commenting, and a smooth user interface, making it perfect for blogging and sharing thoughts.

---

## 🚀 Features

- **🔐 Secure Authentication**: User registration and login powered by **Spring Security** with **BCrypt** password encoding.
- **✍️ Blog Post Management**: Complete CRUD operations for blog posts (Create, Read, Update, Delete) with author-based permission controls.
- **💬 Interactive Comments**: Engaging commenting system on individual posts.
- **🎨 Modern Frontend**: Clean, responsive, and interactive user interface built with **React** and styled with modern CSS.
- **📂 Dual-Mode Presentation**: Backend supports both server-rendered **Thymeleaf** templates and JSON-based **REST APIs** consumed by the React app.
- **⚡ In-Memory DB**: Fast setup with an integrated **H2 database** (in-memory) for immediate local development.

---

## 🛠️ Tech Stack

### Backend
- **Framework:** Spring Boot `3.1.4` (Java 17)
- **Security:** Spring Security
- **Database:** H2 Database (In-Memory)
- **ORM:** Spring Data JPA (Hibernate)
- **Templating:** Thymeleaf
- **Build Tool:** Maven

### Frontend
- **Library:** React `18.2.0`
- **Build Tool:** Vite `5.0.0`
- **Routing:** React Router DOM `6.14.1`
- **Styling:** Vanilla CSS (Modern, Responsive grid/flexbox)

---

## 📂 Project Structure

```text
ForthTask/
├── .github/                  # GitHub workflow and CI configs
├── frontend/                 # React frontend application
│   ├── src/
│   │   ├── components/       # Shared UI components (e.g. PostList)
│   │   ├── pages/            # View pages (e.g. PostForm, PostView)
│   │   ├── App.jsx           # Main App shell & routing
│   │   ├── main.jsx          # Entry point
│   │   └── styles.css        # Premium styling system
│   ├── package.json          # Node dependencies & scripts
│   └── vite.config.js        # Vite configurations
├── src/                      # Spring Boot backend application
│   └── main/
│       ├── java/com/example/blog/
│       │   ├── config/       # Security & CORS settings
│       │   ├── controller/   # API & View controllers
│       │   ├── model/        # JPA Entities (Post, Comment, User)
│       │   ├── repository/   # Spring Data JPA repositories
│       │   └── service/      # Business logic & User details
│       └── resources/        # Configuration properties & Thymeleaf templates
├── pom.xml                   # Maven dependencies & build configurations
└── README.md                 # Project documentation
```

---

## ⚡ Quick Start & Installation

To run this application locally, you will need to start both the Spring Boot backend server and the React/Vite development server.

### Prerequisites
- **Java Development Kit (JDK) 17** or higher
- **Node.js** (v16.x or higher) & **npm**
- **Maven** (configured in your environment variable PATH, or use `mvnw` wrapper if available)

### Step 1: Run the Backend Server

1. Open your terminal at the project root directory.
2. Build and run the Spring Boot application using Maven:
   ```bash
   mvn spring-boot:run
   ```
3. The backend server will start on port `8081`.
4. You can access the:
   - Thymeleaf web interface: [http://localhost:8081/](http://localhost:8081/)
   - H2 Database Console: [http://localhost:8081/h2-console](http://localhost:8081/h2-console)
     - **JDBC URL:** `jdbc:h2:mem:blog`
     - **Username:** `sa`
     - **Password:** *(leave blank)*

### Step 2: Run the Frontend Server

1. Open a new terminal and navigate to the frontend directory:
   ```bash
   cd frontend
   ```
2. Install the frontend dependencies:
   ```bash
   npm install
   ```
3. Start the Vite development server:
   ```bash
   npm run dev
   ```
4. Open your browser and navigate to the React web application: [http://localhost:5173/](http://localhost:5173/)

---

## 🔌 API Documentation

Chronicle provides RESTful endpoints consumed by the React frontend:

| HTTP Method | Endpoint | Description | Authentication |
| :--- | :--- | :--- | :--- |
| **GET** | `/api/posts` | Retrieve all blog posts | Public |
| **GET** | `/api/posts/{id}` | Retrieve a specific blog post by ID | Public |
| **POST** | `/api/posts` | Create a new blog post | Required |
| **PUT** | `/api/posts/{id}` | Update an existing blog post | Required (Author Only) |
| **POST** | `/api/posts/{id}/comments` | Add a comment to a blog post | Public (Anonymous or Logged User) |
| **POST** | `/api/register` | Register a new user | Public |

---

## 🔒 Security Configuration

The backend is configured to secure edit and creation routes while keeping the API endpoints accessible for public read:
- **CORS** is configured to allow requests from standard local development hosts: `http://localhost:3000` and `http://localhost:5173`.
- Passwords are encrypted using **BCrypt** before database storage.
