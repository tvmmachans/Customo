# Customo RoBo - Deployment Guide

## 🚀 Quick Deployment Options

### Option 1: Vercel (Frontend) + Railway/Heroku (Backend) - RECOMMENDED

#### Frontend Deployment to Vercel

1. **Connect Repository**
   ```bash
   # Install Vercel CLI
   npm i -g vercel

   # Login to Vercel
   vercel login

   # Deploy
   vercel --prod
   ```

2. **Environment Variables in Vercel**
   - Go to Vercel Dashboard → Project Settings → Environment Variables
   - Add: `VITE_API_URL=https://your-backend-url.vercel.app/api`

#### Backend Deployment Options

**Railway (Recommended for Spring Boot)**
1. Create Railway account
2. Connect GitHub repository
3. Set environment variables in Railway dashboard
4. Deploy automatically

**Heroku**
1. Create Heroku app
2. Set config vars
3. Deploy JAR file or use git push

### Option 2: Docker Compose (Full Stack)

1. **Environment Setup**
   ```bash
   # Copy environment template
   cp .env.example .env

   # Edit .env with your production values
   nano .env
   ```

2. **Deploy**
   ```bash
   # Build and start all services
   docker-compose -f docker-compose.prod.yml up -d --build

   # Check logs
   docker-compose -f docker-compose.prod.yml logs -f
   ```

3. **Access**
   - Frontend: http://localhost:80
   - Backend API: http://localhost:8080/api
   - Health Check: http://localhost:8080/api/health

### Option 3: Manual Deployment

#### Backend Deployment
```bash
# Build the JAR
cd backend-java
mvn clean package -DskipTests

# Run with environment variables
export SPRING_DATASOURCE_URL="jdbc:postgresql://your-db-host:5432/customo"
export SPRING_DATASOURCE_USERNAME="your_db_user"
export SPRING_DATASOURCE_PASSWORD="your_db_password"
export JWT_SECRET="your-very-long-jwt-secret"
export SPRING_PROFILES_ACTIVE=prod

java -jar target/backend-java-0.0.1-SNAPSHOT.jar
```

#### Frontend Deployment to Vercel
```bash
# Build for production
npm run build

# Deploy to Vercel
vercel --prod
```

## 🔧 Environment Variables

### Required for Production
```env
# Database
SPRING_DATASOURCE_URL=jdbc:postgresql://your-db-host:5432/customo
SPRING_DATASOURCE_USERNAME=your_db_user
SPRING_DATASOURCE_PASSWORD=your_db_password

# JWT Security
JWT_SECRET=your-very-long-random-jwt-secret-key-here

# Stripe (for payments)
STRIPE_API_KEY=sk_live_your_stripe_secret_key

# Redis (for caching)
REDIS_HOST=your-redis-host
REDIS_PORT=6379
```

### Frontend Environment Variables (Vercel)
```env
VITE_API_URL=https://your-backend-domain.com/api
VITE_APP_NAME=Customo RoBo
VITE_APP_VERSION=1.0.0
```

### Optional
```env
# SSL (if using Spring Boot SSL)
SSL_KEYSTORE_PASSWORD=your_keystore_password
SSL_KEY_ALIAS=your_key_alias

# Email
SMTP_HOST=smtp.gmail.com
SMTP_PORT=587
SMTP_USERNAME=your-email@gmail.com
SMTP_PASSWORD=your-app-password
```

## 🗄️ Database Setup

### PostgreSQL Setup
```sql
-- Create database and user
CREATE DATABASE customo;
CREATE USER customo_user WITH PASSWORD 'your_password';
GRANT ALL PRIVILEGES ON DATABASE customo TO customo_user;

-- Flyway will automatically run migrations on startup
```

### Redis Setup (Optional)
```bash
# Using Docker
docker run -d -p 6379:6379 redis:7-alpine

# Or install Redis on your system
```

## 🌐 Production Hosting Platforms

### Vercel (Frontend)
- **Pros**: Fast deployments, global CDN, automatic HTTPS
- **Setup**: Connect repo, set `VITE_API_URL`, deploy
- **Cost**: Free tier available, pay for usage

### Railway (Backend)
- **Pros**: Easy Spring Boot deployment, managed database
- **Setup**: Connect repo, set env vars, auto-deploy
- **Cost**: Generous free tier, pay for usage

### Heroku
- **Pros**: Simple deployment, add-ons marketplace
- **Setup**: Create app, set config vars, deploy JAR
- **Cost**: Free tier available, pay for dynos

### AWS
- **EC2**: Deploy JAR on EC2 instance
- **ECS**: Use Docker containers
- **Elastic Beanstalk**: Deploy JAR directly

### DigitalOcean
- **App Platform**: Connect repo, set env vars
- **Droplet**: Manual deployment with Docker

## 🔒 Security Checklist

- [ ] Change default JWT secret
- [ ] Use strong database passwords
- [ ] Enable HTTPS/SSL
- [ ] Configure CORS properly
- [ ] Set up firewall rules
- [ ] Enable database backups
- [ ] Monitor logs and metrics
- [ ] Keep dependencies updated

## 📊 Monitoring & Health Checks

### Health Endpoints
- `GET /api/health` - Application health
- `GET /api/actuator/health` - Detailed health info

### Logs
```bash
# Docker logs
docker-compose logs -f backend-java

# Vercel logs
vercel logs

# Railway logs
railway logs
```

## 🔄 Updates & Maintenance

### Rolling Updates
```bash
# Update and redeploy
git pull origin main
docker-compose -f docker-compose.prod.yml up -d --build
```

### Database Migrations
- Flyway handles schema migrations automatically
- Review migration files before deployment
- Backup database before major updates

## 🚨 Troubleshooting

### Common Issues

**Database Connection Failed**
- Check database credentials
- Ensure PostgreSQL is running
- Verify network connectivity

**Build Failures**
- Clear Docker cache: `docker system prune -a`
- Check Java version compatibility
- Verify Maven dependencies

**CORS Issues**
- Update CORS configuration in SecurityConfig.java
- Add frontend domain to allowed origins

**Vercel Deployment Issues**
- Check build logs: `vercel logs`
- Verify environment variables
- Ensure dist/ directory is generated

## 📞 Support

For deployment issues:
1. Check platform-specific logs
2. Verify environment variables
3. Test locally first
4. Check GitHub Issues for similar problems

---

**Ready for production! 🚀**
