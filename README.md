<p align="center">
    <img width="120" height="120" alt="SERVER" src="https://github.com/user-attachments/assets/9229bd27-7936-4cb4-ae5d-ea15e1040561" />
</p>

<h1 align="center">CrudFeed Server</h1>

<p align="center">
  Request dispatcher and orchestrator for CrudFeed ecosystem.<br>
  Handles all client connections and routes to Logic services.
</p>

<br>

<p align="center">
  <a href="https://github.com/CrudFeed/CrudFeed-LOGIC"><img src="https://img.shields.io/badge/Dependency-CrudFeed_Logic-brightgreen?style=for-the-badge&logo=git&logoColor=white" alt="Logic Version">
  <a href="https://github.com/CrudFeed/CrudFeed-PROTOCOL"><img src="https://img.shields.io/badge/Dependency-CrudFeed_Protocol-brightgreen?style=for-the-badge&logo=git&logoColor=white" alt="Logic Version">
  <img src="https://img.shields.io/badge/Version-2.0-blue?style=for-the-badge&logo=git&logoColor=white" alt="Server Version">
</p>

<br>

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white" alt="Spring Boot">
  <img src="https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white" alt="Maven">
  <img src="https://img.shields.io/badge/IntelliJ_IDEA-000000?style=flat-square&logo=intellijidea&logoColor=white" alt="IntelliJ IDEA">
  <img src="https://img.shields.io/badge/Linux-FCC624?style=flat-square&logo=linux&logoColor=black" alt="Linux">
</p>

---

## 🔌 What It Does

The Server is a stateless request dispatcher:

- **Spring Boot Server** — Exposes server endpoints and delegates business operations to `logic` (backed by `data`, without exposing `data` to `server`)
- **Command Parsing** — Deserializes incoming requests and payloads into `protocol` DTOs
- **Service Routing** — Routes requests to `logic` services (`Auth`, `Message`, `Mod`, `Post`, `User`)
- **Response Mapping** — Maps `logic` results and `protocol` DTOs into client-ready responses
- **Connection & Session Handling** — Manages client connections, sessions, and clean disconnects

---

## 🏗️ Architecture

```
              ┌────────┐
              │ Client │
              └───┬────┘
                  │
                  ▼
              ┌────────┐
              │ Server │
              └───┬────┘
                  │
                  ▼
            ┌─────────────┐
            │ Controllers │
            └──────┬──────┘
                   │
                   ▼
             ┌───────────┐
             │   Logic   │
             └─────┬─────┘
                   │
                   ▼
             ┌───────────┐
             │   Data    │
             └─────┬─────┘
                   │
          ┌────────┴────────┐
          ▼                 ▼
   ┌────────────┐    ┌──────────┐
   │ PostgreSQL │    │ Response │
   └────────────┘    └────┬─────┘
                          │
                          ▼
                     ┌────────┐
                     │ Client │
                     └────────┘

```

No business logic here — just orchestration and formatting.

---

## 📦 Getting Started

### Prerequisites

- Java 26+
- Maven 3.9+
- CrudFeed <a href="https://github.com/CrudFeed/CrudFeed-LOGIC">Logic</a> library
- CrudFeed <a href="https://github.com/CrudFeed/CrudFeed-PROTOCOL">Protocol</a> library
- PostgreSQL running with CrudFeed database configured

### Build

```bash
git clone https://github.com/CrudFeed/CrudFeed-Server.git
cd CrudFeed-Server
mvn clean install
```

Run the server:

```bash
java -jar target/"name_of_java_jar_file".jar
```

---

## 📂 Module Structure

```
src/main/java/org/crudfeed/server/
├── config/
│   └── StartupBanner.java           ← Startup banner configuration
├── controller/
│   ├── HealthController.java        ← Health check endpoints
│   ├── MessageController.java       ← Message endpoints
│   ├── ModController.java           ← Moderation endpoints
│   ├── PostController.java          ← Post endpoints
│   └── UserController.java          ← User endpoints
├── security/
│   └── TokenStore.java              ← Token storage
└── CrudFeedServer.java              ← Main entry point

```

---

## 💡 Design Principles

- **Single Responsibility** — Spring handles routing, Mappers shape responses, and logic (backed by data) owns domain logic and persistence without exposing data to server
- **Layer Isolation** — Server remains isolated from data storage details and exchanges DTOs/payloads across boundaries

---

## 🚧 Status

Active development.

---

## 📄 License

This project is licensed under the GNU Affero General Public License v3.0 — see the [LICENSE](LICENSE) file for details.
