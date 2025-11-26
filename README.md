# Kotlin Food Marketplace

A production-ready food delivery platform built with **Kotlin (Spring Boot)** and **Android (Jetpack Compose)**.

## Features
- **Backend**: Spring Boot 3, PostgreSQL, JWT Auth, Stripe Integration (Mock), Dockerized.
- **Android**: Jetpack Compose, MVVM, Room, Retrofit, Hilt, Material 3.
- **Infrastructure**: Docker Compose, Prometheus, Grafana.

## Prerequisites
- Docker & Docker Compose
- JDK 17+
- Android Studio Hedgehog+

## Getting Started

### 1. Start Backend & Infrastructure
```bash
cd infra
docker-compose up -d
```
This will start:
- PostgreSQL (Port 5432)
- Prometheus (Port 9090)
- Grafana (Port 3000)

Then run the Spring Boot app:
```bash
cd backend
./gradlew bootRun
```
The API will be available at `http://localhost:8080`.
Swagger UI: `http://localhost:8080/swagger-ui.html`

### 2. Run Android App
1. Open `android/` in Android Studio.
2. Sync Gradle.
3. Create an emulator (API 34 recommended).
4. Run the `app` configuration.

**Note**: The Android app is configured to connect to `http://10.0.2.2:8080` (Android Emulator's localhost alias).

## Architecture

### Backend (Clean Architecture)
- `domain`: Core entities (User, Restaurant, Order).
- `repository`: Data access interfaces (JPA).
- `service`: Business logic.
- `controller`: REST endpoints.
- `security`: JWT filter and config.

### Android (MVVM + Clean)
- `data`: Repositories, API, Room DB.
- `di`: Hilt modules.
- `ui`: Screens (Auth, Home, Restaurant, Cart) and ViewModels.

## Credentials
- **Database**: postgres / password
- **Grafana**: admin / admin

## License
MIT
