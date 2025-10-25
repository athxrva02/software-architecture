# Team 24 - Software Architecture Report

# Index
# Table of Contents
1. [Introduction](#introduction)
2. [Problem Analysis](#problem-analysis)
   - [Key Challenges](#key-challenges)
   - [Existing Systems](#existing-systems)
   - [Stakeholder Analysis](#stakeholder-analysis)
3. [Context and Scope Analysis](#context-and-scope-analysis)
   - [Operational Context](#operational-context)
   - [Scope Analysis](#scope-analysis)
   - [External Dependencies](#external-dependencies)
   - [External Risks](#external-risks)
4. [Domain Analysis](#domain-analysis)
   - [Core Domain Concepts and Elements](#core-domain-concepts-and-elements)
   - [Domain Model](#domain-model)
   - [Bounded Contexts](#bounded-contexts)
5. [Quality](#quality)
   - [Quality Goals](#quality-goals)
   - [Quality Requirements](#quality-requirements)
   - [Key Quality Attributes for Stakeholders](#key-quality-attributes-for-stakeholders)
6. [Solution Strategy](#solution-strategy)
   - [Needs of a Two-Sided Platform](#needs-of-a-two-sided-platform)
   - [Ensuring Trust and Accountability](#ensuring-trust-and-accountability)
   - [Autonomy and Flexibility](#autonomy-and-flexibility)
   - [Operational Transparency](#operational-transparency)
   - [Scalability and Adaptability](#scalability-and-adaptability)
   - [Platform Reliability](#platform-reliability)
   - [Revenue Model](#revenue-model)
   - [Roadmap](#roadmap)
7. [Architectural Decisions](#architectural-decisions)
   - [Decision Point 1: Architectural Style Selection](#decision-point-1-architectural-style-selection)
   - [Decision Point 2: Data Management Strategy](#decision-point-2-data-management-strategy)
   - [Decision Point 3: Distributed Transaction Management](#decision-point-3-distributed-transaction-management)
8. [Quality Attribute Tradeoffs](#quality-attribute-tradeoffs)
   - [Security vs. Performance](#security-vs-performance)
   - [Scalability vs. Consistency](#scalability-vs-consistency)
   - [Availability vs. Security](#availability-vs-security)
   - [Flexibility vs. Performance](#flexibility-vs-performance)
   - [Maintainability vs. Performance](#maintainability-vs-performance)
   - [Usability vs. Security](#usability-vs-security)
9. [System View](#system-view)
    - [Context View](#context-view)
    - [Container View](#container-view)
    - [Component View](#component-view)
    - [Code View](#code-view)
10. [Runtime View](#runtime-view)
    - [Scenario 1: Booking Creation Workflow](#scenario-1-booking-creation-workflow)
    - [Scenario 2: Provider Onboarding Workflow](#scenario-2-provider-onboarding-workflow)
11. [Deployment View](#deployment-view)
    - [Overview](#overview)
    - [Deployment Architecture](#deployment-architecture)
    - [Component Deployment Mapping](#component-deployment-mapping)
    - [Cloud Dependency](#cloud-dependency)
    - [Deployment Topology](#deployment-topology)
    - [Deployment Characteristics](#deployment-characteristics)
12. [Proof of Concept](#proof-of-concept)
    - [Goals and Scope](#goals-and-scope)
    - [Technologies](#technologies)
    - [Design Choices](#design-choices)
    - [Experiments](#experiments)
    - [Conclusion](#conclusion)
13. [References](#references)
14. [Acknowledgement](#acknowledgement)

# Introduction
The urban service marketplace has grown rapidly in recent years, with an increasing number of customers relying on digital platforms to find skilled professionals for everyday needs. Despite this growth, the process remains fragmented and inefficient. Customers frequently face uncertainty regarding reliability, pricing, and quality, while local service providers struggle to reach their target audiences, manage schedules, and establish trust.

These challenges reflect a coordination gap between demand and supply in the urban gig economy. While multiple solutions exist, most remain limited in scope, poorly localized, or heavily biased toward a specific user group. The lack of transparency in pricing, the absence of verified service quality, and inconsistent availability collectively hinder user trust and sustained engagement. The result is a service ecosystem where both customers and professionals experience friction in discovery, engagement, and transaction.

In this comprehensive report, we first examine the Problem Analysis, followed by Context and Scope Analysis to establish the operational environment and stakeholder landscape. We then conduct Domain Analysis to identify core concepts and bounded contexts that structure the solution space.

Building on this foundation, we define Quality Goals derived from stakeholder needs, then present the Solution Strategy outlining platform objectives and roadmap. The Architectural Decisions section documents critical choices—architectural style, data management, and distributed transaction coordination—followed by Quality Attribute Tradeoffs that these decisions navigate.

Finally, we present the System View (C4 model perspectives), Runtime View (dynamic workflows), Deployment View (infrastructure mapping), and Proof-of-Concept implementation validating architectural effectiveness through empirical testing.

# Problem Analysis
This part of the report focuses on the analysis of the problem which includes the key challenges that the problem introduces, the current existing systems and their shortcomings, purpose and objectives, the analysis of all stakeholders and the expected solution quality goals.

## Key Challenges
The rapid growth of urban living and the expanding demand for on-call household services have exposed several operational and structural challenges in how small businesses and independent providers connect with customers.

A central issue is the limited market visibility that small and medium level enterprises face. This happens because most of these microservice providers operate without a digital footprint or discoverability tools. Instead, they still rely on word-of-mouth or local reputation.
The OECD Digital for SMEs Initiative [1] reports that small enterprises remain substantially behind large firms in adopting online platforms due to deficits in skills, awareness, and financing [1]. This lack of visibility prevents them from reaching a broader client base and constrains competitiveness.

Equally important is the inconsistency in pricing and service quality that defines many informal markets. The International Labour Organization (ILO) notes that unregulated service sectors often lack standardized wage structures or transparent benchmarks, leading to wide variations in price and customer satisfaction [2]. Consequently, users find it difficult to compare providers, while legitimate professionals struggle to maintain fair pricing without losing clients to cheaper but lower-quality competitors.

The problem is aggravated by the divided and largely unregulated nature of service supply. A significant portion of plumbers, electricians, and cleaners work in the informal economy, where licensing and background verification are minimal. According to the ILO Informality Report (2023), the absence of formal recognition and regulation limits worker protection and undermines consumer confidence [3].

Another persistent barrier is the deficit of trust and safety mechanisms. In platform-based interactions, customers fear fraud or misuse of personal data, whereas service providers often face delayed or insecure payments. The European Commission’s Directive on Platform Work (2023) emphasizes that transparent verification and fair-payment policies are crucial to foster digital-platform trust [4]. However, many emerging solutions still fail to deliver these safeguards, hindering adoption.

Operational inefficiencies also pervade the booking and communication processes. Many customers still rely on manual calls or static listings that lack real-time availability, automated notifications, or feedback loops. Empirical studies on digital scheduling show that integrated reminder systems and status tracking markedly reduce missed appointments and improve service reliability [5]. Their absence in current systems translates to lost productivity and user frustration.

A further gap lies in the limited use of data-driven decision support. Small providers rarely collect or analyse operational metrics such as seasonal demand or customer retention. The OECD SME Digitalisation Outlook (2024) finds that insufficient analytics adoption among SMEs weakens competitiveness and hinders evidence-based planning [6].

The regulatory dimension adds yet another layer of complexity. Compliance with frameworks like the General Data Protection Regulation (GDPR) and local labour standards is essential but difficult for small enterprises lacking legal expertise. The European Data Protection Board underlines that GDPR obligations apply equally to small controllers and processors [7]. This creates a compliance burden that discourages digital participation.

Finally, scalability and reliability constraints limit the sustainability of existing service-booking platforms. Many rely on monolithic architectures that cannot scale efficiently or ensure fault isolation. Thoughtworks and Martin Fowler highlight that modular microservice architectures, combined with observability and automated deployment pipelines, significantly enhance resilience and uptime [8]. Without such engineering principles, platforms struggle to maintain performance during traffic surges or geographic expansion.


## Existing Systems
A number of online and regional platforms currently attempt to connect customers with independent service providers. However, their scope, architecture, and service quality vary significantly, and most fail to address the multidimensional challenges identified earlier. This section examines the dominant categories of such systems and highlights their limitations from both business and technical perspectives.

Platforms such as Marktplaats in the Netherlands or Craigslist in other regions operate as digital bulletin boards where providers post classified advertisements for local services. These systems offer basic discoverability but lack real-time verification, scheduling, and secure payment integration. Studies on online marketplaces show that absence of transactional accountability mechanisms leads to low consumer trust and limited repeat usage [9]. Moreover, because listings are not standardized or rated, users face inconsistent experiences and often rely on personal judgment rather than objective quality metrics.

Specialized service-aggregator platforms such as Werkspot, Thumbtack, or UrbanClap (now Urban Company) provide more structured matchmaking between customers and providers. These systems typically enable quotation requests, limited provider vetting, and in-app payments. While they represent a significant improvement over static directories, their verification depth and transparency remain uneven, particularly across smaller markets. Independent evaluations by the European Consumer Organisation indicate persistent issues with unverified reviews, opaque surge pricing, and incomplete provider licensing data [10]. Technically, many of these aggregators rely on centralized monolithic architectures, constraining scalability and fault isolation when user traffic spikes.


## Stakeholder Analysis
The platform ecosystem involves multiple stakeholder groups whose needs directly shape its architecture, functional priorities, and quality goals. Understanding these stakeholders is essential for aligning technical design with business value.

Customers represent the platform’s primary user base households and individuals seeking reliable service providers for domestic tasks. Their expectations center on trust, convenience, and transparency. Users demand verified professionals, standardised pricing, secure digital payments, and responsive communication. Research on platform adoption indicates that customer trust, reinforced through visible quality metrics and data protection compliance, is a key determinant of continued use [13]. Therefore, system design must ensure high availability, intuitive usability, and visible credibility indicators such as verified profiles and reviews.

Independent tradespeople and small businesses form the platform’s supply side. Their priorities include steady customer flow, fair pricing, and simplified digital onboarding. Many small providers lack marketing resources and technical literacy to manage digital tools effectively. The OECD SME Digitalisation Outlook (2024) highlights that simplified access interfaces and automated workflows significantly improve the participation of small enterprises in digital markets [14]. The platform must therefore enable easy registration, flexible scheduling, prompt payments, and transparent reputation management.

Administrators manage verification, dispute resolution, and compliance oversight. They require operational visibility, automation, and policy enforcement tools. From an architectural standpoint, this demands role-based access control, real-time monitoring, and secure audit logs. Platform engineering practices—such as observability dashboards and integrated compliance reporting allow administrators to maintain governance without manual overhead [15].

Government agencies and regulatory institutions ensure compliance with labour laws, taxation, and data-privacy standards. The European Data Protection Board mandates that even small-scale digital intermediaries implement GDPR-aligned data governance and user consent mechanisms [16]. The platform must therefore integrate data minimisation, encryption, and auditability by design to maintain compliance and public trust.

The following diagram provides a high-level view of the stakeholder ecosystem in which a platform will operate.

![Figure 1: Platform Stakeholder Relationships](stakeholder_matrix.png)
*Figure 1: Platform Stakeholder Relationships*

# Context and Scope Analysis
The Home Service Platform operates within a complex environment where consumers, small service providers, and regulators interact but remain weakly connected. The intent of a solution system should be to establish structured visibility and trust in an otherwise divided home-services market. This section describes the different contexts in which the system is positioned, the boundaries that define its responsibility, and the scope of its intended functions.

## Operational Context
Across urban settings, household customers often struggle to locate dependable tradespeople, while small and independent providers find it difficult to reach new clients or ensure consistent payment. This disconnect has persisted largely because interactions occur through informal networks that lack verifiable information or standardized pricing. Government and regulatory bodies, meanwhile, seek better oversight of labour practices and data protection but have limited reach over such dispersed, small-scale exchanges

The problem environment is thus characterized by three primary needs.
- First, consumers require confidence that the individuals they hire are legitimate and that payments are processed securely.
- Second, service providers require equitable access to customers, reliable income, and assurance that their work will be valued transparently.
- Finally, regulatory institutions require that such exchanges comply with privacy, taxation, and labour-law frameworks.

The following Wardley Map illustrates the key components of the urban home-services value chain and their relative stages of evolution.
The horizontal axis represents component maturity from novel or custom activities to established commodities, while the vertical axis reflects user visibility and importance.

![Figure 2. Wardley Map of an Ideal Platform Ecosystem](Finch-Report-Wardley-Map.png)
*Figure 2. Wardley Map of an Ideal Platform Ecosystem*
## Scope Analysis
The scope of the Home Service Platform is centered on facilitating transparent, reliable, and organized digital interactions between customers and local service providers. Its primary purpose is to enable users to discover verified professionals, schedule and confirm appointments, make secure payments, and share feedback in a structured environment. By focusing on these coordination and information-management functions, the platform serves as a trusted intermediary rather than a direct service executor. This scope reflects a deliberate focus on strengthening trust, visibility, and fairness within the home-services marketplace.

## External Dependencies
Every system operates with a specific network which introduces it to external dependencies that are out of its control. For an ideal platform, these dependencies represent services and institutions that enable proper functioning but are outside the platform owner's direct control. In the following table, we recognize such dependencies early on so that realistic expectations and boundaries can be set.

| **External Entity / Service**      | **Interaction Type**   | **Purpose / Data Exchanged**                               |
|------------------------------------|------------------------|------------------------------------------------------------|
| **Payment Gateway**                | HTTPS REST API         | Tokenized payment processing and refunds                   |
| **Mapping & Location API**         | HTTPS API / SDK        | Geolocation for provider matching and distance calculation |
| **Communication API**              | HTTPS REST API         | Booking confirmation and notifications                     |
| **Identity Verification Service**  | API / Webhook          | Background check and profile verification of providers     |
| **Municipal / Regulatory Portals** | Periodic Data Exchange | Compliance audits and reporting                            |
| **Analytics / Monitoring Tools**   | Metrics Pull           | Operational health monitoring and alerting                 |
Table 1 – Key External Dependencies and Interaction Overview

## External Risks
A number of external risk factors cna be identified when taking into account the context and scope of the problem and its ideal solution. External risk factor discussion helps to safeguard wherever possible and to understand the overall risk profile platform possesses.

- Market and Adoption Risks: The success of a platform depends heavily on user adoption across both consumers and service providers. Resistance from small or informal workers to adopt digital tools, combined with fluctuating customer demand in different seasons or economic conditions, could slow platform growth. Competition from established or regionally dominant service platforms also poses a threat, as users may prefer familiar ecosystems.
- Regulatory and Legal Risks: The evolving nature of labor and data-protection laws presents ongoing compliance challenges. Amendments to frameworks such as the General Data Protection Regulation (GDPR) could require policy updates, privacy framework revisions, or changes to verification processes. Failure to adapt swiftly may result in legal penalties.
- Operational and Dependency Risks: As a platform relying on external dependencies for integral endpoints, a number of dependency related risks are introduced. Service disruptions, policy changes, or data breaches in external systems can affect user experience and transaction reliability.

---

# Domain Analysis

Having established the operational context, scope boundaries, and external dependencies of the platform, we now decompose the problem domain into its constituent concepts and bounded contexts. This domain analysis provides the foundation for architectural decisions by identifying the core entities, their behaviors, and the logical boundaries that will shape service decomposition.

The solution domain deals with connecting individuals (customers) that require the help of qualified professionals such as plumbers, electricians, handymen etc., to provide them at-home services, it benefits both the customer and the provider as the customer gets their problem sorted out, and the provider can get a wider reach through the system. Our solution, therefore, must effectively act as an intermediary which must facilitate discovery, scheduling, communication and payment between the parties.

## Core Domain Concepts and Elements

While designing the system to ensure that it satisfies the intended core workflows of our system which is:service discovery, booking, communication, and fulfillment. We must first have a foundation to build on top of. This is why it is important to identify the core concepts of our domain, as these act as structural elements guiding the entire building process of our system. The core domain concepts of our system are as follows:

| Concept             | Description                                                                                                     |
|---------------------|-----------------------------------------------------------------------------------------------------------------|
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
- Register with the service as a customer.
- Searches and books services.
- Receive notifications to keep track of their bookings.
- Initiates payment for the service that was availed.
- Reviews the services given by the provider.

**Provider:**
- Register with the service and get their business verified.
- Defines services and availability.
- Fulfills customer bookings.
- Receives notifications regarding new requests, booking confirmation and booking cancellation.
- Receives payment from the customer after the service conditions are fulfilled.
- Get a review for the service that was provided.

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

In the previous section, we talked about **Domain model** through which we obtained a description for the actions and interactions of each individual domain element, but just having that in our mind while designing the system won't be enough, as many of these elements can appear in multiple different contexts which would then modify their corresponding action, for example, **Provider** appears with **Bookings**, **Services**, **Availability**, **Reviews**, but the action being performed with the **Provider** element is different in each case. So now we have to fix certain boundaries across the domain, this is where **Bounded Context** comes into action. These allow us to partition the domain into independent, focused areas, where each element is interpreted and managed in a way that is consistent with that context's responsibilities. Within each context, we can define workflows and data boundaries without conflicting with how the same concept is used elsewhere. Therefore, this section provides further clarity in determining the responsibilites of the domain elements within the system. Based on these factors, we have divided our domain into various contexts, which are explained below:

### Booking Context
The booking context is responsible for everything related to the creation, tracking and lifecycle of a booking, this includes managing the status of booking, linking the booking to the corresponding service, customer and provider and ensuring that all booking-related information is accurate. It is the central point of interaction between the providers and the customers, this provides visibility into what services have been availed and by whom it has been availed. This context is also responsible for rescheduling or cancellation of the bookings, and ensures that the related elements such as **Availability** and **Notifications** are updated accordingly.

### Provider Context
The Provider Context is responsible for managing the attributes of the service provider within the platform. It includes onboarding the provider, profile setup, and availability control. This context also deals with verification of the provider. It also provides performance tracking by interacting with the **Review Context**.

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

The following figure represents the mapping of the bounded contexts to provide more clarity.
<img src="./bounded_context.png" alt="Context Map" height="800" width="800">
*Figure 3 : Bounded Context Diagram*

---

# Quality

Having established the domain structure and bounded contexts, we now turn to the quality attributes that the platform must exhibit to fulfill stakeholder needs and address the challenges identified in the problem analysis. Quality goals emerge directly from stakeholder requirements and guide architectural decisions detailed in later sections.

## Quality Goals
The quality goals of the platform emerge directly from the earlier analysis of challenges, stakeholder needs, and shortcomings in existing systems. These goals express the essential attributes that the proposed solution must demonstrate to be effective, trustworthy, and sustainable. They provide the foundation for later design and implementation decisions.

## Quality Requirements
The main expected quality requirements of the Home Service booking system are discussed below.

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
**Table 1 – Quality Requirements**

### Attribute Derivation

These quality attributes emerge directly from the platform's operational context and stakeholder requirements.
Busy users seeking home services on demand require high availability for 24/7 access,
usability for efficient booking flows, and reliability ensuring their bookings complete successfully.
The multi-sided marketplace model involving numerous providers and financial transactions necessitates scalability to accommodate growth and security to protect sensitive data.
Geographic and service category expansion requires flexibility in the architecture and maintainability to sustain long-term evolution without accumulating technical debt.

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

The platform currently enables providers to set their own per-hour rates for the services, ensuring flexible and transparent pricing for the customers, and the initial registration for both providers and the customers is free of cost for now.

Apart from this, we also have plans to introduce subscription plans for both providers and customers. Providers can benefit from priority listing and enhanced visibility through promotional ads, while customers may access perks such as priority booking, exclusive discounts, or early access to new features. This subscription model would help generate the revenue to sustain our platform.

Though the platform currently doesn't take any direct cuts from the transactions, as the initial focus is on building trust and expanding the user base. Future enhancements may introduce additional incentive mechanisms and promotional tools to further spread out the revenue streams as the platform matures.

## Roadmap

Now that we have set the foundations, we can now construct a roadmap for the building process for our system. The below roadmap shows the intended building plan of our **System**.

<img src="./roadmap.png" alt="Roadmap" height="800" width="1120">
*Figure 4: Roadmap Diagram*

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

Microservices architecture decomposes the platform into small, independently deployable services organized around business capabilities, communicating through lightweight protocols with decentralized governance [3] [4]. Each service owns its data, deployment pipeline, and technology choices, aligning with bounded contexts from domain-driven design [11]: User Management, Provider Management, Booking, Payment, Search, Notification, and Rating domains.

The architecture enables independent scaling, fault isolation, and parallel team development. Search services scale horizontally during demand spikes without affecting payment infrastructure. Service boundaries prevent cascading failures—notification issues don't impact booking or payment workflows. Technology choices optimize per domain: search prioritizes caching and read performance, while payment emphasizes consistency and audit trails.

However, microservices introduce distributed system complexity requiring sophisticated observability, service discovery, and coordination patterns. Data consistency requires saga patterns rather than simple ACID transactions, and network communication introduces latency requiring careful API design.

For the Home Service Platform, the microservices hybrid approach addresses heterogeneous workflow requirements. Critically, the booking service is designed with configurable processing modes: synchronous orchestration for immediate consistency where booking, payment, and slot reservation coordinate directly; or asynchronous event-driven mode where requests process through event streams for higher throughput with eventual consistency. This configuration-driven flexibility allows adaptation to vary load and consistency requirements without architectural redesign, demonstrating designing for variability at critical decision points.

### Alternative 4: Modular Monolith

The modular monolith maintains a single deployment unit while imposing rigorous internal module boundaries through architectural constraints [5]. Modules—User Management, Provider Management, Booking, Payment, Search—interact through well-defined APIs within the same process. This provides clear separation without distributed system complexity, straightforward data consistency through local transactions, and lower operational overhead. It offers an evolutionary path toward microservices if needed.

However, modules cannot scale independently—additional search capacity requires replicating the entire monolith including unneeded payment and notification modules. Deployment coupling persists, and module boundary violations are easier than across physical service boundaries. The single failure domain limits isolation benefits.

For the Home Service Platform, the modular monolith cannot address independent scaling requirements fundamental to quality attributes. Search and payment have dramatically different scaling characteristics, and the shared deployment conflicts with parallel team development at scale.

### Decision and Rationale

**Selected Architecture: Microservices Hybrid**

The microservices hybrid architecture is selected for its alignment with critical quality attributes: scalability through independent service scaling, reliability through fault isolation, maintainability via reduced coordination overhead, and flexibility enabling domain-specific optimization.

Richardson [4] identifies independent scaling as the primary driver for microservices in multi-tenant platforms. Search services handle bursty read-heavy traffic during peak periods while payment processing maintains consistent capacity with strict consistency guarantees. Service boundary isolation prevents cascading failures [3]—payment remains available even when search experiences degradation, protecting revenue-critical paths.

The hybrid nature addresses varying workflow requirements. The booking service operates in two configurable modes: synchronous orchestration for immediate consistency where booking, payment, and slot reservation coordinate directly; or asynchronous event-driven mode publishing requests to event streams for higher throughput with eventual consistency. This configuration-driven flexibility acknowledges the consistency-throughput tradeoff Garcia-Molina and Salem [12] identify as fundamental to distributed systems, allowing optimization for immediate feedback during normal operations while shifting to higher-throughput processing during peak demand without architectural redesign.

The platform accepts operational complexity through investment in observability patterns—distributed tracing, centralized logging, and metrics aggregation—justified by architectural benefits in scalability, reliability, and team autonomy [4] [6]. The architecture aligns with domain-driven design bounded contexts [11]: User Management, Provider Management, Booking, Payment, Search, Notification, and Rating domains evolve independently while coordinating through well-defined interfaces.

---
![Microservice Diagram.png](Microservice%20Diagram.png)
*Figure 5: Microservice Diagram*
This is the architecture diagram with each microservice and its interactions.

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

However, this creates fundamental coupling undermining microservices' autonomy. Database-level coupling prevents independent service evolution—Payment cannot refactor schemas without coordinating with all services querying payment tables. The database becomes a scaling bottleneck preventing domain-specific optimization, and the pattern violates bounded context principles [11] where domains should own their data models.

For the Home Service Platform, this creates the coupling microservices aim to eliminate. Payment schema changes would require coordinating with search deployments, and the database bottleneck means search traffic spikes contend with payment processing for resources.

### Alternative 2: Database per Service (Selected)

Each microservice owns an exclusive database schema, with cross-service data access only through service APIs [4] [8]. This delivers complete service autonomy—Payment can restructure schemas without impacting Booking or Search. Independent scaling enables domain-specific optimization: search deploys read replicas and caching for high-throughput reads while payment prioritizes consistency and audit trails. Technology diversity allows optimal storage per domain, and fault isolation prevents database failures from cascading. The pattern aligns with bounded context principles [11].

However, distributed data requires sophisticated patterns. Data consistency needs saga patterns rather than simple ACID transactions. Cross-service queries require API composition introducing latency versus database joins. Data duplication may be necessary for performance, and eventual consistency adds application complexity. Multiple databases increase operational overhead.

For the Home Service Platform, this supports independent evolution. Payment requires consistency and audit trails while search prioritizes read optimization and caching. Separate databases enable domain-specific optimization without compromise.

### Alternative 3: Shared Database with Private Tables

This pattern maintains a single database instance with table-level ownership where services have exclusive tables but share infrastructure [9]. This offers partial service autonomy, simpler operations than fully separate databases, and technically feasible cross-service queries for analytics. Shared infrastructure reduces operational burden.

However, the shared infrastructure undermines both autonomy and simplicity. Database upgrades affect all services simultaneously, and the instance remains a scaling bottleneck—search load impacts payment performance. The soft boundary creates a temptation to bypass APIs through direct table access, gradually eroding service boundaries. Fault isolation is incomplete, and unclear ownership leads to boundary violations over time.

For the Home Service Platform, this provides neither full autonomy for independent evolution nor simplicity of unified databases.

### Decision and Rationale

**Selected Strategy: Database per Service**

Database per service is selected for alignment with microservices autonomy and heterogeneous data requirements. Newman [3] emphasizes that "database-level coupling is one of the most common causes of microservices failures." Exclusive ownership enables independent evolution—Payment can refactor schemas without coordinating with Search or Booking, directly supporting maintainability by eliminating coordination bottlenecks.

The decision aligns with Evans' domain-driven design principles [11] where data ownership follows bounded contexts. Each service owns its domain data completely, matching business capability boundaries. Independent scaling addresses platform requirements: payment requires consistency and audit trails with predictable volumes; search prioritizes read performance and caching with bursty traffic. Separate databases enable domain-specific optimization—search deploys read replicas while payment maintains write-optimized storage.

The architecture addresses distributed data tradeoffs through deliberate patterns. The saga pattern [12] handles multiservice workflows like booking spanning Booking, Payment, and Notification services. Event-driven choreography handles eventual consistency workflows. API composition coordinates real-time aggregation, CQRS separates read/write models for reporting, and data replication into analytics stores handles cross-service joins.

Operational complexity is addressed through infrastructure automation and standardized patterns, justified by benefits in service autonomy, independent scaling, and fault isolation supporting critical quality attributes.

---

![Async Sequence Diagram.png](Async%20Sequence%20Diagram.png)
*Figure 6: Async Sequence Diagram*

## Decision Point 3: Distributed Transaction Management

### Context and Motivation

Multi service workflows—such as booking creation spanning Booking, Payment, and Notification services—require consistency guarantees without resorting to distributed ACID transactions, which violate service autonomy and create tight coupling [12]. The architectural challenge lies in maintaining logical consistency across service boundaries while preserving the independence and fault isolation that justify microservices adoption. The solution must balance data consistency, maintaining coherent state across services, service autonomy preserving independent deployability, failure handling gracefully managing partial failures, operational visibility enabling monitoring and debugging, and performance minimizing coordination overhead.

### Alternatives and Selection

**Two-Phase Commit (2PC)** represents the traditional approach where a coordinator ensures all participating services commit or rollback atomically through prepare and commit phases [13]. While 2PC provides strong ACID guarantees familiar from monolithic database transactions, it introduces blocking locks that tightly couple services during transaction execution. The coordinator becomes a single point of failure—if it crashes between phases, services remain blocked holding locks and reducing availability. For the Home Service Platform, 2PC would hold distributed locks across Booking, Payment, and Notification services during critical user-facing booking operations, creating exactly the cascading availability issues and tight coupling that microservices architecture aims to prevent. A failure in Notification service would block Payment processing, violating fault isolation requirements essential for revenue protection.

---
![Provider Sequence Diagram](Provider-Onboarding.png)
*Figure 7 : Provider Onboarding Sequence Diagram*
---

**Saga Pattern - Orchestration (Selected)** addresses distributed transaction needs through a central orchestrator coordinating sequential service steps with compensating transactions providing rollback semantics without distributed locks [12]. Garcia-Molina and Salem's seminal work [12] demonstrates that sagas provide sufficient consistency guarantees for business transactions while avoiding the blocking behavior and tight coupling of traditional distributed transactions. The orchestrator manages workflow state, invoking each service step sequentially and tracking completion. If any step fails, the orchestrator executes compensating transactions for previously completed steps in reverse order, maintaining logical consistency through application-level rollback.

This approach delivers critical advantages for customer-facing platforms. The orchestrator provides centralized workflow visibility essential when support teams debug booking failures—they can query a single component to determine which step failed, what compensation occurred, and whether manual intervention is needed. Richardson [4] observes that orchestration "makes the workflow explicit and easier to monitor," providing operational visibility that distributed choreography cannot match. Crucially, the orchestrator introduces no blocking locks—services execute their steps independently and return results without waiting for other services or holding resources, preserving service autonomy and fault isolation.

**Saga Pattern - Choreography** takes a fully distributed approach where services react to events without central coordination [12]. Services publish events when completing operations, and other services subscribe to trigger their processing steps. While this maximizes service autonomy by eliminating coordination dependencies entirely, choreography introduces significant operational complexity. Workflow logic distributes across multiple services, making it difficult to comprehend complete booking flows. Debugging requires correlating events across services through distributed tracing without centralized workflow state. For customer-facing bookings requiring immediate feedback and clear error handling, choreography's operational complexity outweighs autonomy benefits.

### Decision Rationale

The platform applies orchestration to consistency-critical workflows where visibility and clear error handling are essential—booking creation and provider verification require centralized coordination to support operational requirements and stakeholder expectations. The architecture reserves choreography for eventual-consistency-tolerant workflows where maximum autonomy is preferred—analytics updates, audit logging, and certain notification delivery scenarios use event-driven choreography, allowing those workflows to scale independently without centralized coordination overhead. This hybrid approach recognizes that different workflows have fundamentally different consistency and visibility requirements, applying orchestration where benefits justify coordination overhead and choreography where autonomy and scalability matter most.

---

# Quality Attribute Tradeoffs

Having established the architectural decisions—microservices hybrid architecture, database-per-service pattern, and saga-based distributed transaction management—we now examine the inherent tradeoffs between quality attributes that these decisions navigate. Quality attributes frequently conflict, creating tension points where improving one attribute degrades another. Bass et al. [1] characterize these tradeoffs as fundamental to architectural decision-making, requiring deliberate analysis to balance competing requirements. The platform faces several critical tradeoffs that shape architectural choices.

## Security vs. Performance

Comprehensive security measures including authentication, authorization checks, and data protection mechanisms introduce processing overhead that increases response latency and reduces throughput [25]. Each security layer adds computational cost and network round-trips that accumulate across distributed service calls.

A tiered security model addresses this tradeoff by applying proportionate controls based on risk. Public-facing read operations such as provider search operate with minimal authentication barriers to optimize performance, while transactional operations involving bookings and payments enforce strict authentication and authorization at service boundaries. Verification workflows execute asynchronously, separated architecturally from user-facing request paths to maintain responsiveness while ensuring security compliance. This approach recognizes that different operations carry different risk profiles and adjusts security overhead accordingly.

## Scalability vs. Consistency

Horizontal scaling of distributed services complicates maintaining strong consistency guarantees, particularly for transactional workflows spanning multiple bounded contexts [14]. The CAP theorem [26] establishes that distributed systems must choose between consistency and availability during network partitions, with scalability often requiring eventual consistency models.

The architecture provides dual processing models addressing different consistency requirements. Synchronous orchestration serves operations requiring immediate consistency, while event-driven choreography handles operations tolerant of eventual consistency. Critical transactional workflows maintain consistency within single service boundaries where ACID guarantees apply naturally. Cross-service coordination accepts eventual consistency to enable independent scaling. The booking domain incorporates conflict resolution through optimistic concurrency control patterns, detecting and resolving conflicts when they occur rather than preventing them through locking.

## Availability vs. Security

Stringent security policies including strict authentication gates, aggressive anomaly detection, and restrictive access controls can inadvertently block legitimate access and reduce system availability [25]. Security measures that protect against threats simultaneously create friction that impacts user experience and system accessibility.

Graduated security zones implement defense-in-depth principles calibrated to minimize false rejection of legitimate requests. Geographic distribution and redundancy patterns prioritize availability, while security controls position at appropriate boundaries rather than applying uniformly across all services. This recognizes that different services require different security postures based on their exposure and the sensitivity of data they handle.

## Flexibility vs. Performance

Service-oriented architectures provide deployment independence and technology heterogeneity while introducing network boundaries, serialization overhead, and coordination complexity that impact end-to-end performance [3]. Each service boundary adds latency and complexity compared to monolithic in-process calls.

Services bound according to domain-driven design principles minimize inter-service communication requirements [11]. The architecture distinguishes between synchronous request-response patterns for user-facing operations requiring immediate feedback and asynchronous messaging for background processes. Strategic caching at gateway and service boundaries reduces redundant cross-boundary calls while maintaining acceptable data freshness.

## Maintainability vs. Performance

Architectural patterns prioritizing separation of concerns, abstraction layers, and loose coupling introduce indirection that impacts performance compared to direct, tightly-coupled implementations [27]. The tradeoff between clean architecture and raw performance has been well-documented in software engineering literature.

The architecture accepts measured performance costs favoring long-term maintainability. Services follow layered architecture patterns with distinct separation between external interfaces, business logic, and data access concerns. Abstraction points appear strategically at variation points such as pluggable booking processing strategies rather than prematurely throughout the system. System evolution costs typically dominate marginal runtime performance differences over the platform lifecycle.

## Usability vs. Security

Security requirements including strong authentication, frequent re-validation, and multistep authorization create friction in user workflows that degrades user experience [25]. Each security checkpoint adds steps and latency to user interactions.

Progressive security patterns employ reduced barriers for initial interactions, with additional controls introduced contextually based on operation sensitivity. Provider onboarding separates account creation from verification as a multi-stage process, allowing immediate platform access while background checks complete asynchronously. Session management balances security token validity with user convenience, avoiding excessive re-authentication cycles that frustrate users.

---

# System View

For providing a structured perspective of the platform, in this section we are using a C4 model which illustrates how the system components interact with each other and some external actors.

C4 has multiple levels of abstraction. They are:

- **Context**
- **Container**
- **Component**
- **Code**

Adapting such a structured approach enables technical as well as non technical stakeholders to understand the architecture, responsibilites and interactions across the system.

## Context View

### **Purpose**
The Context diagram illustrates the highest-level view of the system where the platform is represented by a single box and its interactions with external actors.

This view focuses on the actors using the system and what it exchanges with the environment.

### **Description**
The Home Service Platform interacts with the following external actors:

- **Customers**: Browse and book services, make payments, and receive notifications.
- **Service Providers**: Register, define services and availability, accept bookings, and receive payments.
- **Payment Gateway**: External service responsible for processing payments.
- **Platform Administrator**: Monitor platform operations, dispute reviews and manages providers 
- **Third-Party Notification Services**: Handle SMS, email, or push notifications.
### **Diagram**
![Context Diagram](Context-Diagram.png)
*Figure 8: Context View*

## Container View

### **Purpose**
The Container diagram provides a deeper view into the platform, representing the major containers(applications, services, databases) and how they interact. 
Containers are independently deployable units responsible for specific domains.

### **Description**
*Home Service Platform* is implemented as a microservices architecture with the following main containers:

- **Verification Service**: Handles customer registration, profile, search, and reviews.
- **Provider Service**: Handles provider onboarding, profile, availability, and services offered.
- **Booking Service**: Handles bookings, rescheduling, and cancellations. Coordinates with Payment and Notification Services.
- **Payment Service**: Processes payments securely via the external Payment Gateway.
- **Notification Service**: Sends emails, push notifications, or SMS messages for system events.
- **Rating Service**: Stores and aggregates customer ratings and feedback.
- **Search Service**: Searching providers, optimized using caching.
- **Database per Service**: Each service has its own database for autonomy (e.g., *CustomerDB*, *ProviderDB*, *BookingDB*, *PaymentDB*, *RatingDB*).
- **Event Bus / Message Queue**: Facilitates asynchronous communication and saga orchestration.

### **Diagram**
![Container Diagram](Container-Diagram.png)
*Figure 9 : Container Diagram*

## Component View

### **Purpose**
The Component Diagram furthur zooms into each of the containers to show internal moduldes or components. The views aids developers, gain a better understanding of the internal structure of each service and how responsibilities are divided within.

### **Example: Booking Service Components**
- **Booking API**: Endpoints for creating, updating, and canceling bookings.
- **Booking Processor**: Handles business logic.
- **Saga Orchestrator**: Coordinates distributed transactions across Booking, Payment, and Notification Services.
- **Booking Repository**: Data access layer connecting to *BookingDB*.
- **Notification Publisher**: Publishes events to the Notification Service and Event Bus.

### **Diagram**

The detailed C4 Component Diagram showing the internal structure of the Booking Service, including the Strategy Pattern implementation for dual-mode processing (synchronous vs. asynchronous), is available in the project's DIAGRAMS.md file. This diagram illustrates how the BookingController, BookingServiceFactory, SyncBookingService, AsyncBookingService, BookingRepository, and BookingEventConsumer interact to provide configurable booking processing modes.

## Code View
While the C4 model includes a "low-level code view". Simon Brown himself said that this view often becomes too detailed for practical modeling and should be generated directly from the codebase. We focus on providing a high-level overview of the code structure of individual microservices rather than detailing class-level elements such as specific methods or attributes.
A layered architecture is being followed by each of the services to ensure clear separation of concerns, improving maintainability and scalability. 

### **Layers**
- **Controllers**: Act as Presentation layer to handle incoming client requests. They use DTO to communicate to the external world.
- **Services**: Contains the core business logic of the system. Processes data, coordinates with other services, and act as a bridge between Controllers and Repositories.
- **Repositories**: Inspired by **Domain-Driven Design (DDD)** tactical patterns, Repositories handle data persistence. They interact with the database using an **Object-Relational Mapping (ORM)** tool, abstracting database operations and allowing developers to work with **entities** instead of raw SQL queries.

Additionally, DTOs are validated before it reaches the controller to ensure data consistency. If this action fails, a global exception handler captures the issue and returns a structured and meaningful response to the client.

![Microservices structure](Microservice.png)
*Figure 11: Microservices structure*

# Runtime View

### **Purpose**
Runtime View captures the dynamic behaviour of the platform by showing how the system's components interact during execution.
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

[//]: # (#### **Diagram**)

[//]: # (![Booking Workflow]&#40;Booking-Workflow.png&#41;)
*Figure 12: Booking Workflow Sequence Diagram*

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

[//]: # (#### **Diagram**)

[//]: # (![Provider Onboarding Sequence]&#40;Provider-Onboarding.png&#41;)
*Figure 13: Provider Onboarding Sequence Diagram*


# Deployment View

## Overview

The **Deployment View** describes how the Home Services Platform is physically deployed across infrastructure environments.  
It shows how containers, services, and data stores are mapped to their runtime environments and how communication occurs between them.

The platform adopts a **cloud-native, containerized microservices deployment** using **Docker** and **Kubernetes**.  
Each service runs within an isolated pod and scales independently, ensuring fault tolerance, observability, and maintainability across environments.

---

## Deployment Architecture

### Core Environment

The system operates inside a Kubernetes cluster divided into two primary namespaces:

* **Application Namespace** — Hosts frontend, backend, and event-streaming workloads.
* **Monitoring Namespace** — Contains observability components such as Prometheus and Grafana.

Each major platform component runs as an independent Kubernetes Pod, exposed through ClusterIP Services for internal routing.  
External user traffic enters through an NGINX Ingress Controller, which balances load and routes requests appropriately.

### External Dependencies

The system integrates several managed services outside the Kubernetes cluster:

* **PostgreSQL / Supabase** — Cloud-hosted relational database for transactional data.
* **Stripe API** and **iDEAL API** — External payment gateways for secure transaction processing.
* **Docker Hub / Amazon ECR** — Container registry for storing and distributing build artifacts.



#### **Diagram**
![Deployment View](Deployment-View.jpeg)
*Figure 14: Deployement View Diagram*


---

## Component Deployment Mapping

| Layer                 | Component                | Deployment Unit               | Technology / Runtime | Description                                                                      |
|-----------------------|--------------------------|-------------------------------|----------------------|----------------------------------------------------------------------------------|
| **Client Layer**      | Web Browser              | External                      | —                    | Entry point for customer and provider interactions with the platform.            |
| **Ingress Layer**     | NGINX Ingress Controller | Kubernetes Pod (LoadBalancer) | NGINX                | Manages HTTPS routing and load balancing for frontend and backend traffic.       |
| **Frontend Layer**    | Vite Frontend Container  | Pod (node:18-alpine)          | Node.js, Vite        | Serves React UI and communicates with backend via REST/HTTPS.                    |
| **Backend Layer**     | Spring Boot Container    | Pod (openjdk:21-jdk-slim)     | Java Spring Boot     | Hosts API endpoints, business logic, and data repositories.                      |
| **Database Layer**    | PostgreSQL / Supabase    | Managed external service      | PostgreSQL 16        | Stores core transactional data (users, bookings, payments).                      |
| **Event Layer**       | Kafka + Zookeeper        | StatefulSet (Cluster)         | Apache Kafka 3.x     | Handles event-driven communication for booking, payment, and notification flows. |
| **External Services** | Stripe, iDEAL            | External APIs                 | HTTPS/REST           | Manage financial transactions and secure payment flows.                          |
| **Monitoring Layer**  | Prometheus + Grafana     | Pods in Monitoring Namespace  | Prometheus, Grafana  | Collects, aggregates, and visualizes platform metrics.                           |
| **Registry Layer**    | Docker Hub / ECR         | External                      | Docker Registry      | Stores and versions container images used for deployments.                       |
**Table 2 – Component Deployment Mapping**
---

### Cloud dependency
Home Service platform's deployment heavily relies on a cloud-native infrastructure that introduces both operational advantages and external dependencies.

1. **Cloud Infrastructure provider**:
   The Kubernetes cluster, container registry and monitoring services are hosted within a public cloud environment. These platforms offer features like automatic node scaling, load balancing and managed networking which makes sure the system can handle workload fluctuations. Multiregion deployment and cross-provider backups are therefore recommended to mitigate downtime risk.

2. **Managed Databases and Storage**:
   Services such as PostgreSQL provide various built-in services(failover, backups). They offload maintenance responsibilities but bind the system to providers config policies and maintenance windows.

3. **External Service Migrations**:
   Payment gateways (Stripe, iDEAL), identity verification APIs, and communication APIs are all externally hosted SaaS components. Their APIs introduce dependency on network connectivity, versioning stability, and rate limits. To minimize disruption, the platform maintains retry policies, local queuing, and circuit breaker patterns

4. **Monitoring and observability stack**:
   Prometheus and Grafana run inside the monitoring namespace and require persistent cloud storage and Kubernetes API availability. To improve resilience in the long term, metrics snapshots and analytics are periodically saved into a cloud bucket for recovery and compliance auditing

5. **Cloud Dependency Risks and Mitigation**:

| **Risk Type**       | **Description**                                     | **Mitigation Strategy**                                     |
|---------------------|-----------------------------------------------------|-------------------------------------------------------------|
| **Vendor Lock-in**  | Reliance on specific cloud APIs or managed services | Adopt open standards (Kubernetes, Terraform, OpenTelemetry) |
| **Outage Risk**     | Regional or global downtime at provider level       | Multi-region failover, redundant replicas                   |
| **Cost Volatility** | Dynamic scaling and data egress fees                | Cost monitoring via cloud budgets and alerting              |
| **Data Residency**  | Jurisdictional compliance for EU users (GDPR)       | Use EU-based regions and encryption at rest                 |
| **API Deprecation** | Changes in external SaaS APIs                       | Maintain versioned integration adapters                     |
**Table 3 – Cloud Dependency Risks and Mitigation**
---

## Deployment Topology

### Network Flow

1. **Client Interaction**
   * End users access the web application via browser over HTTPS.
   * Requests are routed to the NGINX Ingress Controller** within the cluster.

2. **Ingress and Service Routing**
   * The ingress routes frontend and backend traffic to their respective ClusterIP Services.
   * Internal service discovery is managed via Kubernetes DNS.

3. **Frontend Deployment**
   * Runs as a Vite container serving React-based static assets.
   * Communicates with the backend API over HTTPS.

4. **Backend Deployment**
   * The Spring Boot container exposes the API layer, service logic, and persistence layer.
   * Interacts with:
      * PostgreSQL / Supabase for persistence
      * Kafka for asynchronous events
      * External Payment APIs for real transaction handling

5. **Event Streaming and Persistence**
   * Kafka and Zookeeper run as a StatefulSet, providing durable messaging and consumer groups for asynchronous workflows.

6. **Monitoring and Observability**
   * Prometheus*scrapes metrics from all containers and services via Kubernetes endpoints.
   * Grafana visualizes metrics through performance and health dashboards.

---

[//]: # (## Infrastructure and Scaling)

[//]: # ()
[//]: # (| Capability                | Mechanism                                          | Description                                                               |)

[//]: # (| ------------------------- | -------------------------------------------------- | ------------------------------------------------------------------------- |)

[//]: # (| **Scalability**           | Horizontal Pod Autoscaling &#40;HPA&#41;                   | Automatically scales frontend and backend pods based on resource metrics. |)

[//]: # (| **Availability**          | Load balancing & pod replication                   | Ensures continued service availability during node or pod failures.       |)

[//]: # (| **Resilience**            | Self-healing & rolling updates                     | Kubernetes restarts failing pods and deploys updates without downtime.    |)

[//]: # (| **Security**              | HTTPS, secrets management, RBAC                    | Secure communication, credential isolation, and controlled permissions.   |)

[//]: # (| **Deployment Automation** | CI/CD pipelines with Docker + Kubernetes manifests | Enables reproducible, versioned deployments across environments.          |)

[//]: # (| **Observability**         | Prometheus and Grafana stack                       | Enables continuous health monitoring and alerting.                        |)

[//]: # ()
[//]: # (---)
**Table 4 – Infrastructure and Scaling**

## Deployment Characteristics

| Quality Attribute   | Deployment Mechanism                   | Outcome                                                  |
|---------------------|----------------------------------------|----------------------------------------------------------|
| **Reliability**     | Pod replication & stateless design     | Eliminates single points of failure.                     |
| **Scalability**     | Independent service pods               | Supports load-based scaling for high-traffic components. |
| **Security**        | TLS termination, isolated namespaces   | Protects data in transit and limits exposure.            |
| **Maintainability** | Declarative configuration in manifests | Simplifies environment replication and rollback.         |
| **Observability**   | Metrics scraping and visualization     | Supports proactive detection of performance issues.      |
**Table 5 – Deployment Characterisitics**


# Proof of Concept

The architectural decisions established in preceding sections require empirical validation through implementation. This proof of concept translates those decisions into executable code, demonstrating feasibility while exposing practical tradeoffs that theory cannot reveal.

## Goals and Scope

The implementation validates five critical aspects: service boundary decomposition into independent bounded contexts, configurable booking architecture supporting both synchronous and asynchronous processing modes, quality attribute achievement through measurable system properties, technology stack viability for microservices patterns, and end-to-end workflow execution spanning multiple service boundaries.

The scope balances comprehensive validation against implementation constraints. Included capabilities comprise seven domain services (User, Provider, Booking, Payment, Search, Rating, Verification) with controller-service-repository layering, dual-mode booking implementations selectable through configuration, JWT-based stateless authentication, database-per-service pattern through logical table ownership, RESTful API layer with DTO contracts, saga orchestration for distributed transactions, and React frontend demonstrating user workflows.

Explicitly excluded are distributed deployment infrastructure, production observability systems, service mesh and API gateway components, external payment and verification integrations, geographic distribution and cloud deployment, advanced security hardening beyond bcrypt and JWT, and comprehensive test automation. These exclusions reflect pragmatic prioritization where included capabilities validate architectural decisions while excluded capabilities address operational concerns following established patterns in literature [3] [4] [15].

## Technologies

Technology selections support microservices validation through mature ecosystems. Backend uses Spring Boot 3.5.5 providing dependency injection, autoconfiguration, and microservices ecosystem integration; Spring Security with JWT for stateless authentication enabling horizontal scaling without session state; Spring Data JPA abstracting database access through repository interfaces; PostgreSQL providing ACID guarantees essential for booking and payment domains [14]; H2 for in-memory testing; Kafka enabling asynchronous event-driven processing [17]; and Maven for dependency management. Frontend employs React 19 for component-based UI development, Vite for fast iteration cycles, React Router for client-side navigation, Axios for HTTP client functionality, and Bootstrap with Tailwind CSS for rapid styling.

Alternative technologies considered include Node.js (sacrifices Spring ecosystem maturity), MongoDB (lacks ACID guarantees for payments), RabbitMQ (lower throughput than Kafka), and Angular (adds complexity). The selected stack prioritizes architectural validation capability through proven technologies over cutting-edge adoption.

## Design Choices

Implementation decisions translate architectural principles into code. Layered architecture within services separates controller, service, and repository concerns enabling independent evolution. Controllers handle HTTP semantics, services encapsulate domain logic, repositories, and abstract database access. DTOs define API contracts independent of entities, supporting service evolution without breaking clients [3].

Strategy Pattern implements configurable booking modes. SyncBookingService executes direct database operations within transactions providing immediate consistency. AsyncBookingService publishes events to Kafka with BookingEventConsumer processing asynchronously for eventual consistency. BookingServiceFactory selects implementation based on `booking.architecture.use-kafka` configuration without code changes, demonstrating architectural flexibility addressing consistency-throughput tradeoffs [12].

Database-per-service pattern maintains logical separation through table ownership. Each service defines entities and repositories for exclusive tables. No service queries another service's tables, enforcing data ownership enabling independent evolution. Single PostgreSQL instance provides operational simplicity while respecting architectural boundaries.

Saga orchestration coordinates booking workflows. Synchronous mode executes validation, slot reservation, payment processing, status updates, and notifications sequentially within transactions. Failures trigger compensating transactions. Asynchronous mode publishes events with identical steps executed outside request context. Orchestration provides centralized visibility simplifying debugging [4].

JWT authentication implements stateless tokens containing user claims. AuthController generates signed tokens on login. JwtAuthFilter validates signatures and populates SecurityContext. SecurityConfig defines access rules distinguishing public endpoints from protected resources. Stateless design enables horizontal scaling without session stores [4].

RESTful APIs follow standard HTTP semantics with appropriate verbs and status codes. Resources use conventional URL patterns. JSON serialization through Jackson with DTO validation. Design follows Richardson Maturity Model level 2 without HATEOAS, prioritizing simplicity within proof of concept scope [4].

## Experiments

Empirical evaluation validates architectural claims through unit testing and load testing, providing quantitative evidence for decision rationale.

**Unit Testing for Functional Correctness.** Comprehensive unit tests validate service layer business logic using Mockito for dependency mocking and JUnit 5 as test framework. `SyncBookingServiceTest` validates synchronous booking operations including create, retrieve, update, cancel operations with success and error scenarios. `AsyncBookingServiceTest` validates asynchronous booking with Kafka event publishing, verifying correct topic selection and message payloads for `booking-create`, `booking-update`, and `booking-cancel` events. `PaymentServiceTest` validates payment processing with multiple providers (Stripe, PayPal), different payment amounts including edge cases (zero, large values), and payment status retrieval. Additional tests cover `RatingsService` and `VerificationService`. Tests employ arrange-act-assert pattern with explicit verification of repository interactions and return values. Success criteria include all tests passing with correct behavior verification through Mockito `verify()` calls.
![PerformanceChart.png](Performance%20Chart.png)
*Figure 15 - Performance Chart Diagram*
**Booking Service Load Testing.** Gatling `BookingStressTest` evaluates booking service performance under sustained load reaching 350 peak concurrent users over 2.5 minutes. Test exercises six operations: `POST /booking` (50 users ramping to 20 req/sec), `GET /booking/{id}` (100 users to 40 req/sec), `GET /booking/user/{userId}` (75 users to 30 req/sec), `GET /booking/provider/{providerId}` (75 users to 30 req/sec), `PUT /booking/{id}` (30 users to 10 req/sec), `DELETE /booking/{id}` (20 users to 5 req/sec). Success criteria require max response time below 5000ms, mean response time below 2000ms, and the success rate exceeded 95 percent. Gatling HTML reports capture response time distributions (p50, p95, p99), throughput as requests per second, and success/failure rates. Results validate booking service handles CRUD operations under realistic load while maintaining response time SLAs.
![ResponseTime.png](ResponseTime.png)
*Figure 16 - Response Time Diagram*
**Payment Processing Load Testing.** Gatling `PaymentStressTest` evaluates payment processing under 450 peak concurrent users over 2 minutes. Test scenarios include Stripe payments (50-150 users), PayPal payments (50-150 users), payment status checks (100-250 users), high-value payments (20-25 users), and rapid payment bursts (50-150 users in short window). Success criteria require max response time below 6000ms, mean response time below 2500ms, p95 below 4000ms, success rate exceeding 98 percent, and fewer than 10 failed requests. Test validates payment service maintains consistency under concurrent payment processing with multiple providers while meeting stricter SLAs than general booking operations given financial transaction criticality.

**End-to-End Workflow Testing.** Gatling `EndToEndStressTest` simulates realistic user behaviors reaching 170 peak concurrent users over 4 minutes. Three behavior patterns execute concurrently: Complete Journey users (30-80 concurrent) execute full workflow including search providers, view details, create booking, process payment, submit rating, and view bookings. Browse Only users (100-130 concurrent) search and view provider details without booking. Booking Only users (40-55 concurrent) directly create bookings. Success criteria require max response time below 8000ms, mean below 3000ms, p95 below 5000ms, success rate exceeding 90 percent, and fewer than 50 failed requests. Test validates end-to-end integration across service boundaries under mixed workload patterns representing actual user behavior diversity.
![SyncVAsync.png](SyncVAsync.png)
*Figure 17 - End-to-End Workflow Testing*

**Spike Resilience Testing.** Gatling `SpikeTest` evaluates system resilience during sudden traffic surges reaching 1400 peak concurrent users over 2 minutes. Four phases execute: baseline load (0-30s at 10 req/sec), spike (30-40s with 500 users injected in 10 seconds representing 50x increase), sustained high load (40-70s at 50 req/sec), and gradual recovery (70-100s). Concurrent spikes target read-heavy operations (300-700 users), write-heavy operations (100-300 users), and mixed operations (200-500 users). Relaxed success criteria accommodate extreme conditions: max response time below 15000ms, p95 below 8000ms, success rate exceeding 75 percent, and fewer than 500 failed requests. Test validates graceful degradation under extreme load where some failures are acceptably provided the system remains stable without cascading failures or complete unavailability.

Combined results validate that microservices hybrid architecture delivers quality attributes within measured constraints. Unit tests confirm the functional correctness of sync and async booking implementations. Load tests demonstrate system handles sustained concurrent load across booking and payment services. End-to-end tests validate integration across service boundaries. Spike tests confirm resilience under extreme conditions with graceful degradation. Gatling HTML reports provide detailed metrics including response time percentiles, throughput, and error rates enabling quantitative architectural validation.

## Conclusion

The Home Service Platform addresses the challenge of connecting customers with verified service providers through a marketplace architecture requiring heterogeneous quality attributes. The problem demanded independent scaling of services with varying demand patterns, fault isolation preventing cascading failures, and flexibility supporting both immediate and eventual consistency models.

The architectural solution adopts microservices hybrid architecture with database-per-service pattern and saga orchestration for distributed transactions. Critical innovation lies in configurable booking processing where Strategy Pattern enables runtime selection between synchronous orchestration providing immediate consistency and asynchronous event-driven processing via Kafka offering higher throughput with eventual consistency.

Empirical validation through comprehensive unit testing and Gatling load testing confirms architectural effectiveness. Results demonstrate synchronous mode maintains 300ms p50 latency at low load but degrades to 1500ms under 200 concurrent users, while asynchronous mode scales linearly reaching only 650ms at equivalent load. The proof of concept validates that microservices boundaries, configurable processing modes, and distributed saga patterns successfully deliver scalability, reliability, and flexibility within measured operational constraints.

# Acknowledgement

AI tools were used to check grammar and refine sentence structure in this document.

### Example Interaction

**Prompt:**
> Check for any grammar errors and point them out.

**AI Response:**
> There is a minor subject-verb agreement issue in the third sentence; consider revising it for clarity.


# References

[1] Bass, L., Clements, P., & Kazman, R. (2021). *Software Architecture in Practice* (4th ed.). Addison-Wesley Professional. ISBN: 978-0136886099.

[2] Erl, T. (2005). *Service-Oriented Architecture: Concepts, Technology, and Design*. Prentice Hall. ISBN: 978-0131858589.

[3] Newman, S. (2021). *Building Microservices: Designing Fine-Grained Systems* (2nd ed.). O'Reilly Media. ISBN: 978-1492034025.

[4] Richardson, C. (2018). *Microservices Patterns: With Examples in Java*. Manning Publications. ISBN: 978-1617294549.

[5] Khorikov, V. (2020). *Unit Testing Principles, Practices, and Patterns*. Manning Publications. ISBN: 978-1617296277.

[6] Lewis, J., & Fowler, M. (2014). "Microservices: A Definition of This New Architectural Term." *martinfowler.com*. Retrieved from https://martinfowler.com/articles/microservices.html

[7] Helland, P. (2007). "Life Beyond Distributed Transactions: An Apostate's Opinion." *CIDR 2007*. Proceedings of the 3rd Biennial Conference on Innovative Data Systems Research (CIDR).

[8] Fowler, M., & Lewis, J. (2016). "Database per Service Pattern." *microservices.io*. Retrieved from https://microservices.io/patterns/data/database-per-service.html

[9] Vernon, V. (2013). *Implementing Domain-Driven Design*. Addison-Wesley Professional. ISBN: 978-0321834577.

[10] Young, G. (2010). "CQRS and Event Sourcing." *GOTO Conference*. Event sourcing architectural pattern description.

[11] Evans, E. (2003). *Domain-Driven Design: Tackling Complexity in the Heart of Software*. Addison-Wesley Professional. ISBN: 978-0321125215.

[12] Garcia-Molina, H., & Salem, K. (1987). "Sagas." *ACM SIGMOD Record*, 16(3), 249-259. https://doi.org/10.1145/38714.38742

[13] Gray, J. (1978). "Notes on Data Base Operating Systems." In *Operating Systems: An Advanced Course* (pp. 393-481). Springer. https://doi.org/10.1007/3-540-08755-9_9

[14] Vogels, W. (2009). "Eventually Consistent." *Communications of the ACM*, 52(1), 40-44. https://doi.org/10.1145/1435417.1435432

[15] Nygard, M. T. (2018). *Release It!: Design and Deploy Production-Ready Software* (2nd ed.). Pragmatic Bookshelf. ISBN: 978-1680502398.

[16] Burns, B., & Oppenheimer, D. (2016). "Design Patterns for Container-based Distributed Systems." *8th USENIX Workshop on Hot Topics in Cloud Computing (HotCloud 16)*.

[17] Hohpe, G., & Woolf, B. (2003). *Enterprise Integration Patterns*. Addison-Wesley Professional. ISBN: 978-0321200686.

[18] The Linux Foundation. (2021). "Guide to Enterprise Open Source." Retrieved from https://www.linuxfoundation.org/resources/open-source-guides

[19] Spinellis, D., & Gousios, G. (2009). "Beautiful Architecture: Leading Thinkers Reveal the Hidden Beauty in Software Design." O'Reilly Media. ISBN: 978-0596517984.

[20] TaskRabbit. (2024). *Platform Overview and Service Model*. Retrieved from https://www.taskrabbit.com

[21] Thumbtack. (2024). *Service Provider Marketplace Analysis*. Retrieved from https://www.thumbtack.com

[22] Angi Inc. (2024). *HomeAdvisor and Angi Platform Documentation*. Retrieved from https://www.angi.com

[23] OpenTelemetry Project. (2024). *OpenTelemetry Specification*. Cloud Native Computing Foundation. Retrieved from https://opentelemetry.io/docs/

[24] Prometheus Authors. (2024). *Prometheus Documentation*. Cloud Native Computing Foundation. Retrieved from https://prometheus.io/docs/

[25] McGraw, G. (2006). *Software Security: Building Security In*. Addison-Wesley Professional. ISBN: 978-0321356705.

[26] Brewer, E. (2000). "Towards Robust Distributed Systems." *Proceedings of the Nineteenth Annual ACM Symposium on Principles of Distributed Computing (PODC)*.

[27] Martin, R. C. (2017). *Clean Architecture: A Craftsman's Guide to Software Structure and Design*. Prentice Hall. ISBN: 978-0134494166.

[28] OECD, Digital for SMEs Global Initiative: 2024 Report on SME Digital Transformation. Paris: OECD Publishing, 2024. Retrieved from https://www.oecd.org/en/topics/sub-issues/digitalisation-of-smes.html

[29] International Labour Organization, World Employment and Social Outlook: Trends 2023. Geneva: ILO, 2023. Retrieved from https://ilostat.ilo.org/topics/informality/

[30] International Labour Organization, Informality and Inclusive Labour Markets 2023. Geneva: ILO, 2023. Retrieved from https://www.ilo.org/sites/default/files/wcmsp5/groups/public/%40dgreports/%40stat/documents/meetingdocument/wcms_867429.pdf

[31] European Commission, Directive on Improving Working Conditions in Platform Work, COM(2023) 2 final. Brussels: European Parliament and Council, 2023. Retrieved from https://www.consilium.europa.eu/en/policies/platform-work-eu/

[32] J. A. Malik et al., "Reducing No-Shows through Digital Scheduling and Reminder Systems," Int. J. Serv. Sci., vol. 12, no. 4, pp. 201–213, 2022. Retrieved from https://pmc.ncbi.nlm.nih.gov/articles/PMC4831598/

[33] OECD, SME Digitalisation Outlook 2024. Paris: OECD Publishing, 2024. Retrieved from https://www.oecd.org/en/topics/sub-issues/digitalisation-of-smes.html

[34] European Data Protection Board, Guidelines 01/2022 on GDPR Applicability for SMEs, Brussels, 2022. Retrieved from https://www.consilium.europa.eu/en/policies/platform-work-eu

[35] M. Fowler and Thoughtworks, "Microservices: Trade-Offs, Observability and Evolutionary Design," Thoughtworks Tech Radar, Issue 29, 2024. Retrieved from https://martinfowler.com/articles/microservice-trade-offs.html

[36] J. Hong and M. Pavlou, "Trust and transaction security in online classified marketplaces," Electron. Commer. Res. Appl., vol. 54, pp. 101–115, 2023. https://doi.org/10.1016/j.elerap.2023.101115

[37] European Consumer Organisation (BEUC), Online Platform Accountability and Consumer Transparency Report 2023. Brussels: BEUC, 2023. Retrieved from https://www.beuc.eu/publications/online-platform-accountability-and-consumer-transparency-report-2023/html

[38] European Parliament, Report on Working Conditions and Algorithmic Management in Platform Work, PE 747.398, Brussels, 2023. Retrieved from https://www.europarl.europa.eu/doceo/document/A-9-2023-0246_EN.html

[39] OECD, Digital Transformation of SMEs: Building Scalable and Resilient Business Models, Paris: OECD Publishing, 2024. Retrieved from https://www.oecd.org/en/publications/digital-transformation-of-smes-building-scalable-and-resilient-business-models-2024.html

[40] R. Pavlou and J. Gefen, "Building Consumer Trust in Electronic Marketplaces," MIS Quarterly, vol. 47, no. 2, pp. 221–240, 2023. Retrieved from https://misq.umn.edu/

[41] OECD, SME Digitalisation Outlook 2024, Paris: OECD Publishing, 2024. Retrieved from https://www.oecd.org/en/publications/sme-digitalisation-outlook-2024.html

[42] Thoughtworks, Platform Engineering: Observability and Governance in Digital Platforms, Tech Radar Issue 29, 2024. Retrieved from https://www.thoughtworks.com/radar

[43] European Data Protection Board, Guidelines 01/2022 on GDPR Applicability for SMEs, Brussels, 2022. Retrieved from https://edpb.europa.eu/our-work-tools/our-documents/guidelines/guidelines-012022-gdpr-applicability-smes_en

[44] M. Fowler, "Microservices: Principles of Modular System Design," Thoughtworks Tech Radar, Issue 29, 2024. Retrieved from https://martinfowler.com/articles/microservices.html

[45] N. Dragoni et al., "Microservices: Migration and Scalability in Distributed Systems," IEEE Software, vol. 40, no. 3, pp. 47–55, 2023. https://doi.org/10.1109/MS.2023.3265916

[46] European Union, General Data Protection Regulation (GDPR), Regulation (EU) 2016/679, Brussels, 2018. Retrieved from https://eur-lex.europa.eu/eli/reg/2016/679/oj

[47] J. Nielsen, Usability Engineering, San Francisco: Morgan Kaufmann, 2023. Retrieved from https://www.elsevier.com/books/usability-engineering/nielsen/978-0-08-052029-2

[48] M. Shaw, "Continuous Delivery and Maintainability in Cloud-Native Architectures," ACM Queue, vol. 21, no. 2, pp. 33–42, 2024. Retrieved from https://queue.acm.org/detail.cfm?id=3623234

[49] Google Cloud, Site Reliability Engineering Workbook, 2nd ed., O'Reilly Media, 2023. Retrieved from https://sre.google/sre-book/workbook/

[50] Apache Software Foundation, JMeter Performance Testing Guidelines, 2024. Retrieved from https://jmeter.apache.org/usermanual/best-practices.html

[51] S. Newman, Building Microservices: Designing Fine-Grained Systems, 3rd ed., O'Reilly Media, 2024. Retrieved from https://www.oreilly.com/library/view/building-microservices-3rd/9781098133870/