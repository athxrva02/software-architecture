Team 24


# Introduction

# Problem Analysis
Add the wardley maps, stakeholder diagram
## Key Challenges
## Existing Systems
## Purpose and Objectives
## Stakeholder Analysis
## Quality Goals


# Context and Scope Analysis
## External Dependencies
## External Risks

# Domain Analysis

The solution domain deals with connecting individuals (customers) that require the help of qualified professionals such as: plumbers, electricians, handymen etc, to provide them at-home services, it benefits both the customer and the provider as the customer gets their problem sorted out and the provider can get a wider reach through the system. Our solution therefore, must effectively act as an intermediary which must facilitate discovery, scheduling, communication and payment between the parties.

## Core Domain Concepts/Elements

While designing the system to ensure that it satisfies the intended core workflows of our system which is:service discovery, booking, communication, and fulfillment. We must first have a foundation to build on top of. This is why it is important to identify the core concepts of our domain, as these act as structural elements guiding the entire building process of our system. The core domain concepts of our system are as follows:

| Concept             | Description                                                                                                     |
| ------------------- | --------------------------------------------------------------------------------------------------------------- |
| **Customer**        | A person or entity seeking to book a home service.                                                              |
| **Provider**        | A verified service provider offering expertise in specific home services.                                       |
| **Service**         | A specific type of task offered on the platform (e.g., Plumbing, Cleaning, Electrical Repair).                  |
| **Service Request** | A customer's request for a specific service, including location, timing, and description.                       |
| **Booking**         | A confirmed agreement between a customer and provider for service delivery.                                     |
| **Availability**    | Determines if a provider is available to accept jobs.                                                           |
| **Location**        | Geographic data to support service matching.                                                                    |
| **Payment**         | The transaction tied to service fulfillment.                                                                    |
| **Review / Rating** | Post-service feedback from customers, used to build provider reputation.                                        |
| **Verification**    | The process for validating a provider's credentials or identity.                                                |
| **Notification**    | Communication events triggered to inform users about important actions (e.g., booking confirmation, reminders). |

## Domain Model

Now that we have all the concepts listed out, we can go further and document their actions in the system and their interactions, doing so would help us steer the building process in the right direction.

### Actions

**Customer:** 
- Registers with the service as a customer.
- Searches and books services.
- Receives notifications to keep track of their bookings.
- Initiates payment for the service that was availed.
- Reviews the services given by the provider.

**Provider:**
- Registers with the service and gets their business verified.
- Defines services and availability.
- Fulfills customer bookings.
- Receives notifications regarding new requests, booking confirmation and booking cancellation.
- Receives payment from the customer after the service conditions are fulfilled.
- Gets a review for the service that was provided.

**Service:**
- Linked to one or more providers, i.e, One or many providers can offer the same service within the system.
- Customers can browse and choose the service that they require from the system.

**Booking:**
- A scheduled agreement between a customer and a provider for a selected service.
- Connects the customer and the provider within a time-bound transaction.

**Availability**
- A status indicating whether the provider is open to receive new bookings.
- Managed by the provider and determines the visibility of a provider to the customer 

**Payment**
- Financial transaction for the service availed by the customer
- This is linked with a specific booking

**Review**
- Customer feedback in the form of ratings after the service has been successfully availed.
- Associated with both the provider and the booking

**Notification**
- Platform-generated messages to provide necessary communication to both providers and the customers.
- These are triggered during key events (Change in booking status, change in payment status, etc.) that usually occur in the system.

### Interactions

Though the **Actions** section also hints at the relationships between the domain concepts, these relationships are not explicit. This section aims to provide some clarity regarding the interactions between the domain elements

- A **Customer** can create multiple **Bookings**.
- **Provider** offers multiple **Services** and receives **Bookings**.
- **Availability** indicates whether a **Provider** is currently open for bookings.
- A **Booking** is bound together with **Customer**, **Provider** and **Service** and will result in a **Payment**, sometimes also in a **Review**.
- **Notifications** are linked to key activities such as changes in booking or payment status. 

## Bounded Contexts

