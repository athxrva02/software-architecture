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

The architectural decisions documented here emerge from the quality attribute requirements and stakeholder priorities established in preceding sections. These decisions follow a deliberate progression: first selecting the overall architectural style that provides the structural foundation, then determining how services manage their data within that structure, and finally establishing how those services coordinate across boundaries when workflows span multiple components. Each decision builds on previous choices, creating an internally consistent architecture that addresses the platform's heterogeneous requirements.

## Decision Point 1: Architectural Style Selection

### Context and Motivation

The architectural style establishes the fundamental structure that shapes how the system satisfies its quality requirements. Bass et al. [1] characterize architectural styles as collections of design decisions applicable within specific development contexts that constrain subsequent system-specific decisions while eliciting beneficial qualities. For platforms serving multiple stakeholder groups with workflows exhibiting different scalability and reliability characteristics, this initial style selection carries implications that ripple through every subsequent design choice.

### Evaluation Approach

The architectural style must support:
- **Independent scaling** of high-demand service domains (search, payment processing)
- **Fault isolation** to prevent cascading failures across critical workflows
- **Parallel evolution** enabling multiple teams to develop independently
- **Variable performance requirements** across different service types
- **Operational feasibility** within team capability constraints

### Alternative 1: Monolithic Architecture

Monolithic architecture organizes all platform functionality within a single unified codebase and deployment unit [1]. Components interact through in-process method calls while sharing a common data model within the same runtime environment. The approach offers operational simplicity through unified deployment, maintains data consistency via local ACID transactions, and reduces initial development overhead with conventional debugging workflows.

The monolithic model encounters scaling limitations as systems mature. Resource allocation operates on an all-or-nothing basis where the entire application replicates to address localized demand increases, creating substantial inefficiency. Component failures propagate across functional boundaries without isolation mechanisms. A memory leak in search functionality can destabilize payment processing despite their logical separation. Growing development teams face coordination overhead from tight coupling, while the single deployment unit compounds release risk. The shared technology stack constrains domain-specific optimization. Search operations benefit from aggressive caching and eventual consistency models, yet these conflict with payment processing requirements for immediate consistency and audit trail integrity.

These characteristics create fundamental misalignment with the platform's requirements. Search, booking, payment, and provider management exhibit distinctly different demand patterns and scaling behaviors that cannot be addressed through uniform replication. The absence of fault isolation boundaries directly contradicts reliability requirements for financially critical payment processing.

### Alternative 2: Service-Oriented Architecture (SOA)

Service-Oriented Architecture emerged from enterprise integration challenges and decomposes functionality into discrete services communicating through a central enterprise service bus using standardized protocols under centralized governance [2]. The model provides clear service modularity with reusable components, standardized contracts, and governance mechanisms that ensure architectural consistency. Decades of enterprise adoption have produced well-established patterns and mature tooling ecosystems.

The centralized ESB architecture introduces constraints that conflict with platform requirements. All inter-service communication flows through this single infrastructure layer, creating both a potential bottleneck and a point of failure. Formal governance processes that ensure consistency simultaneously slow iterative development cycles as contract changes require centralized approval. The mediation layer adds latency to every interaction, while heavyweight infrastructure increases operational complexity. Enforced standardization prevents domain-specific optimization. Real-time payment processing and asynchronous analytics must use identical protocols despite their fundamentally different characteristics.

The central bus architecture contradicts the platform's independent scalability requirements. Formal governance conflicts with the rapid iteration cycles typical of customer-facing marketplace platforms where competitive advantage derives partly from deployment velocity.

### Alternative 3: Microservices Hybrid Architecture (Selected)

Microservices architecture decomposes the platform into small, independently deployable services organized around business capabilities, communicating through lightweight protocols with decentralized governance [3][4]. Each service owns its data, deployment pipeline, and technology choices, aligning with bounded contexts from domain-driven design [11]: User Management, Provider Management, Booking, Payment, Search, Notification, and Rating domains.

The architecture enables independent scaling, fault isolation, and parallel team development. Search services scale horizontally during demand spikes without affecting payment infrastructure. Service boundaries prevent cascading failures—notification issues don't impact booking or payment workflows. Technology choices optimize per domain: search prioritizes caching and read performance, while payment emphasizes consistency and audit trails.

