Microservices Project — Docker Compose Guide

This project contains multiple Spring Cloud microservices running inside Docker Compose:

Eureka Server (8761)

API Gateway (8080)

User Service (9001)

Order Service (9003)

Inventory Service (9005)

This document explains how to build, start, stop, restart, clean, and test all services.

Build the Project

Build all Docker images:

docker compose build


Or build + start:

docker compose up --build

Start the Project

Start in foreground (logs visible):

docker compose up


Exit with Ctrl + C

Start in background (recommended):

docker compose up -d

Stop the Project

Stop and remove containers:

docker compose down


Only stop containers (keep them for later restart):

docker compose stop


Restart stopped containers:

docker compose start

Restart Everything
docker compose down
docker compose up -d --build

Clean Up (Remove All Containers, Networks, Volumes)
docker compose down -v


Remove images too:

docker compose down -v --rmi local

Test the Services (URLs)

Before testing, start everything:

docker compose up -d --build

Eureka Dashboard

Visit:

http://localhost:8761

API Gateway (8080)

URLs:

http://localhost:8080/

http://localhost:8080/health

http://localhost:8080/api/v1/hello

Test:

curl http://localhost:8080/health

Microservices

User Service
http://localhost:9001/users

Order Service
http://localhost:9003/orders

Inventory Service
http://localhost:9005/inventory

Test:

curl http://localhost:9001/users
curl http://localhost:9003/orders
curl http://localhost:9005/inventory

Health Checks (If Actuator Enabled)
curl http://localhost:9001/actuator/health
curl http://localhost:9003/actuator/health
curl http://localhost:9005/actuator/health

Quick Commands Summary
docker compose up -d --build         # Build + start all services
docker compose down                  # Stop all
docker compose down && docker compose up -d --build  # Restart
curl http://localhost:9001/users     # Test User Service
curl http://localhost:9003/orders    # Test Order Service
curl http://localhost:9005/inventory # Test Inventory Service
curl http://localhost:8080/hello     # Test API Gateway
http://localhost:8761                # Eureka Dashboard

Troubleshooting

Check running containers:

docker compose ps


View logs:

docker compose logs -f eureka-server
docker compose logs -f api-gateway
docker compose logs -f user-service
docker compose logs -f order-service
docker compose logs -f inventory-service


Verify port mapping in docker-compose.yml:

ports:
- "9001:9001"

Done

You can now build, start, stop, restart, clean, and test this entire microservices system using Docker Compose.
Visit Eureka at http://localhost:8761
and use the test URLs above to verify each service.
Runs Eureka, Gateway, User, Order, Inventory services together

# Compile all modules and generate executable Spring Boot JARs
mvn clean package -DskipTests

## Compile all modules and generate executable Spring Boot JARs
docker compose up --build

# Meaning:

# up = start all services

# --build = rebuild Docker images based on your Dockerfiles

# Start in background (detached mode):
docker compose up -d --build

# Stop and remove running containers
docker compose down


# Check if a port is already in use
# lsof -i :9005


mvn clean package -DskipTests && docker compose up --build