In the previous section, we talked about **Domain model** through which we obtained a description for the actions and interactions of each individual domain element, but just having that in our mind while designing the system won't be enough, as many of these elements can appear in multiple different contexts which would then modify their corresponding action, for example, **Provider** appears with **Bookings**, **Services**, **Availability**, **Reviews**, but the action being performed with the **Provider** element is different in each case. So now we have to fix certain boundaries across the domain, this is where **Bounded Context** comes into action. These allow us to partition the domain into independent, focused areas, where each element is interpreted and managed in a way that is consistent with that context's responsibilities. Within each context, we can define workflows and data boundaries without conflicting with how the same concept is used elsewhere. Therefore, this section provides further clarity in determining the responsibilites of the domain elements within the system. Based on these factors we have divided our domain into various contexts, which are explained below:

### Booking Context
The booking context is responsible for everything related to the creation, tracking and lifecycle of a booking, this includes managing the status of booking, linking the booking to the corresponding service, customer and provider and ensuring that all booking-related information is accurate. It is the central point of interaction between the providers and the customers, this provides visibility into what services have been availed and by whom it has been availed. This context is also responsible for rescheduling or cancellation of the bookings, and ensures that the related elements such as **Availability** and **Notifications** are updated accordingly.

### Provider Context
The Provider Context is responsible for managing the attributes of the service provider within the platform. It includes onboarding the provider, profile setup and availability control. This context also deals with verification of the provider. It also provides performance tracking by interacting with the **Review Context**.

### Customer Context
This focuses on the experience and the actions of the end users seeking services from the providers. It manages customer registration, and the ability to browse services. This context also includes customer reviews by interacting with the **Review Context**. Also manages booking by interacting with **Booking Context**.

### Service Context
Manages the definition and maintenance of all services available on the platform. Providers can use this context to list and manage the services they offer, while customers interact indirectly with this when browsing and selecting services during the booking process. This context solely focuses on the definition of the services and their association with the providers without handling booking or delivery of services.

### Review Context
Responsible for capturing and managing customer ratings after the service has been completed. Reviews are bound with specific bookings and providers. This context calculates aggregate ratings, and makes this data available to future customers to support decision-making and maintain provider accountability.

### Payment Context
Tracks financial transactions related to services booked on the platform. This is linked to individual bookings. It is responsible for maintaining all necessary payment state and history needed for reporting and auditing.

### Notification Context
Handles all the communication triggered by the events across the platform. Whether it is a booking confirmation, a payment receipt, or a reminder, this context ensures that the users of the system receive timely and relevant updates through relevant channels, is also responsible for the reliable delivery of the notifications through fallback mechanisms.

# Solution Strategy
Solution strategy directly draws from the concepts established in **Domain Analysis** and translates those concepts into broader solution-level goals. Though this section is named as "Solution Strategy" it doesn't explicitly focus on the implementation details but rather focuses on high-level platform goals that define how the system should behave, what it must support, and what outcomes it must reliably deliver for both users and operators.

## Needs of a Two-Sided Platform

The platform serves two primary stakeholder groups as already mentioned in the previous section: customers and service providers. Their needs are different, but the system must balance both sides effectively to ensure that the platform remains useful and relevant to all participants over time. The values to be derived from the system for the two primary stakeholders are:
- **Customers** require a trustworthy, convenient way to discover and book verifed providers for home services.
- **Providers** seek visibility, fair compensation, and operational tools to manage their service offerings and schedules

The solution must satisfy both of these sides without favouring one over the other. Therefore the functioning logic of our system needs to be neutral, where the platform itself acts as a mediator that ensures reliability, transparency, and control for both the sides.

## Ensuring Trust and Accountability

This is a domain, where the platform essentially assigns a "stranger" (from the point of view of the customer) to provide a service, in cases like this trust becomes non-negotiable. Therefore, the platform must ensure verified participation, enforce rating-based accountability, and provide transparency in communication, service history and provider performance.

## Autonomy and Flexibility

Both the cutomer and the provider expect some amount of control over their choices and interactions.

- **Customers** must be able to choose services, compare providers, and manage bookings without any friction.
- **Providers** need autonomy over their availability, and pricing models.

The solution therefore must support decentralized control of key actions, while still facilitating coordination, matching, and workflow automations (such as: once a service is completed ---> prompt the customer for payment).

## Operational Transparency

