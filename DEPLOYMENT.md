# Deployment Guide

## The Struggles of Single Mothers (TSOSM)

This guide covers deploying the TSOSM platform to production environments.

---

## Prerequisites

- **Server:** Linux (Ubuntu 22.04 LTS recommended)
- **CPU:** 2+ vCPUs
- **RAM:** 4GB+ recommended
- **Storage:** 20GB+ SSD
- **Software:** Docker 24+, Docker Compose v2+

---

## Option 1: Docker Compose (Recommended)

### 1. Clone & Configure

```bash
git clone <repository-url> tsosm
cd tsosm
cp .env.example .env
```

Edit `.env` with production values:

```env
# Database — use strong passwords
DB_ROOT_PASSWORD=<strong-root-password>
DB_NAME=tsosm_db
DB_USER=tsosm_user
DB_PASSWORD=<strong-db-password>

# JWT — use a long, random string (minimum 256 bits)
JWT_SECRET=<generate-with: openssl rand -base64 64>

# Email
MAIL_USERNAME=noreply@yourdomain.com
MAIL_PASSWORD=<app-password>

# File Storage
FILE_UPLOAD_DIR=/var/uploads/tsosm
STORAGE_TYPE=local

# CORS — your production domain
CORS_ORIGINS=https://yourdomain.com

# Spring Profile
SPRING_PROFILES_ACTIVE=prod
```

### 2. Generate JWT Secret

```bash
openssl rand -base64 64
# Copy the output and set as JWT_SECRET in .env
```

### 3. Start Services

```bash
docker-compose up -d
```

### 4. Verify Deployment

```bash
# Check service health
docker-compose ps

# Check logs
docker-compose logs -f backend

# Verify API
curl http://localhost:8080/api/v1/actuator/health
```

### 5. Change Default Admin Password

Login at `https://yourdomain.com/admin/login` with:
- Email: `admin@tsosm.org`
- Password: `Admin@123!`

**Change immediately.** Update via database or create a new admin user.

---

## Option 2: Manual Deployment

### Backend

```bash
cd backend

# Build
mvn clean package -DskipTests

# Run (with environment variables)
java -jar target/tsosm-backend-1.0.0.jar \
  --spring.profiles.active=prod \
  --spring.datasource.url=jdbc:mysql://localhost:3306/tsosm_db \
  --spring.datasource.username=tsosm_user \
  --spring.datasource.password=<password> \
  --app.jwt.secret=<jwt-secret> \
  --app.file.upload-dir=/var/uploads/tsosm
```

### Database Setup

```sql
CREATE DATABASE tsosm_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'tsosm_user'@'%' IDENTIFIED BY '<strong-password>';
GRANT ALL PRIVILEGES ON tsosm_db.* TO 'tsosm_user'@'%';
FLUSH PRIVILEGES;
```

Flyway migrations run automatically on application startup.

### Frontend

```bash
cd frontend

# Install dependencies
npm ci

# Build for production
npm run build

# Serve with nginx
sudo cp -r dist/* /var/www/tsosm/
```

#### Nginx Configuration

```nginx
server {
    listen 80;
    server_name yourdomain.com www.yourdomain.com;

    root /var/www/tsosm;
    index index.html;

    # Gzip
    gzip on;
    gzip_types text/plain text/css application/json application/javascript text/xml;
    gzip_min_length 1000;

    # API reverse proxy
    location /api/ {
        proxy_pass http://localhost:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
        client_max_body_size 50M;
    }

    location /uploads/ {
        proxy_pass http://localhost:8080;
    }

    location / {
        try_files $uri $uri/ /index.html;
    }

    # Cache static assets
    location ~* \.(js|css|png|jpg|jpeg|gif|ico|svg|woff|woff2)$ {
        expires 1y;
        add_header Cache-Control "public, immutable";
    }
}
```

---

## Option 3: Cloud Deployment

### AWS EC2 + RDS

1. **RDS:** Create MySQL 8.0 instance, note endpoint/credentials
2. **EC2:** Launch t3.medium, install Docker
3. **S3 (optional):** Create bucket `tsosm-media`, configure IAM user
4. **Deploy:** Use Docker Compose with RDS endpoint and S3 config

### Environment Variables for Cloud

```env
DB_URL=jdbc:mysql://<rds-endpoint>:3306/tsosm_db
DB_USERNAME=tsosm_user
DB_PASSWORD=<rds-password>
S3_BUCKET=tsosm-media
S3_REGION=us-east-1
S3_ACCESS_KEY=<iam-access-key>
S3_SECRET_KEY=<iam-secret-key>
STORAGE_TYPE=s3
```

---

## SSL/TLS (HTTPS)

### Using Certbot (Let's Encrypt)

```bash
sudo apt install certbot python3-certbot-nginx
sudo certbot --nginx -d yourdomain.com -d www.yourdomain.com
```

### Auto-renewal

```bash
sudo certbot renew --dry-run
```

---

## Monitoring

### Health Check Endpoint

```
GET /api/v1/actuator/health
```

### Docker Container Monitoring

```bash
docker stats tsosm-backend tsosm-frontend tsosm-db
```

### Logs

```bash
# All services
docker-compose logs -f

# Specific service
docker-compose logs -f backend
```

---

## Backup

### Database Backup

```bash
# Docker
docker exec tsosm-db mysqldump -u root -p tsosm_db > backup_$(date +%Y%m%d).sql

# Manual MySQL
mysqldump -u root -p tsosm_db > backup_$(date +%Y%m%d).sql
```

### Uploaded Files Backup

```bash
tar -czf uploads_backup_$(date +%Y%m%d).tar.gz /var/uploads/tsosm/
```

### Automated Backup Cron

```bash
# Run daily at 2 AM
0 2 * * * cd /path/to/tsosm && docker exec tsosm-db mysqldump -u root -p<password> tsosm_db > backups/db_$(date +\%Y\%m\%d).sql
```

---

## Maintenance Mode

Set in database:
```sql
UPDATE website_settings SET setting_value = 'true' WHERE setting_key = 'maintenance_mode';
```

Or via admin panel: `/admin/settings`

---

## Troubleshooting

| Issue | Solution |
|-------|----------|
| Database connection refused | Check MySQL is running: `docker-compose ps mysql` |
| Flyway migration fails | Check migration logs, ensure DB exists |
| 401 Unauthorized | Check JWT token validity, verify CORS config |
| File upload fails | Check directory permissions, max size config |
| Frontend proxy errors | Verify backend URL in nginx.conf / vite.config.js |
| Out of memory | Increase Docker memory limit or add swap |

---

## Security Checklist

- [ ] Change default admin password
- [ ] Set strong JWT secret
- [ ] Use strong database passwords
- [ ] Enable HTTPS with SSL certificate
- [ ] Configure firewall (only ports 80/443 open)
- [ ] Set up regular database backups
- [ ] Update CORS origins to production domain
- [ ] Review file upload size limits
- [ ] Disable Swagger UI in production (optional)
- [ ] Set up monitoring and alerting
