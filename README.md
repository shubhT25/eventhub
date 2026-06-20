# EventHub

A distributed event ticketing and live auction platform, built as a hands-on microservices project.

> **Status:** In development. Building incrementally, one service at a time.
> See [`DESIGN.md`](./DESIGN.md) for the full architecture, database schemas, and API contracts.

---

## What it does

EventHub lets organizers publish events with seat maps, lets users book and pay for seats (with automatic seat-locking to prevent double-booking), and runs live auctions where users bid in real time. Payments run through Stripe and Razorpay in test mode. Services communicate synchronously via OpenFeign and asynchronously via Kafka.

## Tech stack

**Backend:** Spring Boot · Spring Cloud Gateway · Eureka · OpenFeign · JPA / Hibernate · Apache Kafka · Keycloak · JWT · WebSockets · Stripe · Razorpay · MySQL · JUnit / Mockito

**Frontend:** React · Redux Toolkit · Tailwind CSS · Axios (with interceptors) · React Testing Library

**DevOps:** Docker · Docker Compose · AWS

## Architecture

8 services, each owning its own MySQL database (database-per-service):

| Service | Port | Responsibility |
|---|---|---|
| Eureka Server | 8761 | Service registry |
| API Gateway | 8080 | Routing, JWT validation, rate limiting |
| User Service | 8081 | Profiles, roles |
| Event Service | 8082 | Events, venues, seats |
| Booking Service | 8083 | Bookings, seat holds |
| Payment Service | 8084 | Stripe / Razorpay payments |
| Auction Service | 8085 | Live auctions, WebSockets |
| Notification Service | 8086 | Notifications (Kafka consumer) |

Supporting infrastructure: Keycloak (auth, port 8180), Kafka (port 9092).

## Running locally

> Full `docker-compose` setup is added once all services are built (project Step 12).
> For now, services are run individually during development.

```bash
# Each service is a standalone Spring Boot app
cd <service-name>
./mvnw spring-boot:run
```

## Setup

1. Copy `.env.example` to `.env` and fill in your own values (Stripe/Razorpay test keys, DB passwords).
2. The `.env` file is gitignored — never commit real secrets.

## Build roadmap

This project is built in phases:

1. Eureka + Gateway foundation
2. User & Event services + OpenFeign
3. Security (Keycloak + JWT)
4. React frontend foundation
5. Booking + seat-locking concurrency
6. Kafka + Notification service
7. Payments (Stripe + Razorpay) + Saga pattern
8. Live auctions + WebSockets
9. Testing (JUnit, Mockito, React Testing Library)
10. Docker + Docker Compose
11. AWS deployment

---

Built as a learning project to practice production-style microservices architecture.