From the confirmation of the booking to payment receipts, the user expects the system to provide timely and clear communication. An ideal solution strategy would be to include real-time event tracking, status visibility and fail-safe notifications to ensure that the user is always informed of important actions.

## Scalability and Adaptability

Though the platform might initially focus on a limited geography, service types, the solution must be able to:

- Onboard more users over time.
- Expand to new service categories
- Support Promotional campaigns, seasonal fluctuations(for instance, surge pricing for heater repairs during the winter), or policy changes

The solution strategy must allow for flexible scaling of the service capabilities, allowing critical functions such as booking management, transaction processing to operate and grow independently. The independence is scalability is necessary as the demand for the components within the system is not uniform. Scalability and adaptability are the most important factors in determining the long-term viability of the system

## Platform Reliability

The platform will process time-sensitive, real-world data. If a booking fails to go through, or a payment is lost, the impact is immediate and damaging. The solution must ensure system-wide data consistency, graceful failure handling and high availability. Reliability is not just a technical goal but a strategic requirement as a **missed appointment is a failed experience** for both the customer and the provider

## Revenue Model

The plaform currently enables providers to set their own per-hour rates for the services, ensuring flexible and transparent pricing for the customers, and the initial registration for both providers and the customers is free of cost for now.

Apart from this, we also have plans to introduce subscription plans for both providers and customers. Providers can benefit from priority listing and enhanced visibility through promotional ads, while customers may access perks such as priority booking, exclusive discounts, or early access to new features. This subscription model would help generate the revenue to sustain our platform.

Though the platform currently doesn't take any direct cuts from the transactions, as the initial focus is on building trust and expanding the user base. Future enhancements may introduce additional incentive mechanisms and promotional tools to further spread out the revenue streams as the platform matures.

## Roadmap

Now that we have set the foundations, we can now construct a roadmap for the building process for our system. The below roadmap shows the intended building plan of our **Proof of Concept (POC)**.

![Roadmap](./roadmap.png)


# System View
C4 Views with diagrams

# Runtime View
Scenario based
Sequence Diagram

# Deployment View
Overview and cloud dependency
Deployment View Diagram

# Quality

## Quality Requirements

| Quality Attribute   | Importance and Available Architectural Approaches                                                                                                                                                       |
|---------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **Reliability**     | Critical for trust in bookings and payments. Can be achieved through service boundary isolation with bulkhead patterns, preventing failure propagation across domains.                                  |
| **Scalability**     | Essential for growth. Can be enabled by decomposition into independently deployable services aligned with business capabilities, allowing selective scaling based on demand patterns.                   |
| **Availability**    | Required for 24/7 operation. Can be supported through geographic redundancy architecture, stateless service design, and elimination of single points of failure.                                        |
| **Security**        | Fundamental for user trust and regulatory compliance. Can be implemented through defense-in-depth strategy with security controls at service boundaries and graduated authentication requirements.      |
| **Maintainability** | Necessary for sustainable evolution. Can be facilitated by clear service boundaries, layered architecture within services, and explicit interface contracts between components.                         |
| **Usability**       | Critical for adoption. Can be influenced by architectural decisions that minimize workflow latency, such as asynchronous processing for non-critical paths and responsive service composition.          |
| **Performance**     | Important for user satisfaction. Can be addressed through strategic caching layer placement, asynchronous processing patterns for background operations, and service boundary optimization.             |
| **Flexibility**     | Required for market adaptation. Can be supported by loosely coupled service architecture enabling independent evolution of business capabilities and integration of new service domains.                |
| **Testability**     | Essential for quality assurance. Can be enabled by clear separation of concerns, explicit service interfaces, isolated bounded contexts, and observable system behavior through defined contracts.      |

### How Key Attributes Were Derived

The attributes arise naturally from the platform's context:
busy users demand high **availability**, **usability**, and **reliability**;
multiple providers and transactions require **scalability** and **security**;
expanding service scope and regions needs **flexibility** and ease of **maintenance**.


---

## Quality Attribute Tradeoffs

Quality attributes often conflict with each other,
requiring careful architectural decisions to balance competing requirements.
The following tradeoffs must be considered for the Home Service Platform:

### Security vs. Performance
**Tradeoff:** Enhanced security measures such as comprehensive authentication, authorization checks, and data protection mechanisms introduce processing overhead that can increase response latency and reduce throughput.