However, microservices introduce distributed system complexity requiring sophisticated observability, service discovery, and coordination patterns. Data consistency requires saga patterns rather than simple ACID transactions, and network communication introduces latency requiring careful API design.

For the Home Service Platform, the microservices hybrid approach addresses heterogeneous workflow requirements. Critically, the booking service is designed with configurable processing modes: synchronous orchestration for immediate consistency where booking, payment, and slot reservation coordinate directly; or asynchronous event-driven mode where requests process through event streams for higher throughput with eventual consistency. This configuration-driven flexibility allows adaptation to varying load and consistency requirements without architectural redesign, demonstrating designing for variability at critical decision points.

### Alternative 4: Modular Monolith

The modular monolith maintains a single deployment unit while imposing rigorous internal module boundaries through architectural constraints [5]. Modules—User Management, Provider Management, Booking, Payment, Search—interact through well-defined APIs within the same process. This provides clear separation without distributed system complexity, straightforward data consistency through local transactions, and lower operational overhead. It offers an evolutionary path toward microservices if needed.

However, modules cannot scale independently—additional search capacity requires replicating the entire monolith including unneeded payment and notification modules. Deployment coupling persists, and module boundary violations are easier than across physical service boundaries. The single failure domain limits isolation benefits.

For the Home Service Platform, the modular monolith cannot address independent scaling requirements fundamental to quality attributes. Search and payment have dramatically different scaling characteristics, and the shared deployment conflicts with parallel team development at scale.

### Decision and Rationale

**Selected Architecture: Microservices Hybrid**

The microservices hybrid architecture is selected for its alignment with critical quality attributes: scalability through independent service scaling, reliability through fault isolation, maintainability via reduced coordination overhead, and flexibility enabling domain-specific optimization.

Richardson [4] identifies independent scaling as the primary driver for microservices in multi-tenant platforms. Search services handle bursty read-heavy traffic during peak periods while payment processing maintains consistent capacity with strict consistency guarantees. Service boundary isolation prevents cascading failures [3]—payment remains available even when search experiences degradation, protecting revenue-critical paths.

The hybrid nature addresses varying workflow requirements. The booking service operates in two configurable modes: synchronous orchestration for immediate consistency where booking, payment, and slot reservation coordinate directly; or asynchronous event-driven mode publishing requests to event streams for higher throughput with eventual consistency. This configuration-driven flexibility acknowledges the consistency-throughput tradeoff Garcia-Molina and Salem [12] identify as fundamental to distributed systems, allowing optimization for immediate feedback during normal operations while shifting to higher-throughput processing during peak demand without architectural redesign.

The platform accepts operational complexity through investment in observability patterns—distributed tracing, centralized logging, and metrics aggregation—justified by architectural benefits in scalability, reliability, and team autonomy [4][6]. The architecture aligns with domain-driven design bounded contexts [11]: User Management, Provider Management, Booking, Payment, Search, Notification, and Rating domains evolve independently while coordinating through well-defined interfaces.

---

## Decision Point 2: Data Management Strategy

### Context and Motivation

In distributed architectures, data management strategy fundamentally impacts service autonomy, consistency guarantees, and operational complexity. Richardson [4] identifies data management as "the most significant challenge in microservices architectures," requiring careful tradeoffs between service independence and data consistency.

### Evaluation Approach

The data management strategy must balance:
- **Service autonomy** enabling independent evolution without data-layer coupling
- **Data consistency** for critical transactional workflows (booking, payment)
- **Query flexibility** for cross-service reporting and analytics
- **Operational feasibility** within infrastructure and team capabilities
- **Independent scalability** allowing services to optimize data storage per domain

### Alternative 1: Shared Database

The shared database pattern has all services access a unified database schema with shared tables [7]. This offers operational simplicity with ACID transactions spanning service domains, straightforward cross-service queries through database joins, and simpler initial development. The single database infrastructure provides unified backup and management.

However, this creates fundamental coupling undermining microservices autonomy. Database-level coupling prevents independent service evolution—Payment cannot refactor schemas without coordinating with all services querying payment tables. The database becomes a scaling bottleneck preventing domain-specific optimization, and the pattern violates bounded context principles [11] where domains should own their data models.

For the Home Service Platform, this creates the coupling microservices aim to eliminate. Payment schema changes would require coordinating with search deployments, and the database bottleneck means search traffic spikes contend with payment processing for resources.

### Alternative 2: Database per Service (Selected)

