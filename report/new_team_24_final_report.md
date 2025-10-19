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
| **Provider**        | A verified service provider offering expertise in specific home services.                                                |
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