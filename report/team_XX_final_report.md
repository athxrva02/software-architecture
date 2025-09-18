# Architectural Implications

The selected architecture and technology stack directly address the platform’s business goals, quality attributes, and usage scenarios. The following implications outline how these decisions shape the design and operation of the system.

---

## 1. Service Decomposition & Boundaries
- **Technology:** Spring Boot 3.5 with Java 21 LTS, Supabase (per-service schema)
- **Implication:**  
  Each service (User, Provider, Booking, Payments, Reviews, Notifications, Search) has its own **codebase** and **database schema**, ensuring clear ownership of data and logic.
- **Impact:**  
  Changes in one service do not require redeploying others, improving **maintainability** and **fault isolation**.

---

## 2. API Gateway & Communication
- **Technology:** API Gateway as a single entry point
- **Implication:**  
  Centralized routing, authentication, and request throttling simplify external integrations.
- **Impact:**  
  - Enables **consistent API versioning**  
  - Reduces **cross-cutting concerns** in individual services  
  - Enforces **security policies** across the platform

---

## 3. Scalability & Elasticity
- **Technology:** Docker, Kubernetes (for containerization & orchestration)
- **Implication:**  
  High-traffic services like **Search** or **Notifications** can scale horizontally without affecting low-traffic services like **Admin Verification**.
- **Impact:**  
  Ensures **consistent performance** even during demand spikes (e.g., seasonal cleaning service bookings).

---

## 4. Reliability & Fault Tolerance
- **Technology:** Circuit breakers, retries, timeouts (e.g., via Resilience4j)
- **Implication:**  
  Decoupled services with robust inter-service communication patterns improve system resilience.
- **Impact:**  
  Maintains **high availability** of critical functions (booking, payments) even if auxiliary services fail.

---

## 5. Data Management & Consistency
- **Technology:** Supabase (relational DB), Saga patterns
- **Implication:**  
  Each microservice **owns its schema**, preventing tight coupling between services.
- **Impact:**  
  Complex workflows (bookings, payments) use **saga patterns** or **compensating transactions** to maintain **data integrity** across services.

---

## 6. Security & Compliance
- **Technology:** JWT/OAuth2, TLS encryption, RBAC
- **Implication:**  
  - Authentication & authorization handled at API Gateway  
  - Data encrypted **at rest** (Supabase) and **in transit** (TLS)  
  - Role-based access control (RBAC) for homeowners, providers, and admins
- **Impact:**  
  Meets **regulatory requirements** (GDPR, PCI-DSS for payments) and **builds user trust**.

---