Each microservice owns an exclusive database schema, with cross-service data access only through service APIs [4][8]. This delivers complete service autonomy—Payment can restructure schemas without impacting Booking or Search. Independent scaling enables domain-specific optimization: search deploys read replicas and caching for high-throughput reads while payment prioritizes consistency and audit trails. Technology diversity allows optimal storage per domain, and fault isolation prevents database failures from cascading. The pattern aligns with bounded context principles [11].

However, distributed data requires sophisticated patterns. Data consistency needs saga patterns rather than simple ACID transactions. Cross-service queries require API composition introducing latency versus database joins. Data duplication may be necessary for performance, and eventual consistency adds application complexity. Multiple databases increase operational overhead.

For the Home Service Platform, this supports independent evolution. Payment requires consistency and audit trails while search prioritizes read optimization and caching. Separate databases enable domain-specific optimization without compromise.

### Alternative 3: Shared Database with Private Tables

This pattern maintains a single database instance with table-level ownership where services have exclusive tables but share infrastructure [9]. This offers partial service autonomy, simpler operations than fully separate databases, and technically feasible cross-service queries for analytics. Shared infrastructure reduces operational burden.

However, the shared infrastructure undermines both autonomy and simplicity. Database upgrades affect all services simultaneously, and the instance remains a scaling bottleneck—search load impacts payment performance. The soft boundary creates temptation to bypass APIs through direct table access, gradually eroding service boundaries. Fault isolation is incomplete, and unclear ownership leads to boundary violations over time.

For the Home Service Platform, this provides neither full autonomy for independent evolution nor simplicity of unified databases.

### Decision and Rationale

**Selected Strategy: Database per Service**

Database per service is selected for alignment with microservices autonomy and heterogeneous data requirements. Newman [3] emphasizes that "database-level coupling is one of the most common causes of microservices failures." Exclusive ownership enables independent evolution—Payment can refactor schemas without coordinating with Search or Booking, directly supporting maintainability by eliminating coordination bottlenecks.

The decision aligns with Evans' domain-driven design principles [11] where data ownership follows bounded contexts. Each service owns its domain data completely, matching business capability boundaries. Independent scaling addresses platform requirements: payment requires consistency and audit trails with predictable volumes; search prioritizes read performance and caching with bursty traffic. Separate databases enable domain-specific optimization—search deploys read replicas while payment maintains write-optimized storage.

The architecture addresses distributed data tradeoffs through deliberate patterns. The saga pattern [12] handles multi-service workflows like booking spanning Booking, Payment, and Notification services. Event-driven choreography handles eventual consistency workflows. API composition coordinates real-time aggregation, CQRS separates read/write models for reporting, and data replication into analytics stores handles cross-service joins.

Operational complexity is addressed through infrastructure automation and standardized patterns, justified by benefits in service autonomy, independent scaling, and fault isolation supporting critical quality attributes.

---

## Decision Point 3: Distributed Transaction Management

### Context and Motivation

Multi-service workflows—such as booking creation spanning Booking, Payment, and Notification services—require consistency guarantees without resorting to distributed ACID transactions, which violate service autonomy and create tight coupling [12]. The architectural challenge lies in maintaining logical consistency across service boundaries while preserving the independence and fault isolation that justify microservices adoption. The solution must balance data consistency maintaining coherent state across services, service autonomy preserving independent deployability, failure handling gracefully managing partial failures, operational visibility enabling monitoring and debugging, and performance minimizing coordination overhead.

### Alternatives and Selection

**Two-Phase Commit (2PC)** represents the traditional approach where a coordinator ensures all participating services commit or rollback atomically through prepare and commit phases [13]. While 2PC provides strong ACID guarantees familiar from monolithic database transactions, it introduces blocking locks that tightly couple services during transaction execution. The coordinator becomes a single point of failure—if it crashes between phases, services remain blocked holding locks and reducing availability. For the Home Service Platform, 2PC would hold distributed locks across Booking, Payment, and Notification services during critical user-facing booking operations, creating exactly the cascading availability issues and tight coupling that microservices architecture aims to prevent. A failure in Notification service would block Payment processing, violating fault isolation requirements essential for revenue protection.

