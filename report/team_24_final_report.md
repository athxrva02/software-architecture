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
## Domain Model
## Bounded Contexts
## Introduction to scenarios



# Solution Strategy
## Revenue Model
## Roadmap
Roadmap should be with diagram

# System View

The **System View** provides a structured perspective of the *Home Service Platform*, illustrating how the system components interact with each other and with external actors. 

This view aligns with the **C4 model** by Simon Brown, which presents the system at multiple levels of abstraction:

- **Context**
- **Container**
- **Component**
- **Code**

This structured approach helps both technical and non-technical stakeholders understand the architecture, responsibilities, and interactions across the platform.

## 1. Context View

### **Purpose**
The **Context Diagram** represents the highest-level view of the system, showing the *Home Service Platform* as a single box and its interactions with external actors.  
This view focuses on **who** uses the system and **what** it exchanges with the environment.

### **Description**
The *Home Service Platform* interacts with the following external actors:

- **Customers**: Browse and book services, make payments, and receive notifications.  
- **Service Providers**: Register, define services and availability, accept bookings, and receive payments.  
- **Payment Gateway**: External service responsible for processing payments.
- **Platform Administrator**: Manages providers, reviews disputes and monitors platform operations  
- **Third-Party Notification Services**: Handle SMS, email, or push notifications.
### **Diagram**
![Context Diagram](Context-Diagram.png)

## 2. Container View

### **Purpose**
The Container Diagram zooms into the system to show the major containers (applications, services, databases) inside the *Home Service Platform* and how they interact.  
Containers are independently deployable units responsible for specific domains.

### **Description**
The *Home Service Platform* is implemented as a microservices architecture** with the following main containers:

- **Verification Service**: Manages customer registration, profile, search, and reviews.  
- **Provider Service**: Manages provider onboarding, profile, availability, and services offered.  
- **Booking Service**: Handles bookings, rescheduling, and cancellations. Coordinates with Payment and Notification Services.  
- **Payment Service**: Processes payments securely via the external Payment Gateway.  
- **Notification Service**: Sends emails, push notifications, or SMS messages for system events.  
- **Rating Service**: Stores and aggregates customer ratings and feedback.  
- **Search Service**: Supports searching for services and providers, optimized with caching.  
- **Database per Service**: Each service owns its own database for autonomy (e.g., *CustomerDB*, *ProviderDB*, *BookingDB*, *PaymentDB*, *RatingDB*).  
- **Event Bus / Message Queue**: Facilitates asynchronous communication and saga orchestration.

### **Diagram**
![Container Diagram](Container-Diagram.png)

## 3. Component View

### **Purpose**
The Component Diagram zooms further into each container to show internal modules or components and their interactions.  
This view helps developers understand the internal structure of each service and how responsibilities are divided within it.

### **Example: Booking Service Components**
- **Booking API**: Exposes endpoints for creating, updating, and canceling bookings.  
- **Booking Processor**: Handles business logic, including synchronous or asynchronous booking workflows.  
- **Saga Orchestrator**: Coordinates distributed transactions across Booking, Payment, and Notification Services.  
- **Booking Repository**: Data access layer connecting to *BookingDB*.  
- **Notification Publisher**: Publishes events to the Notification Service and Event Bus.

### **Diagram**

## 4. Code View
While the C4 model includes a "low-level code view". Simon Brown himself said that this view often becomes too detailed for practical modeling and should be generated directly from the codebase. We focus on providing a high-level overview of the code structure of individual microservices rather than detailing class-level elements such as specific methods or attributes.  
Each service in the system follows a layered architecture to ensure a clear separation of concerns, improving maintainability and scalability.

### **Layers**
- **Controllers**: Act as the presentation layer, handling incoming client requests. They communicate with the external world through **Data Transfer Objects (DTOs)**.  
- **Services**: Contain the core **business logic** of the system. This layer processes data according to domain rules, coordinates with other services, and bridges the gap between Controllers and Repositories.  
- **Repositories**: Inspired by **Domain-Driven Design (DDD)** tactical patterns, Repositories handle data persistence. They interact with the database using an **Object-Relational Mapping (ORM)** tool, abstracting database operations and allowing developers to work with **entities** instead of raw SQL queries.

Additionally, **DTOs** are validated before reaching the Controllers to ensure that incoming request data is accurate.  
If validation or any other operation fails, a **global exception handler** captures the issue and returns a structured, meaningful error response to the client.

### **Figure 10: Structure of Microservices**
![Microservices structure](Microservice.png)

# 5. Runtime View

### **Purpose**
The **Runtime View** captures the **dynamic behavior** of the *Home Service Platform* by illustrating how the system’s components interact during execution.  
While the **System View** focuses on *what exists* (the static architecture), the Runtime View explains *how it works* — including communication flows, control logic, and message exchanges that occur during typical use cases.

This view highlights interaction sequences between services during critical runtime scenarios such as:

- **Service booking and payment**  
- **Provider onboarding and verification**  
- **Notification delivery**  
- **User feedback and rating propagation**

---

### **Scenario 1: Booking Creation Workflow**

#### **Description**
This scenario demonstrates the end-to-end flow when a customer searches for a provider and completes a booking.  
It involves multiple microservices — **Customer**, **Search**, **Booking**, **Payment**, and **Notification**.  

The Booking Service acts as the orchestrator, coordinating distributed transactions using the Saga pattern to maintain consistency without blocking other operations.

#### **Sequence of Steps**
1. The **Customer** initiates a booking request through the frontend.  
2. The **Booking Service API** validates the input and invokes the **Saga Orchestrator**.  
3. The **Saga Orchestrator** performs the following steps:  
   - Requests **Payment Authorization** from the **Payment Service**.  
   - Reserves the **Provider Slot** via the **Provider Service**.  
   - Persists the booking status in **BookingDB**.  
4. Upon successful completion, it commits the transaction and emits a **BookingConfirmed** event via the **Event Bus**.  
5. The **Notification Service** consumes the event and sends confirmations to both the customer and the provider.  
6. If any step fails, **compensating actions** (e.g., refund, slot release) are triggered automatically by the Saga Orchestrator.

#### **Diagram**
![Booking Workflow](Booking-Workflow.png)

### **Scenario 2: Provider Onboarding Workflow**

#### **Description**
When a new provider joins the platform, the system performs **asynchronous background checks** to balance **security** with **usability**.  
The provider is granted **immediate access** to the dashboard while verification continues in the background.

#### **Sequence of Steps**
1. The **Provider** submits a registration form.  
2. The **Provider Service** stores the provider data and publishes a **ProviderRegistered** event.  
3. The **Verification Service** (either an internal subcomponent or an external process) consumes the event and performs necessary checks.  
4. Once verification is complete, the service updates the provider status and emits a **ProviderVerified** event.  
5. The **Notification Service** sends a confirmation message to the provider.

#### **Diagram**
![Provider Onboarding Sequence](Provider-Onboarding.png)


# Deployment View
Overview and cloud dependency
Deployment View Diagram

# Quality
## Quality Requirements
## Tradeoffs
# Architectural Decisions
Types of architectures considered
# Proof of Concept
## Goals
## Scope
## Design Choices
## Experiments
Experiments with graphical representation

# Conclusion

# References
\ No newline at end of file