# The Struggles of Single Mothers (TSOSM)

> **Real Stories. Real Strength. Real Hope.**

A modern, professional storytelling and podcast platform dedicated to empowering single mothers worldwide. Share authentic stories, watch inspiring podcast episodes, and join a global community of strength and resilience.

## 🚀 Tech Stack

| Layer | Technology |
|-------|-----------|
| **Frontend** | Vue.js 3, Vue Router, Pinia, Tailwind CSS, Axios |
| **Backend** | Java 21, Spring Boot 3, Spring Security, JWT, Maven |
| **Database** | MySQL 8+ with Flyway Migrations |
| **API Docs** | Swagger / OpenAPI (Springdoc) |
| **Container** | Docker & Docker Compose |

## 📋 Features

### Public Website
- 🏠 **Home Page** — Hero banner, featured stories, latest podcast, community stats
- 📖 **Stories** — Browse, search, filter by category/country, paginated listing
- 📄 **Single Story** — Full story view with image gallery, sharing, related stories
- ⭐ **Success Stories** — Inspiring achievement stories
- 🎙️ **Podcast** — YouTube channel integration with embedded video player
- ✍️ **Share Your Story** — Public submission form with review workflow
- 📧 **Newsletter** — Email subscription system
- 📬 **Contact** — Contact form with admin inbox

### Admin Dashboard (`/admin`)
- 📊 Dashboard with real-time statistics
- 📝 Full story CRUD with publish/unpublish workflow
- 📥 Submission review & approval system
- 🎙️ Podcast episode management
- 🖼️ Media library with upload/delete
- 📢 Advertisement management with click tracking
- 📧 Newsletter subscriber management
- 💬 Contact message inbox
- ⚙️ Website settings management

### Security
- JWT Authentication (access + refresh tokens)
- Role-based access control (Super Admin, Editor, Moderator)
- BCrypt password encryption
- CORS configuration
- File upload validation
- XSS & SQL injection prevention

## 🛠️ Getting Started

### Prerequisites
- Java 21+
- Node.js 20+
- MySQL 8+
- Maven 3.9+
- Docker & Docker Compose (optional)

### Quick Start with Docker

```bash
# Clone and navigate to project
cd the-struggles-of-single-mothers

# Copy and configure environment
cp .env.example .env
# Edit .env with your configuration

# Start all services
docker-compose up -d

# Access the application
# Frontend: http://localhost
# Backend API: http://localhost:8080/api/v1
# Swagger UI: http://localhost:8080/api/v1/swagger-ui.html
```

### Development Setup

#### 1. Database
```sql
CREATE DATABASE tsosm_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

#### 2. Backend
```bash
cd backend
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```
The Flyway migration runs automatically and seeds default data.

#### 3. Frontend
```bash
cd frontend
npm install
npm run dev
```
Frontend runs on http://localhost:3000 and proxies API calls to the backend.

### Default Admin Account
- **Email:** admin@tsosm.org
- **Password:** Admin@123!

> ⚠️ Change the default password immediately after first login.

## 📁 Project Structure

```
the-struggles-of-single-mothers/
├── backend/                    # Spring Boot API
│   ├── src/main/java/com/tsosm/
│   │   ├── config/            # Security, CORS, OpenAPI configs
│   │   ├── controller/        # REST API controllers
│   │   ├── service/           # Business logic services
│   │   ├── repository/        # JPA repositories
│   │   ├── model/             # JPA entities & enums
│   │   ├── dto/               # Request/response DTOs
│   │   ├── security/          # JWT provider, filters
│   │   ├── exception/         # Global exception handler
│   │   └── util/              # Utility classes
│   ├── src/main/resources/
│   │   ├── db/migration/      # Flyway SQL migrations
│   │   └── application.yml    # App configuration
│   └── pom.xml
├── frontend/                   # Vue 3 Application
│   ├── src/
│   │   ├── router/            # Vue Router config
│   │   ├── stores/            # Pinia state stores
│   │   ├── api/               # Axios API modules
│   │   ├── components/        # Reusable components
│   │   ├── views/             # Page components
│   │   └── assets/            # CSS & images
│   └── package.json
├── docker-compose.yml         # Multi-service Docker setup
├── .env.example               # Environment template
└── README.md
```

## 🔌 API Endpoints

### Public Endpoints
| Method | Path | Description |
|--------|------|-------------|
| POST | `/api/v1/auth/login` | User login |
| POST | `/api/v1/auth/register` | User registration |
| POST | `/api/v1/auth/refresh` | Refresh JWT token |
| GET | `/api/v1/public/stories` | List published stories |
| GET | `/api/v1/public/stories/{slug}` | Get story by slug |
| GET | `/api/v1/public/stories/featured` | Featured stories |
| GET | `/api/v1/public/success-stories` | Success stories |
| GET | `/api/v1/public/podcasts` | Podcast episodes |
| GET | `/api/v1/public/podcasts/{slug}` | Single episode |
| GET | `/api/v1/public/podcasts/featured` | Featured episode |
| POST | `/api/v1/public/submissions` | Submit a story |
| POST | `/api/v1/public/contact` | Send contact message |
| POST | `/api/v1/public/newsletter/subscribe` | Subscribe to newsletter |
| GET | `/api/v1/public/dashboard/stats` | Public statistics |

### Admin Endpoints (JWT required)
| Method | Path | Role |
|--------|------|------|
| GET | `/api/v1/admin/dashboard` | ADMIN,EDITOR,MOD |
| CRUD | `/api/v1/admin/stories` | ADMIN,EDITOR |
| PUT | `/api/v1/admin/stories/{id}/publish` | ADMIN,EDITOR |
| PUT | `/api/v1/admin/stories/{id}/unpublish` | ADMIN,EDITOR |
| CRUD | `/api/v1/admin/podcasts` | ADMIN,EDITOR |
| GET/PUT | `/api/v1/admin/submissions` | ADMIN,EDITOR,MOD |
| CRUD | `/api/v1/admin/advertisements` | ADMIN |
| GET | `/api/v1/admin/messages` | ADMIN,EDITOR,MOD |
| GET | `/api/v1/admin/newsletter` | ADMIN |
| POST/DELETE | `/api/v1/admin/media` | ADMIN,EDITOR |
| GET/PUT | `/api/v1/admin/settings` | ADMIN |

Full API documentation available at `/api/v1/swagger-ui.html` when the backend is running.

## 🎨 Brand

| Element | Value |
|---------|-------|
| **Primary Color** | `#6A1B9A` (Deep Purple) |
| **Secondary Color** | `#F9A826` (Warm Amber) |
| **Headings Font** | Poppins |
| **Body Font** | Open Sans |

## 📄 License

Private. All rights reserved.

---

Built with ❤️ for single mothers everywhere.