**Potential Approach:** A tiered security model should be adopted where different service boundaries receive proportionate security controls. Public-facing read operations (e.g., provider search) should be designed with minimal authentication barriers to optimize performance, while transactional operations (bookings, payments) must enforce strict authentication and authorization at service boundaries. Verification workflows should be architecturally separated as asynchronous processes to prevent blocking user-facing workflows, maintaining responsiveness while ensuring security compliance.

### Scalability vs. Consistency
**Tradeoff:** Horizontal scaling of distributed services introduces challenges in maintaining strong consistency guarantees, particularly for transactional workflows involving multiple bounded contexts.

**Potential Approach:** The architecture should offer dual processing models: a synchronous orchestration pattern for operations requiring immediate consistency, and an event-driven choreography pattern for operations tolerant of eventual consistency. Critical transactional workflows should maintain consistency within single service boundaries, while cross-service coordination may accept eventual consistency to enable independent scaling. Conflict resolution should be designed into the booking domain through optimistic concurrency control patterns.

### Availability vs. Security
**Tradeoff:** Stringent security policies (strict authentication gates, aggressive anomaly detection, restrictive access controls) can inadvertently block legitimate access and reduce overall system availability.

**Potential Approach:** Graduated security zones should be implemented based on criticality and exposure. Core service boundaries should be designed with defense-in-depth principles but calibrated to minimize false rejection of legitimate requests. Geographic distribution and redundancy patterns should prioritize availability, while security controls must be architecturally positioned at appropriate boundaries rather than uniformly applied across all services.

### Flexibility vs. Performance
**Tradeoff:** Service-oriented architectures provide deployment independence and technology heterogeneity but introduce network boundaries, serialization overhead, and coordination complexity that can impact end-to-end performance.

**Potential Approach:** Services should be bounded according to domain-driven design principles to minimize inter-service communication requirements. The architecture should distinguish between synchronous request-response patterns for user-facing operations requiring immediate feedback and asynchronous messaging patterns for background processes. Strategic caching layers should be positioned at gateway and service boundaries to reduce redundant cross-boundary calls while maintaining data freshness requirements.

### Maintainability vs. Performance
**Tradeoff:** Architectural patterns that prioritize separation of concerns, abstraction layers, and loose coupling introduce indirection that can impact performance compared to more direct, tightly-coupled implementations.

**Potential Approach:** The architecture should accept measured performance costs in favor of long-term maintainability. Services should follow clear layered architecture patterns with distinct separation between external interfaces, business logic, and data access concerns. Abstraction points should be introduced strategically at variation points (e.g., pluggable booking processing strategies) rather than prematurely throughout the system. The architecture should prioritize understandability and modifiability, recognizing that system evolution costs typically dominate over marginal runtime performance differences.

### Usability vs. Security
**Tradeoff:** Security requirements such as strong authentication, frequent re-validation, and multistep authorization can create friction in user workflows and degrade overall user experience.

**Potential Approach:** Progressive security patterns should be employed where initial interactions have reduced barriers, with additional security controls introduced contextually based on operation sensitivity. Provider onboarding should be architecturally designed as a multi-stage process where account creation is separated from verification, allowing immediate platform access while background checks complete asynchronously. Session management should be designed to balance security token validity with user convenience, avoiding excessive re-authentication cycles.

---

## Key Quality Attributes for Stakeholders

Different stakeholders prioritize different quality attributes based on their interaction with the platform:

### Customers (End Users)
- **Usability** (Critical): Simple, intuitive booking flow with minimal steps from search to confirmation
- **Availability** (Critical): 24/7 platform access, especially for urgent home service needs
- **Performance** (High): Fast search results (<2s), quick booking confirmation, responsive interface
- **Security** (High): Confidence that payment information and personal data are protected
- **Reliability** (High): Trust that bookings won't be lost, notifications will arrive, and providers are vetted

### Service Providers
- **Availability** (Critical): Dependable access to job postings and customer bookings without downtime
- **Usability** (Critical): Easy-to-use dashboard for managing availability, accepting jobs, and communicating
- **Reliability** (High): Accurate payment processing and timely fund transfers
- **Performance** (Medium): Responsive notification system for new booking opportunities
- **Security** (Medium): Protection of identity verification documents and financial information