**Saga Pattern - Orchestration (Selected)** addresses distributed transaction needs through a central orchestrator coordinating sequential service steps with compensating transactions providing rollback semantics without distributed locks [12]. Garcia-Molina and Salem's seminal work [12] demonstrates that sagas provide sufficient consistency guarantees for business transactions while avoiding the blocking behavior and tight coupling of traditional distributed transactions. The orchestrator manages workflow state, invoking each service step sequentially and tracking completion. If any step fails, the orchestrator executes compensating transactions for previously completed steps in reverse order, maintaining logical consistency through application-level rollback.

This approach delivers critical advantages for customer-facing platforms. The orchestrator provides centralized workflow visibility essential when support teams debug booking failures—they can query a single component to determine which step failed, what compensation occurred, and whether manual intervention is needed. Richardson [4] observes that orchestration "makes the workflow explicit and easier to monitor," providing operational visibility that distributed choreography cannot match. Crucially, the orchestrator introduces no blocking locks—services execute their steps independently and return results without waiting for other services or holding resources, preserving service autonomy and fault isolation.

**Saga Pattern - Choreography** takes a fully distributed approach where services react to events without central coordination [12]. Services publish events when completing operations, and other services subscribe to trigger their processing steps. While this maximizes service autonomy by eliminating coordination dependencies entirely, choreography introduces significant operational complexity. Workflow logic distributes across multiple services, making it difficult to comprehend complete booking flows. Debugging requires correlating events across services through distributed tracing without centralized workflow state. For customer-facing bookings requiring immediate feedback and clear error handling, choreography's operational complexity outweighs autonomy benefits.

### Decision Rationale

The platform applies orchestration to consistency-critical workflows where visibility and clear error handling are essential—booking creation and provider verification require centralized coordination to support operational requirements and stakeholder expectations. The architecture reserves choreography for eventual-consistency-tolerant workflows where maximum autonomy is preferred—analytics updates, audit logging, and certain notification delivery scenarios use event-driven choreography, allowing those workflows to scale independently without centralized coordination overhead. This hybrid approach recognizes that different workflows have fundamentally different consistency and visibility requirements, applying orchestration where benefits justify coordination overhead and choreography where autonomy and scalability matter most.

---

# Proof of Concept
## Goals
## Scope
## Design Choices
## Experiments
Experiments with graphical representation

# Conclusion

# References

## Software Architecture Literature

[1] Bass, L., Clements, P., & Kazman, R. (2021). *Software Architecture in Practice* (4th ed.). Addison-Wesley Professional. ISBN: 978-0136886099.
- Foundational text on software architecture patterns, quality attributes, and architectural styles. Defines architectural decision-making frameworks and quality attribute scenarios used throughout our analysis.

[2] Erl, T. (2005). *Service-Oriented Architecture: Concepts, Technology, and Design*. Prentice Hall. ISBN: 978-0131858589.
- Comprehensive coverage of SOA principles, ESB patterns, and service-oriented design. Referenced for SOA architectural alternative evaluation.

[3] Newman, S. (2021). *Building Microservices: Designing Fine-Grained Systems* (2nd ed.). O'Reilly Media. ISBN: 978-1492034025.
- Industry-standard reference for microservices architecture patterns, decomposition strategies, and operational considerations. Key source for microservices design principles.

[4] Richardson, C. (2018). *Microservices Patterns: With Examples in Java*. Manning Publications. ISBN: 978-1617294549.
- Detailed catalog of microservices patterns including database per service, saga pattern, API gateway, and service decomposition strategies. Primary reference for pattern selection decisions.

[5] Khorikov, V. (2020). *Unit Testing Principles, Practices, and Patterns*. Manning Publications. ISBN: 978-1617296277.
- Covers modular monolith architecture as evolutionary approach, referenced in architectural style evaluation.

[6] Lewis, J., & Fowler, M. (2014). "Microservices: A Definition of This New Architectural Term." *martinfowler.com*. Retrieved from https://martinfowler.com/articles/microservices.html
- Seminal article defining microservices characteristics and principles. Referenced for operational complexity considerations.

## Data Management and Distributed Systems

[7] Helland, P. (2007). "Life Beyond Distributed Transactions: An Apostate's Opinion." *CIDR 2007*. Proceedings of the 3rd Biennial Conference on Innovative Data Systems Research (CIDR).
- Analysis of distributed transaction challenges and eventual consistency models. Referenced for shared database antipattern discussion.

