# Personal Finance Tracker (Microservices)

A scalable, distributed Personal Finance Management system built with **Java Spring Boot**. 
It features a microservices architecture that separate transaction recording from wallet management, ensuring consistency using **RabbitMQ**.

---

## Architecture
The application is split into independent services to demonstrate **distributed system design principles**:

1.  **Transaction Service (Port 8081):** Handles adding, deleting, and querying expenses/incomes.
2.  **Wallet Service (Port 8082):** Manages user balances. Listens for events to update funds asynchronously.
3.  **RabbitMQ:** Acts as the event bus for asynchronous communication between services.
4.  **PostgreSQL:** Relational database storage (separate DBs for separate services).

---

## 🛠 Setup & Installation

### 1. Prerequisites
* Java 17 or higher
* Docker Desktop (for DB and RabbitMQ)
* Maven

### 2. Infrastructure Setup (Docker)
Use the provided `docker-compose.yml` to start the databases and message broker.

```bash
docker-compose up -d