### Platform Owner/Business
- **Scalability** (Critical): Ability to onboard more users and providers without infrastructure overhaul
- **Maintainability** (Critical): Low cost of adding features, fixing bugs, and adapting to market changes
- **Flexibility** (Critical): Quick expansion to new service categories and geographic regions
- **Security** (High): Protection from fraud, data breaches, and regulatory compliance failures
- **Performance** (High): User satisfaction and conversion rates depend on response times
- **Testability** (High): Ability to validate features quickly and catch issues before production

### Operations/DevOps Team
- **Maintainability** (Critical): Clear service boundaries, good documentation, understandable codebase
- **Testability** (Critical): Automated tests, monitoring, and debugging capabilities
- **Reliability** (High): Fault isolation prevents cascading failures requiring urgent intervention
- **Performance** (Medium): Observable metrics and profiling tools to identify bottlenecks
- **Scalability** (Medium): Infrastructure that scales predictably without manual intervention

### Regulatory/Compliance
- **Security** (Critical): Data protection, encryption, and access controls meet legal requirements
- **Reliability** (Critical): Audit trails, data retention, and system logs for compliance verification
- **Availability** (High): Records must be accessible for audits and investigations
- **Testability** (Medium): Demonstrable verification processes for provider background checks

---

# Architectural Decisions
# 9. Architecture Decisions

The selected architecture and technology stack directly address the platform's business goals, quality attributes, and usage scenarios. The following implications outline how these decisions shape the design and operation of the system.

---

## Allow independent evolution of services and isolate failures

### Architectural Implication
The system is implemented as multiple Spring Boot microservices (User, Provider, Booking, Payments, Reviews, Notifications, Search), each with its own codebase and Supabase schema. This ensures clear ownership of data and logic for each service.

### Impact
- Changes in one service do not require redeploying others, reducing downtime.
- High-traffic services (like Search) can scale independently.
- Improves reliability since issues are isolated to the affected service.


---

## Monitor and diagnose the system effectively

### Architectural Implication
Centralized logging, distributed tracing (OpenTelemetry/Jaeger), and metrics dashboards (Prometheus/Grafana) provide full observability across microservices.

### Impact
- Enables quick root-cause analysis and proactive alerting.
- Helps optimize performance and maintain reliability.
- Reduces operational complexity for the DevOps team.

---

## Handle high traffic and scale critical services efficiently

### Architectural Implication
Services like Search and Notifications are designed to scale horizontally using containerization (Docker) and orchestration (Kubernetes). This allows resources to expand or shrink automatically based on load without affecting other services.

### Impact
- Maintains consistent performance during demand spikes, such as seasonal cleaning service bookings.
- Prevents resource wastage by scaling only the services under load.
- Ensures user experience remains smooth even under high traffic.

---

## Maintain high availability and prevent cascading failures

### Architectural Implication
Inter-service communication uses patterns such as circuit breakers, retries, and timeouts (e.g., via Resilience4j ) to ensure that failures in one service do not affect others.

### Impact
- Keeps core functions like booking and payments available even when auxiliary services fail.
- Improves overall system reliability and user trust.
- Isolates faults to prevent system-wide outages.

---

## Ensure data integrity across distributed services

### Architectural Implication
Each microservice owns its schema in Supabase, and complex workflows such as bookings and payments are coordinated using saga patterns or compensating transactions to maintain consistency across services.

### Impact
- Prevents tight coupling between services.
- Maintains data integrity across distributed workflows.
- Facilitates independent evolution of services without risking inconsistencies.


---

## Protect user data and comply with regulations

### Architectural Implication
Authentication and authorization are handled at the API Gateway using JWT/OAuth2.
All sensitive data is encrypted at rest on Supabase and in transit using TLS.
Role-based access control (RBAC) ensures that homeowners, providers,
and admins can only access resources appropriate to their roles.

### Impact
- Meets regulatory requirements such as GDPR and PCI-DSS for payments.
- Build user trust by ensuring secure handling of sensitive information.
- Centralizes security policies for easier management and maintenance.

---

# Proof of Concept
## Goals
## Scope
## Design Choices
## Experiments
Experiments with graphical representation

# Conclusion

# References