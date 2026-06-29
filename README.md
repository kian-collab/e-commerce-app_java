# 🛒 ShopEase — 3-Tier Java E-Commerce Application

A production-ready, containerized e-commerce web application built with **Spring Boot**, demonstrating clean **3-tier architecture**.

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────────┐
│  TIER 1 — PRESENTATION LAYER                │
│  Thymeleaf HTML Templates + REST API        │
│  CSS/JS  ·  WebController  ·  REST Controllers│
└──────────────────┬──────────────────────────┘
                   │ calls
┌──────────────────▼──────────────────────────┐
│  TIER 2 — BUSINESS LOGIC LAYER              │
│  ProductService · OrderService · UserService│
│  Validation · Transactions · Domain Logic   │
└──────────────────┬──────────────────────────┘
                   │ queries
┌──────────────────▼──────────────────────────┐
│  TIER 3 — DATA ACCESS LAYER                 │
│  JPA Repositories · MySQL / H2 Database     │
│  Entities: Product, Category, Order, User   │
└─────────────────────────────────────────────┘
```

---

## 📁 Project Structure

```
ecommerce-app/
├── src/main/java/com/ecommerce/
│   ├── EcommerceApplication.java      # Entry point
│   ├── model/                         # JPA Entities (Tier 3)
│   │   ├── Product.java
│   │   ├── Category.java
│   │   ├── User.java
│   │   ├── Order.java
│   │   └── OrderItem.java
│   ├── repository/                    # Data Access (Tier 3)
│   │   ├── ProductRepository.java
│   │   ├── CategoryRepository.java
│   │   ├── UserRepository.java
│   │   └── OrderRepository.java
│   ├── service/                       # Business Logic (Tier 2)
│   │   ├── ProductService.java
│   │   ├── OrderService.java
│   │   └── UserService.java
│   └── controller/                    # Presentation (Tier 1)
│       ├── WebController.java         # HTML pages
│       ├── ProductRestController.java # REST API
│       └── OrderRestController.java   # REST API
├── src/main/resources/
│   ├── templates/                     # Thymeleaf HTML
│   │   ├── index.html
│   │   ├── products.html
│   │   ├── product-detail.html
│   │   ├── orders.html
│   │   └── users.html
│   ├── static/
│   │   ├── css/style.css
│   │   └── js/app.js
│   ├── application.properties         # Dev config (H2)
│   ├── application-prod.properties    # Prod config (MySQL)
│   └── data.sql                       # Seed data
├── Dockerfile
├── docker-compose.yml
├── Jenkinsfile
└── pom.xml
```

---

## 🚀 Quick Start

### Option A: Run locally with H2 (Simplest)
```bash
mvn spring-boot:run
# Open: http://localhost:8080
# H2 DB: http://localhost:8080/h2-console
```

### Option B: Run with Docker Compose (MySQL)
```bash
docker-compose up -d
# App:     http://localhost:8080
# DB GUI:  http://localhost:8081
```

### Option C: Build & Run Docker manually
```bash
mvn clean package -DskipTests
docker build -t ecommerce-app .
docker run -p 8080:8080 ecommerce-app
```

---

## 🌐 Available URLs

| URL | Description |
|-----|-------------|
| `http://localhost:8080/` | Home page |
| `http://localhost:8080/products` | Product listing |
| `http://localhost:8080/products/{id}` | Product detail |
| `http://localhost:8080/orders` | Orders page |
| `http://localhost:8080/users` | Users page |
| `http://localhost:8080/api/products` | REST API — products |
| `http://localhost:8080/api/orders` | REST API — orders |
| `http://localhost:8080/h2-console` | H2 DB console (dev only) |
| `http://localhost:8080/health` | Health check (for ECS) |

---

## 🔌 REST API Examples

```bash
# Get all products
curl http://localhost:8080/api/products

# Search products
curl "http://localhost:8080/api/products?search=laptop"

# Get by category
curl "http://localhost:8080/api/products?categoryId=1"

# Get single product
curl http://localhost:8080/api/products/1

# Place an order (user 1, buy product 1 qty 2)
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"userId": 1, "items": {"1": 2}}'

# Update order status
curl -X PATCH "http://localhost:8080/api/orders/1/status?status=SHIPPED"
```

---

## ☁️ AWS Deployment (ECS + ECR)

See the deployment guide artifact for step-by-step instructions.

```bash
# 1. Build and push to ECR
aws ecr get-login-password --region ap-south-1 | \
  docker login --username AWS --password-stdin \
  YOUR_ACCOUNT_ID.dkr.ecr.ap-south-1.amazonaws.com

docker build -t ecommerce-app .
docker tag ecommerce-app:latest \
  YOUR_ACCOUNT_ID.dkr.ecr.ap-south-1.amazonaws.com/ecommerce-app:latest
docker push \
  YOUR_ACCOUNT_ID.dkr.ecr.ap-south-1.amazonaws.com/ecommerce-app:latest

# 2. Deploy to ECS
aws ecs update-service \
  --cluster ecommerce-cluster \
  --service ecommerce-service \
  --force-new-deployment \
  --region ap-south-1
```

---

## 🧪 Run Tests
```bash
mvn test
```

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| Templating | Thymeleaf |
| ORM | Spring Data JPA / Hibernate |
| Database (Dev) | H2 In-Memory |
| Database (Prod) | MySQL 8 |
| Build | Maven |
| Container | Docker |
| Registry | AWS ECR |
| Deployment | AWS ECS Fargate |
| CI/CD | Jenkins |
