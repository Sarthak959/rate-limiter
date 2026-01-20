# 🚦 Redis API Rate Limiter using Spring Boot

A **distributed API Rate Limiter** built using **Spring Boot** and **Redis** to control excessive API requests.
This project demonstrates how to implement **production-ready rate limiting** for backend services running in a **distributed / microservices environment**.

---

## 📌 Problem Statement

In real-world backend systems, APIs can be:

* Overused or abused by clients
* Overloaded by excessive requests
* Vulnerable to denial-of-service–like scenarios

To protect backend services, we need a **centralized, fast, and scalable rate-limiting mechanism** that works across multiple application instances.

---

## 🎯 What This Project Achieves

* Limits API requests per client (IP-based)
* Prevents API abuse and system overload
* Works correctly in **distributed deployments**
* Uses **Redis atomic operations** for correctness and performance
* Returns proper HTTP status codes (`429 Too Many Requests`)

---

## 🧠 Rate Limiting Theory

### What is API Rate Limiting?

API Rate Limiting restricts the number of requests a client can make to an API within a specific time window.

**Example:**

```
A client can make up to 5 requests per 60 seconds.
After the limit is reached, all additional requests return HTTP 429.
```

---

## 🧮 Rate Limiting Algorithm

### Algorithm Used: **Fixed Window Counter**

* Each client is allowed **N requests per time window**
* Redis stores a counter for each client
* Counter automatically expires using TTL
* When the counter exceeds the limit, requests are blocked

### Why Redis?

* In-memory → extremely fast
* Atomic operations (`INCR`) → thread-safe
* Centralized → works across multiple app instances

---

## 🏗️ High-Level Architecture

```
Client
   |
   v
Spring Boot Filter (RateLimitFilter)
   |
   v
Redis (INCR + TTL)
   |
   v
Spring Boot Controller (RedisRateLimiterController)
```

---

## 🛠️ Tech Stack

| Layer        | Technology        |
| ------------ | ----------------- |
| Language     | Java 17           |
| Framework    | Spring Boot 3     |
| Cache        | Redis             |
| Redis Client | Spring Data Redis |
| Build Tool   | Maven             |
| Container    | Docker            |

---

## 📂 Project Structure

```
src/main/java/com/example/rate_limiter
├── config
│   └── RedisConfig.java
├── filter
│   └── RateLimitFilter.java
├── service
│   └── RateLimiterService.java
├── controllers
│   └── RedisRateLimiterController.java
└── RateLimiterApplication.java
```

---

## ⚙️ Configuration

### `application.yml`

```yaml
spring:
  redis:
    host: localhost
    port: 6379

server:
  port: 8090
```

---

## 🚀 How to Run the Project

### 1️⃣ Start Redis using Docker

```bash
docker run -d --name redis-rate-limit -p 6379:6379 redis
```

### 2️⃣ Run Spring Boot Application

```bash
mvn spring-boot:run
```

Application runs on:

```
http://localhost:8090
```

---

## 🔍 API Endpoint

### Test Endpoint

```
GET /api/test
```

### Successful Response

```text
API call successful
```

### Rate Limited Response

```text
HTTP/1.1 429 Too Many Requests
Too many requests. Try again later.
```

---

## 🧪 Testing with curl

### Single Request

```bash
curl -i http://localhost:8090/api/test
```

### Trigger Rate Limiting

```bash
for i in {1..10}; do curl -i http://localhost:8090/api/test; done
```

---

## 🔐 Redis Key Design

```
rate_limit:{client_ip}
```

### Example

```
rate_limit:127.0.0.1 → 5
TTL → 60 seconds
```

---

## 🧩 Key Features

* ✅ Distributed rate limiting using Redis
* ✅ Thread-safe atomic operations
* ✅ Centralized cache for multi-instance deployments
* ✅ Servlet filter-based interception
* ✅ Easy to extend for user-based or JWT-based limits
* ✅ Clean, modular Spring Boot design

---

## 📈 Future Enhancements

* Sliding Window rate limiting algorithm
* JWT-based user rate limiting
* Per-API endpoint limits
* Redis Lua scripting for better atomicity
* Spring Cloud Gateway integration
* Metrics & monitoring (Prometheus / Grafana)

---

## 🧠 Interview Explanation (Short)

> “I implemented a distributed API rate limiter using Spring Boot and Redis.
> Redis is used for atomic increments and centralized state, ensuring correct behavior across multiple instances.
> A fixed window algorithm with TTL enforces request limits and protects backend services from abuse.”

---

## 👨‍💻 Author

**Sarthak Kulkarni**
Java Backend Developer | Spring Boot | Microservices | Redis | AWS
📧 Email: [ksarthak697@gmail.com](mailto:ksarthak697@gmail.com)
📱 Mobile: +91 73788 49039
💼 LinkedIn: www.linkedin.com/in/sarthak-kulkarni-5848101b9

---

## ⭐ Support

If you find this project useful:

* Give it a ⭐ on GitHub
* Fork it
* Use it as a base for your own backend projects