[8] Fowler, M., & Lewis, J. (2016). "Database per Service Pattern." *microservices.io*. Retrieved from https://microservices.io/patterns/data/database-per-service.html
- Documentation of database per service pattern with tradeoff analysis. Referenced for data management strategy decision.

[9] Vernon, V. (2013). *Implementing Domain-Driven Design*. Addison-Wesley Professional. ISBN: 978-0321834577.
- Bounded contexts and aggregate patterns relevant to data management decisions.

[10] Young, G. (2010). "CQRS and Event Sourcing." *GOTO Conference*. Event sourcing architectural pattern description.
- Event sourcing pattern analysis referenced in data management alternatives.

[11] Evans, E. (2003). *Domain-Driven Design: Tackling Complexity in the Heart of Software*. Addison-Wesley Professional. ISBN: 978-0321125215.
- Foundational work on bounded contexts, aggregates, and domain modeling. Referenced for service boundary definition and data ownership principles.

[12] Garcia-Molina, H., & Salem, K. (1987). "Sagas." *ACM SIGMOD Record*, 16(3), 249-259. https://doi.org/10.1145/38714.38742
- Original academic paper introducing saga pattern for long-lived transactions. Referenced for distributed transaction management approach.

[13] Gray, J. (1978). "Notes on Data Base Operating Systems." In *Operating Systems: An Advanced Course* (pp. 393-481). Springer. https://doi.org/10.1007/3-540-08755-9_9
- Classic paper on two-phase commit protocol. Referenced for 2PC alternative evaluation.

[14] Vogels, W. (2009). "Eventually Consistent." *Communications of the ACM*, 52(1), 40-44. https://doi.org/10.1145/1435417.1435432
- Analysis of eventual consistency models in distributed systems. Referenced for consistency tradeoff discussions.

## Industry Patterns and Best Practices

[15] Nygard, M. T. (2018). *Release It!: Design and Deploy Production-Ready Software* (2nd ed.). Pragmatic Bookshelf. ISBN: 978-1680502398.
- Circuit breaker, bulkhead, and stability patterns. Referenced for resilience pattern selection.

[16] Burns, B., & Oppenheimer, D. (2016). "Design Patterns for Container-based Distributed Systems." *8th USENIX Workshop on Hot Topics in Cloud Computing (HotCloud 16)*.
- Sidecar, ambassador, and adapter patterns for containerized microservices.

[17] Hohpe, G., & Woolf, B. (2003). *Enterprise Integration Patterns*. Addison-Wesley Professional. ISBN: 978-0321200686.
- Messaging patterns, saga choreography, and event-driven architecture foundations.

## Open Source and Technology Evaluation

[18] The Linux Foundation. (2021). "Guide to Enterprise Open Source." Retrieved from https://www.linuxfoundation.org/resources/open-source-guides
- Open source selection criteria, license compliance, and risk management strategies referenced in component evaluation section.

[19] Spinellis, D., & Gousios, G. (2009). "Beautiful Architecture: Leading Thinkers Reveal the Hidden Beauty in Software Design." O'Reilly Media. ISBN: 978-0596517984.
- Analysis of architecture tradeoffs and decision-making processes.

---

## Home Service Platform Market Analysis

[20] TaskRabbit. (2024). *Platform Overview and Service Model*. Retrieved from https://www.taskrabbit.com
- Platform analysis for existing solutions evaluation.

[21] Thumbtack. (2024). *Service Provider Marketplace Analysis*. Retrieved from https://www.thumbtack.com
- Competitor analysis for market gap identification.

[22] Angi Inc. (2024). *HomeAdvisor and Angi Platform Documentation*. Retrieved from https://www.angi.com
- Established platform analysis for problem space understanding.

---

## Standards and Observability

[23] OpenTelemetry Project. (2024). *OpenTelemetry Specification*. Cloud Native Computing Foundation. Retrieved from https://opentelemetry.io/docs/
- Observability instrumentation standards referenced in component selection.

[24] Prometheus Authors. (2024). *Prometheus Documentation*. Cloud Native Computing Foundation. Retrieved from https://prometheus.io/docs/
- Metrics collection and alerting patterns for microservices monitoring.

---

**Note on Citation Style:** This report uses a numbered reference system with full bibliographic information. Academic sources follow standard citation formats (author, year, title, publisher, DOI where applicable). Industry sources and technical documentation include URLs for accessibility while maintaining academic rigor through peer-reviewed sources for architectural principles.