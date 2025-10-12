
# Introduction and Goals
## Problem Overview
The urban service marketplace has grown rapidly in recent years, with an increasing number of customers relying on digital platforms to find skilled professionals for everyday needs. Despite this growth, the process remains fragmented and inefficient. Customers frequently face uncertainty regarding reliability, pricing, and quality, while local service providers struggle to reach their target audiences, manage schedules, and establish trust.

These challenges reflect a fundamental coordination gap between demand and supply in the urban gig economy. While multiple solutions exist, most remain limited in scope, poorly localized, or heavily biased toward a specific user group. The lack of transparency in pricing, the absence of verified service quality, and inconsistent availability collectively hinder user trust and sustained engagement. The result is a service ecosystem where both customers and professionals experience friction in discovery, engagement, and transaction.

To address these gaps, this project focuses on designing a unified, scalable, and trustworthy platform that bridges the needs of both customers and providers through transparency, verified credentials, and intuitive interaction. The approach emphasizes reliability, safety, and accountability as central design goals rather than secondary features.

### Primary Functional Benefits

The primary externally delivered function of the system is to provide customers with reliable, fast, and trusted access to specialized service providers.
To elaborate further, the proposed system combines several essential sub-functions that together define its core value proposition:

It helps customers discover and match with relevant service providers based on location, skill, and availability.

Customers can book or schedule appointments for required services directly through the platform.

The platform verifies service providers and allows customers to select well-reviewed professionals.

It supports seamless online payment settlement, introducing standardized rates and reducing cash-handling risks.

Customers can submit feedback and ratings, allowing continuous improvement and transparent quality tracking.

Together, these capabilities position the system as a unified digital interface for trustworthy, convenient, and efficient urban service delivery.

## Vision and Mission Statement
The vision of the platform is to create an urban digital marketplace that seamlessly connects customers with trusted local professionals across diverse service categories ranging from household repairs to personal care while ensuring that every interaction is efficient, safe, and value-driven.

The mission is to empower individuals and small service providers by enabling predictable, dignified, and transparent access to demand opportunities. Through technology, the platform aims to standardize trust in local services, eliminate intermediaries that often reduce profits and create a platform where service providers and customers can both benefit.

This vision and mission are rooted in the broader principle of accessibility and accountability: customers should be able to find reliable assistance effortlessly, while providers should gain fair exposure and recognition for their expertise. The solution aspires to become a trusted intermediary where verification, scheduling, payments, and performance feedback are handled seamlessly, resulting in consistent service quality and a positive end-to-end experience.

## Stakeholders and Priorities

The platform's success depends on understanding the diverse set of stakeholders it serves. Primary stakeholders include customers, service providers, platform administrators, and regulatory entities.

Customers seek trustworthy, transparent, and time-efficient services. Their priorities lie in ease of discovery, price clarity, professional reliability, and post-service accountability. Their satisfaction directly defines the platform's credibility and adoption rate.

Service providers, conversely, value exposure, scheduling convenience, and guaranteed payments. They expect equitable visibility, performance-based ranking rather than arbitrary promotion, and timely feedback. For them, the system should act as a sustainable business channel rather than a one-time gig broker.

Platform administrators are responsible for maintaining operational reliability, ensuring service availability, resolving disputes, and handling compliance issues. They form the operational backbone that ensures consistency between user promise and actual delivery.

Regulatory and compliance stakeholders include municipal authorities, consumer protection agencies, and financial regulators who expect adherence to data privacy, safety, and fair-trade standards. Their inclusion ensures that the platform remains compliant with evolving legal and ethical expectations in digital commerce.

Supporting stakeholders, such as payment partners and technology infrastructure providers, influence scalability and reliability. While their involvement is indirect, their performance and integration quality impact end-user experience significantly.

In line with these stakeholder groups, their specific priorities can be summarized as follows:
Customers require a quick and reliable way to discover trusted, pre-verified providers, transparent pricing models with standardized rates, and consistently high-quality service experiences.
Service providers seek a steady flow of customers, fair pricing that preserves profit margins, and a dependable digital presence to market their skills and receive payments securely.
Regulatory stakeholders and government bodies emphasize data privacy, fair-trade practices, and the assurance that temporary or gig-based workers are compensated fairly and covered under relevant social-security frameworks.
By aligning system design with these expectations, the platform ensures that every group benefits tangibly from its adoption.

The stakeholder analysis can be summarised with a Stakeholder Matrix, categorizing each entity by its influence and interest in the project. The matrix helps guide communication frequency, prioritization, and accountability throughout the system lifecycle.

![stakeholder_matrix.png](stakeholder_matrix.png)

## Quality Goals ("-ilities")

The architectural foundation of the system is guided by three core quality objectives: Trust, Scalability, and Usability.

 - Trust is an important factor for user retention and growth. It can be achieved through verified professional entities, transparent reviews, encrypted transactions, and a dispute-resolution framework that ensures accountability. The platform's data-handling policies and communication design must have security, fairness, and professionalism.

 - Scalability ensures that the system can grow seamlessly with increasing user load, geographical expansion, and service diversity. Architectural decisions such as modular microservices, stateless APIs, and distributed data storage enable horizontal scaling without compromising responsiveness. Scalability also goes beyond infrastructure, encompassing the ability to onboard new services and integrate third-party APIs with minimum downtime.

 - Usability focuses on creating an effortless user journey without making things too complex. Interfaces must remain consistent, intuitive, and accessible across all devices. By balancing information density with clarity, the platform enhances engagement while reducing user errors. Usability also reflects inclusivity ensuring accessibility for diverse demographics, languages, and digital literacy levels.

These quality attributes will serve as architectural drivers, influencing decisions in system design, module decomposition, and technology selection. They collectively define what success looks like not only in functional terms but also in experience and sustainability.


With a well-defined problem landscape, clear system vision, key stakeholder identification, and the guiding quality objectives. We can claim that the foundation for the architectural and design decisions has been built.

Thus, we can continue to outlining the  boundaries, limitations, and external conditions that influence the system's design, ensuring that the proposed solution remains feasible, compliant, and practically implementable.

### Scenarios as Articulating function

Example Scenarios that help to capture the scope of the system and the components that the system will majorly comprise of:

1. **Logon**: The customer creates an account and logs in. They also have an option to use popular authentication services like Google and Apple ID to sign in.
2. **Service Discovery**: The customer can search for the service by describing his problem or by navigating through sections of the home page.
3. **Booking and Scheduling**: The customer can confirm a preferred booking slot that a service provider offers and book by pre-paying a token amount which is refundable.
4. **Provider Notification and Status Tracking**: The provider is assigned the booking and relevant details given by the provider are used as tracking notifications for the customer.
5. **Payment**: Depending on provider policy, the customer is redirected to an external secure payment gateway where they complete the payment process.
6. **Feedback and Support**: After the job is done, the customer can rate the service provider in cases of disputes raise concerns with the customer support.

# Constraints
Every system operates within defined boundaries that influence its design, delivery, and operation.
These boundaries arise from technology selections, organizational resources, external regulations, and real-world operational conditions.
Acknowledging them early ensures that subsequent architectural decisions remain feasible and compliant with stakeholder expectations established in the section above.

## Technical Constraints
The system's architecture and engineering approach are shaped by early technology choices and functional requirements derived from the platform's core benefits—matching, booking, verification, payment, and feedback. The justification for the architecture will be covered separately in the "Initial Concept Architecture" section

 - **Architecture Pattern**: The solution will follow a microservices-based architecture implemented with Spring Boot (backend) and React (frontend). This enforces modularity and scalability but restricts flexibility to adopt alternative frameworks mid-development.
 - **Database & Infrastructure**: The system will use Supabase (PostgreSQL) for persistent storage and Docker / Kubernetes for deployment. These ensure portability and elasticity but increase DevOps complexity.
 - **Third-Party Integrations**: Core sub-functions depend on external APIs—payment gateways, mapping, and communication services. Their availability and SLAs impose hard limits on uptime and latency.
 - **Security Standards**: Compliance with OAuth 2.0, TLS 1.3, and secure-coding guidelines (OWASP Top 10) is mandatory. These requirements constrain implementation speed but guarantee user-trust alignment with the "Trust" quality goal.
 - **Performance Baselines**: Average page-load time must remain under 2 seconds, and booking transactions should complete within 5 seconds under normal load. These metrics drive design optimization for responsiveness.


## Organizational Constraints

Development resources and timelines define how much functionality can realistically be delivered within the first release.
- **Team Size & Expertise**: A small, multidisciplinary team of full-stack developers and UI/UX designers limits parallel development and demands iterative prioritization.
- **Delivery Timeline**: The MVP must be delivered within six months, including discovery, implementation, testing, and deployment phases.
- **Governance & Collaboration**: The project uses GitHub for version control, CI/CD, and code reviews. All contributions must comply with branching and review protocols, constraining experimentation but ensuring consistency.
- **Budgetary Boundaries**: Limited budget availability caps infrastructure spend and tool adoption; open-source or community editions must be used wherever feasible.
- **Skill Dependencies**: Absence of a dedicated QA or DevOps specialist necessitates lightweight automation and predefined deployment templates to reduce manual overhead.

## Regulatory and Legal Constraints

Given that the system handles personal data, user payments, and reviews, multiple legal frameworks apply.
- **Data Protection**: Full compliance with GDPR and equivalent data-protection laws is mandatory. User consent, right-to-erasure, and breach-notification mechanisms must be built in.
- **Financial Compliance**: Payment components must adhere to PCI DSS standards, leveraging tokenization and verified third-party processors.
- **Consumer Rights**: Listings, pricing, and reviews must align with municipal and national fair-trade laws, ensuring no false representation or price manipulation.
- **Labour and Wage Compliance**: Since the platform connects independent professionals, mechanisms must exist to promote fair compensation and adherence to local social-security obligations, directly addressing stakeholder expectations identified in Section 1.
- **Content Moderation**: All user-generated content must be traceable, auditable, and removable upon verified legal or policy requests.


## Operational Constraints
Operational factors define how the system behaves post-deployment and what reliability thresholds it must meet.
- **Hosting and Scaling**: Deployment will occur on a cloud-based environment with a fixed hosting budget. Horizontal scaling is allowed only within predefined cost ceilings.
- **Availability**: Minimum 99 % uptime during business hours is required; maintenance windows should occur off-peak.
- **Monitoring & Alerting**: Prometheus + Grafana will monitor system health, latency, and error rates. Alerts must be configured for response within 15 minutes during active support hours.
- **Incident Management**: Root-cause analysis must be completed within 48 hours for any critical outage. Limited personnel availability necessitates automated alert escalation.
- **Vendor Dependency Risk**: Failures in external APIs (e.g., payments or maps) must not cascade—fallback caching or queueing mechanisms are mandatory.

These constraints define the boundary between ambition and feasibility.
They ensure that the architectural vision remains achievable within resource, regulatory, and operational realities while maintaining the quality drivers of trust, scalability, and usability defined earlier.

# Context and Scope

This section defines the environment in which the platform operates identifying external systems, human actors, and contextual forces that influence its design.
It explains what lies inside the system's scope versus what remains external, ensuring a shared understanding of boundaries, responsibilities, and interfaces before architectural modelling begins.

## System Context Overview

The platform acts as a digital mediator between customers seeking services and verified service providers. interacts with multiple external entities payment processors, location services, notification channels, and regulatory authorities while maintaining internal modules for matching, booking, payments, and feedback.

The following high-level diagram (C4 Context View) illustrates the system's relationships with these external actors and services.
![Finch-Report-C4-Context-Diagram.jpg](Finch-Report-C4-Context-Diagram.jpg)

## Boundaries with the Environment

The platform's logical boundary separates its core structure from third-party integrations.
Internal functions include user authentication, provider verification, booking management, and transaction processing.
External systems provide location data, payment settlement, and communication channels.

From a deployment perspective, the boundary is enforced through RESTful APIs. No sensitive data (such as payment card information) is stored within the platform or the database.
This separation supports compliance with privacy laws and simplifies future replacement of third-party providers without architectural overhaul.

## External Dependencies

| **External Entity / Service**                           | **Interaction Type**   | **Purpose / Data Exchanged**                               |
|---------------------------------------------------------|------------------------|------------------------------------------------------------|
| **Payment Gateway (e.g., Stripe / Razorpay)**           | HTTPS REST API         | Tokenized payment processing and refunds                   |
| **Mapping & Location API (e.g., Google Maps)**          | HTTPS API / SDK        | Geolocation for provider matching and distance calculation |
| **Communication API (SMS / Email Providers)**           | HTTPS REST API         | Booking confirmation and notifications                     |
| **Identity Verification Service**                       | API / Webhook          | Background check and profile verification of providers     |
| **Municipal / Regulatory Portals**                      | Periodic Data Exchange | Compliance audits and reporting                            |
| **Analytics / Monitoring Tools (Prometheus / Grafana)** | Metrics Pull           | Operational health monitoring and alerting                 |


## Forces in Context

Several external and internal forces influence design and operations:
- **Regulatory Force**: Data privacy regulations (GDPR / local privacy laws) and labour policies govern data handling and worker protection.
- **Market Force**: User expectations for instant booking and mobile first experiences continue to rise, necessitating performance optimization and cross-device consistency.
- **Technological Force**: Cloud cost optimization, API dependency management, and secure integration patterns affect design choices.
- **Organizational Force**: Limited team size and MVP timeline require incremental delivery and feature prioritization using Agile methods.

Understanding these forces ensures that architectural decisions balance innovation with practical feasibility.
The strategic mapping of these forces is further visualized in sections ahead through a Wardley Map, highlighting the system's evolution and build vs buy decisions.


## System Boundary Table
| **Entity / Actor**         | **Inside System** | **Outside System** | **Interaction Type**                | **Notes**                                |
|----------------------------|-------------------|--------------------|-------------------------------------|------------------------------------------|
| **Customer Portal (UI)**   | Yes               | No                 | REST API calls to backend           | Core user interface for service requests |
| **Service Provider App**   | Yes               | No                 | REST API calls / Push Notifications | Manages jobs and availability            |
| **Admin Dashboard**        | Yes               | No                 | Internal web app                    | Used for moderation and operations       |
| **Payment Gateway**        | No                | Yes                | HTTPS API calls                     | Processes transactions securely          |
| **Maps API**               | No                | Yes                | HTTPS API calls                     | Provides geolocation and routing data    |
| **Communication Services** | No                | Yes                | HTTPS API / SMTP                    | Sends notifications and alerts           |
| **Municipal Portal**       | No                | Yes                | Periodic data submission            | Ensures compliance and auditability      |


The context definition clarifies the platform's ecosystem and dependencies, ensuring alignment between functional expectations and integration boundaries.
It establishes which components are internal to the system and which are external yet essential for value delivery.

## Problem and Context Analysis - Storyline
Usually, while analysing the problem and context, there is always a chance that key details get omitted or ignored, considering that a lot of moving parts are involved. While architecting, timelining a software's development, and understanding the software usage examples help to decide what features to prioritize, what components are missing, and how efforts need to be distributed over time.

For the above problem and suggested Professional Home Services Platform, the following helps to capture the problem and storyline more crisply:
1. Professional Home Services Platform would be a place where users can discover and book trusted and verified service providers for jobs like plumbing, electric work, salon treatment, cleaning, etc. (Vision and the main driving stakeholder)
2. A key part of the platform is its search and discovery feature, where customer can describe their problem or needs, and they can be connected to a number of different service providers ranked based on their proximity to the customer (Architecture driven by usability attribute).
3. Once a service is booked, the customer can interact with the provider in addition to both parties getting regular relevant notifications and real time status updates. Finally, the customer can give relevant feedback and rate the service they received (Scenarios as articulating function. Newer function emerges from subfunctions)
4. The platform also incorporates real-time tracking through location services and external payment gateways for a smoother experience for both the service providers and customers (Knowing external dependencies and setting clear boundaries for the system's scope)
5. To maintain trust, the platform verifies service provider profiles and conducts thorough background checks before adding a new profile (Security and privacy quality attribute).
6. The platform grows and incorporates additional revenue by introducing featured listing and priority bookings for service providers and customers respectively (Sustainability through a feasible pricing model).
7. For fair pricing of provider services in high demand circumstances (peak hours), the platform introduces surge pricing (Architecture must safeguard all stakeholder's interests and deliver benefit at a justifiable cost).
8. To attract more users, newer technology and machine learning setups are assimilated for personalized search results, the platform incorporates additional service categories and starts scaling into suburban areas (Emphasis architecture that supports evolution. i.e. scalability and variability).
9. Scaling to newer cities would involve introducing a mobile application and adding better responsive ui with multiple language support (Roadmapping for the future with feasible goals).

---
## 4. Solution Strategy

The solution strategy for the Professional Home Services Platform is centered on a microservice-based architecture that offers modularity, scalability, and maintainability. The system connects customers with verified service providers through a digital platform capable of handling booking, payment, review, and notification workflows.

During the architectural evaluation phase, multiple styles were compared. A monolithic design was initially considered for its simplicity, easier development setup, and minimal operational overhead, which is particularly suitable for MVPs. However, it was deemed unsuitable for long-term scalability and independent feature evolution. The microservices approach, on the other hand, provides flexibility to scale services such as *search* and *payments* independently, promotes fault isolation, and supports parallel development across teams. This aligns better with the platform's core quality attributes: scalability, reliability, and maintainability.

The system employs Spring Boot microservices, each responsible for a distinct domain such as *User Management*, *Provider Management*, *Booking and Scheduling*, *Payments*, *Notifications*, *Reviews*, and *Search*. These services communicate through RESTful APIs, orchestrated via a central API Gateway that enforces authentication and routes requests. Each microservice owns its database schema in Supabase, ensuring loose coupling and data autonomy.

Security and privacy are key strategic goals. Authentication is handled using JWT/OAuth2, ensuring role-based access control for customers, providers, and admins. All sensitive data is encrypted both in transit (TLS) and at rest, ensuring GDPR compliance and user trust. The architecture also leverages Resilience4j for implementing retry, timeout, and circuit breaker patterns, which prevents cascading failures across microservices.

Observability is another core design pillar. The solution integrates OpenTelemetry and Prometheus for distributed tracing and metric collection, along with Grafana dashboards to visualize health, latency, and performance metrics. This supports proactive monitoring and fast issue resolution.

The system is containerized using Docker and orchestrated via Kubernetes, which supports horizontal scaling and automated deployment through CI/CD pipelines. This prepares the system for future integration with internal developer platforms (IDPs) to standardize deployments and accelerate delivery.

In summary, the chosen architecture balances simplicity for initial deployment with flexibility for future expansion. It supports independent evolution of services, efficient fault handling, and seamless scalability, ensuring the platform remains future-proof as user traffic and feature complexity grow.

![Wardley Map of Platform Components](./Finch-Report-Wardley-Map.png)


---

## 5. Building Block View

The building block view provides a structural decomposition of the system into its main components and describes how they interact to deliver the platform's functionality. The platform follows a layered, service-oriented design**, with each microservice responsible for a well-defined business domain.

At the top level, the API Gateway acts as the single point of entry, managing routing, authentication, and load balancing. It ensures that requests are directed to the appropriate service while maintaining consistent security and logging policies.

The **User Management Service** handles registration, authentication, and user role assignments (admin, customer, provider). It also manages session tokens and user data retrieval.

The **Service Provider Management Service** manages provider verification, document uploads, and availability schedules. It enforces status transitions between verified and active states.

The **Booking and Scheduling Service** is at the core of the platform's workflow, responsible for managing bookings, resolving scheduling conflicts, and maintaining service availability. It coordinates with both the Payment Service for pre-payments and refunds and the **Notification Service** for real-time updates.

The **Payment Service** processes transactions securely using third-party gateways such as iDEAL and card networks. It maintains transaction logs and ensures atomicity through compensating transactions when failures occur.

The **Notification Service** handles user alerts via email, SMS, or push notifications. It supports fallback logic to ensure message delivery even when one channel fails.

The **Reviews and Ratings Service** collects and manages feedback after job completion. This contributes to trust and transparency for future customers.

Finally, the **Search Service** powers discovery using indexed queries and filtering logic to match users with providers based on proximity and rating.

These services communicate through well-defined REST APIs and maintain individual Supabase schemas to ensure **bounded contexts**. Each microservice can be independently deployed and scaled, minimizing inter-service dependencies.

At the infrastructure layer, **logging, observability, and security** are crosscutting concerns applied uniformly across all modules. A **containerized deployment** model using Docker and Kubernetes ensures elasticity and enables blue-green deployments.

A tabular view summarizes the components:

| **Service**  | **Responsibility**                 | **Key Technology**        |
|--------------|------------------------------------|---------------------------|
| User         | Authentication and Role Management | Spring Boot, Supabase     |
| Provider     | Verification and Availability      | Spring Boot, Supabase     |
| Booking      | Scheduling and Conflict Resolution | Spring Boot, REST         |
| Payment      | Transactions and Refunds           | Supabase, iDEAL API       |
| Reviews      | Ratings and Feedback               | Spring Boot               |
| Notification | Messaging and Alerts               | Kafka or SMTP             |
| Search       | Discovery and Filtering            | Supabase, SQL or Indexing |

This modular design ensures high cohesion within services, loose coupling between them, and flexibility for future feature extensions or scaling.

---

## 6. Runtime View

The runtime view illustrates how the system behaves during execution, focusing on how microservices interact to realize the main user scenarios. The system supports multiple workflows such as booking, subscription management, and provider onboarding, all orchestrated through asynchronous and synchronous interactions between services.

A typical flow begins with a customer logging in through the User Management Service. Authentication tokens are issued by the API Gateway using JWT. The customer then searches for a required service through the Search Service, which queries provider data and ranks results based on proximity, ratings, and availability.

Once a provider is selected, the Booking Service manages slot reservation, checks availability from the Provider Service, and generates a booking confirmation. The Payment Service is invoked for secure transactions, integrating with external payment gateways such as iDEAL. When the payment is confirmed, the Notification Service sends alerts to both customer and provider.

During this runtime flow, system qualities such as usability and performance are ensured by maintaining short response times and smooth transitions between stages. Reliability is reinforced by circuit breakers and retry mechanisms that prevent partial failures from affecting the end-user experience.

The Admin runtime flow differs slightly, as admins access the Provider Service to verify documents and update provider status. They can also use back-office interfaces to manage disputes or support tickets. Notifications and emails are automatically triggered upon status changes or issue resolutions.

To enhance observability, runtime data from each microservice is traced through OpenTelemetry and visualized using Grafana dashboards. Metrics such as request latency, throughput, and error rates are monitored continuously.

The positive flow duration, a key metric derived from integration testing, measures the time from booking initiation to confirmation, providing insights into real-world responsiveness.

Each runtime scenario is designed to reflect a specific quality goal. For example:
- **Booking flow → Usability** (fast and intuitive flow)
- **Payment flow → Security and Reliability**
- **Notifications → Availability**
- **Admin operations → Maintainability and Flexibility**

In future iterations, the system may adopt event-driven communication using Kafka to reduce coupling and improve asynchronous updates.

Overall, the runtime view demonstrates how modular services collaborate seamlessly through well-defined interfaces, ensuring the platform remains reliable, performant, and user-friendly even under scaling loads.


## Initial Concept Architecture

### Analysis of Existing Solutions

Before finalizing our architectural approach, we conducted a comprehensive analysis of existing home service platforms to understand their offerings, limitations, and gaps that our system aims to address.

#### Major Existing Platforms

**TaskRabbit** focuses primarily on small, one-off tasks such as furniture assembly, TV mounting, and basic cleaning. While effective for simple jobs, TaskRabbit has significant limitations. Most "Taskers" lack professional licenses for complex work such as plumbing, electrical, or major repairs, making the platform unsuitable for comprehensive home improvement projects. The platform also has limited availability in smaller cities and towns, restricting its geographic reach. Additionally, TaskRabbit suffers from pricing transparency issues with undisclosed service fees that can amount to approximately 35% of the total job cost, creating unexpected expenses for users.

**Thumbtack** targets skilled professionals for longer-term services including home improvements, but presents several challenges that limit its effectiveness. The platform struggles with inconsistent service quality verification across different service categories, leading to variable user experiences. Its complex lead generation model can be costly for service providers, potentially excluding smaller businesses. Furthermore, Thumbtack lacks standardization of pricing across similar services and focuses heavily on project-based work rather than fostering ongoing maintenance relationships between providers and customers.

**Angi (formerly Angie's List) and HomeAdvisor** represent the most established platforms with over 20 years of market presence. However, they exhibit notable limitations that our platform aims to address. These platforms impose high costs per lead for service providers, creating significant barriers to entry for smaller businesses and limiting marketplace diversity. Their complex marketplace dynamics often favor larger, established contractors over independent professionals. Additionally, these platforms provide limited integration between discovery, booking, and payment processes, forcing users to navigate multiple disconnected systems. Despite extensive verification processes, they still struggle with inconsistent service quality across their networks.

#### Gaps in Existing Solutions

Our analysis revealed several critical gaps that existing platforms fail to address comprehensively:

1. **Trust and Verification Inconsistencies**: While platforms claim verification, the depth and consistency vary significantly across service categories and geographic regions.

2. **Pricing Standardization**: Existing platforms lack transparent, standardized pricing models, leading to wide cost variations for similar services.

3. **Seamless End-to-End Experience**: Most platforms focus on either discovery or booking, but lack integrated solutions that handle the complete service lifecycle from search to payment to feedback.

4. **Provider Empowerment**: Many platforms heavily favor customers or take excessive control over provider operations, limiting business growth opportunities for service providers.

5. **Quality Assurance**: Limited ongoing quality monitoring and feedback integration into future service matching.

Our platform addresses these limitations by implementing standardized verification processes, transparent pricing models, integrated payment systems, and balanced stakeholder empowerment within a comprehensive microservices architecture.

### Architectural Style Analysis and Justification

The selection of an appropriate architectural style is critical for meeting our platform's quality attributes and stakeholder requirements. We evaluated several architectural approaches before selecting our microservices-based design.

#### Monolithic Architecture Evaluation

A monolithic architecture would implement all platform functionality within a single, deployable application unit. While this approach offers advantages such as simplified initial development and deployment, easier testing and debugging in early stages, and lower operational complexity for small teams, it presents critical limitations for our multi-stakeholder platform.

The primary constraints that led to rejecting this approach include scalability limitations where different services such as search, payments, and notifications have varying load patterns that cannot be scaled independently. Our platform requires diverse technologies including specialized search algorithms and payment processing libraries that are difficult to integrate within a single technology stack. Additionally, monolithic architecture fails to provide adequate fault isolation, meaning a failure in one component like payment processing would impact the entire platform, violating our reliability requirements. As our development team grows and specializes, multiple teams would need to coordinate changes to a single codebase, hindering development velocity. Finally, deployment risks are significantly higher since any update requires deploying the entire application, increasing the risk of system-wide failures.

We concluded that monolithic architecture cannot meet the scalability, reliability, and maintainability requirements essential for a multi-stakeholder platform serving diverse user needs.

#### Service-Oriented Architecture (SOA) Evaluation

Service-Oriented Architecture would organize functionality into discrete services communicating through well-defined interfaces, typically using enterprise service bus (ESB) patterns. While SOA provides benefits such as service modularity and reusability, standardized communication protocols, and enterprise-grade governance and security models, it introduces significant limitations for our specific solution requirements.

The primary concerns with SOA implementation include complexity overhead where ESB infrastructure introduces unnecessary complexity for our platform scale, potentially overwhelming our development and operational capabilities. Performance concerns arise from additional abstraction layers that would impact the responsiveness critical for optimal user experience in our time-sensitive booking and payment processes. Technology constraints inherent in SOA typically enforce technology standardization that would limit our ability to choose optimal tools for specific services, reducing our competitive advantage. Furthermore, formal governance processes required by SOA would slow our iterative development approach, which is essential for rapid market adaptation and feature delivery.

We rejected SOA as overly complex for our requirements, with heavyweight infrastructure unsuitable for our agile development needs and startup-oriented operational constraints.

#### Microservices Architecture (Selected)

Microservices architecture decomposes the platform into small, independent services that communicate through lightweight protocols such as HTTP/REST and messaging. This architectural approach demonstrates exceptional alignment with our platform requirements, providing the flexibility and scalability essential for our multi-stakeholder environment.

The architecture enables independent scalability where critical services like search and payments can scale independently based on their specific demand patterns, optimizing resource utilization and cost efficiency. Technology diversity becomes possible as each service can utilize optimal technology stacks, such as specialized search engines for the discovery service and dedicated payment processing libraries for financial transactions. Service failures are contained through fault isolation, maintaining overall platform availability even when individual components experience issues. Development teams gain autonomy to work independently on different services, significantly accelerating development cycles and enabling parallel feature delivery. Deployment flexibility allows services to be deployed independently, reducing deployment risks and enabling continuous delivery practices essential for competitive market responsiveness.

Our microservices architecture provides comprehensive support for critical quality attributes. Reliability is enhanced through circuit breakers and bulkhead patterns that prevent cascading failures across service boundaries. Scalability is achieved through horizontal scaling of individual services based on load, allowing optimal resource allocation. Maintainability benefits from clear service boundaries and well-defined responsibilities, facilitating easier updates and bug fixes. Security is strengthened through service-level security policies and API gateway-based authentication, providing granular access control. Performance optimization occurs through specialized service implementations and targeted caching strategies.

While microservices introduce challenges, we have developed specific mitigation strategies. Distributed system complexity is addressed through comprehensive monitoring, distributed tracing, and service mesh technologies that provide visibility and control. Data consistency across services is managed through saga patterns and eventual consistency models that maintain data integrity without tight coupling. Network latency is minimized through strategic service co-location and efficient communication protocols that optimize inter-service communication.

#### Event-Driven Architecture Evaluation

Event-driven architecture utilizes asynchronous event processing for service communication and state changes, offering compelling benefits for certain aspects of our platform. Rather than adopting this as a standalone architectural style, we evaluated its potential as a complementary pattern within our microservices framework.

Event-driven patterns enhance our microservices architecture for specific use cases where asynchronous processing provides clear advantages. The approach proves particularly valuable for notification systems, being ideal for booking confirmations, status updates, and provider notifications that don't require immediate synchronous responses. Event streams enable real-time analytics and business intelligence capabilities, supporting data-driven decision making and platform optimization. However, we determined that adopting event-driven architecture as a pattern within our microservices architecture rather than a standalone architectural style provides the optimal balance of benefits without introducing unnecessary complexity to our core service interactions.

#### Final Architectural Decision

Our analysis conclusively supports microservices architecture as the optimal choice for our Professional Home Services Platform. This decision aligns with our quality attributes (scalability, reliability, maintainability), supports our multi-stakeholder requirements, and enables the technological flexibility necessary for competitive differentiation.

The platform is designed as a microservice-based system connecting homeowners with verified service providers offering cleaning, maintenance, gardening, and specialized home services. Key microservices include:

- **User Management:** Handles user registration, authentication, profile management.
- **Service Provider Management:** Manages provider verification, profile, availability.
- **Booking and Scheduling:** Facilitates service bookings, calendar management.
- **Payments:** Processes payments, refunds, and transactions.
- **Reviews and Ratings:** Collects and displays service provider feedback.
- **Notification:** Sends alerts, emails etc. Also, Push Notifications for increasing user reach.
- **Search:** Matches users with relevant providers based on criteria.

An API Gateway acts as the single entry point, routing requests to these services, enabling modular development, independent deployment, and selective scalability. The architecture ensures fault isolation for reliability and better maintainability.

### Microservice Patterns Analysis and Selection

The implementation of our microservices architecture requires careful selection of appropriate patterns to address distributed system challenges while maintaining the platform's quality attributes. We evaluated and implemented several key microservice patterns.

#### Finalised Patterns

**API Gateway Pattern** serves as a single entry point that routes client requests to appropriate microservices while handling cross-cutting concerns. This pattern is essential for our multi-client platform supporting both web and mobile interfaces, providing unified access while implementing authentication, rate limiting, and request routing capabilities. The API Gateway simplifies client implementations by providing a single endpoint, centralizes authentication and authorization using JWT tokens, enables request/response transformation and protocol translation, and provides a monitoring and analytics collection point. We implement this pattern using Spring Cloud Gateway with JWT-based authentication and service discovery integration.

**Database per Service Pattern** ensures that each microservice owns and manages its own database schema and data, which is critical for maintaining service independence and enabling different data storage strategies per service. This approach provides significant benefits including service autonomy where teams can optimize data models for specific service requirements, technology diversity allowing the payment service to use different database optimizations than the search service, fault isolation ensuring database issues in one service don't impact others, and independent scaling where services can scale their data storage based on specific load patterns. Each service maintains its own schema within Supabase, with clear data ownership boundaries that prevent tight coupling.

**Circuit Breaker Pattern** prevents cascading failures by monitoring service calls and "opening" the circuit when failure thresholds are exceeded. This pattern is essential for maintaining platform availability when individual services experience issues, ensuring that payment service failures don't prevent users from browsing providers. The pattern enhances user experience through graceful degradation instead of complete service unavailability and maintains system stability by preventing resource exhaustion from repeated failed calls. We implement this using the Resilience4j library integrated across service communication points with configurable failure thresholds and recovery strategies.

**Saga Pattern** manages distributed transactions across multiple services through a sequence of local transactions, which is critical for complex workflows like booking and payment processing that span multiple services. This pattern ensures data consistency across booking, payment, and notification services while maintaining consistent state. Key benefits include:
- Compensating actions providing automatic rollback mechanisms for failed multi-service transactions
- Service independence that avoids distributed transaction locks that would tightly couple services
- Choreography-based saga implementation for booking flows with compensating transactions for failure scenarios


#### Patterns Evaluated but Not Selected

**CQRS (Command Query Responsibility Segregation)** was evaluated for its potential to optimize search performance and booking operations by separating read and write models. However, we decided not to implement this pattern for our MVP due to several considerations. The added complexity would outweigh the benefits for our current scale, and our current read/write patterns don't justify the segregation overhead. Additionally, CQRS can be implemented incrementally as specific services require optimization, making it a suitable future enhancement rather than an initial requirement. We may implement this pattern for the search service if complex analytics requirements emerge as the platform scales.

**Event Sourcing** was considered for its ability to store all state changes as events, providing comprehensive audit trails and enabling temporal queries. Despite these compelling benefits, we decided not to implement event sourcing due to several practical constraints. The significant development complexity would impact our MVP timeline, and our current audit requirements are adequately satisfied by traditional logging approaches. The storage and replay complexity associated with event sourcing exceeds our current business needs and operational capabilities. However, event sourcing could prove valuable for payment audit trails and provider activity monitoring as the platform matures and regulatory requirements become more stringent.

#### Pattern Integration and Synergies

Our selected patterns work synergistically to address platform requirements:

- **API Gateway + Service Discovery**: Enables dynamic routing and centralized management
- **Circuit Breaker + Database per Service**: Provides fault isolation at both service and data levels
- **Saga + Circuit Breaker**: Ensures distributed transaction consistency while maintaining fault tolerance
- **Database per Service + Service Discovery**: Enables independent service evolution and deployment

The pattern selection balances implementation complexity with platform requirements, prioritizing reliability, scalability, and maintainability while maintaining development velocity for our MVP timeline.

The above is visualized along with initial expected use cases for each module/service.
![img.png](img.png)


---

## Typical Usage Scenarios
Expanding on each of the flows as defined in the figure above.

### Homeowner Booking a Cleaning Service
- Log in to the platform.
- Browses available cleaning services and vetted providers.
- Book an appointment and pay via the platform.
- Receive notifications about bookings and service status.
- Rates and reviews the provider after completion.

### Subscriptions
- Users can browse weekly/monthly subscriptions for recurring bookings.
- Compare different subscriptions.
- Process free trials.

### Service Provider Managing Availability
- Accesses provider dashboard.
- Updates calendar and manages booking requests.
- Accepts or rejects jobs.
- Reviews earnings and customer feedback.

### Admin Verifying New Providers
- Reviews provider applications.
- Conducts background checks.
- Approves verified providers for platform listing.
- Can also work with third-party services to check for licenses.

### Admin BackOffice
- Ticket system to respond to customer requests.
- Fix customer issues about logins, payment issues, etc.
- Toggle feature flags for providers based on their business requirements / contract.
- Request notifications (emails, messages) regarding ticket updates (escalations/closure).

---

## 7. Deployment View

The platform is deployed using a containerized architecture based on **Docker** and **Kubernetes**, enabling horizontal scalability, automated deployments, and infrastructure portability. This deployment strategy supports the platform's core quality goals of scalability, availability, and maintainability.

Each microservice (User Management, Provider Management, Booking, Payments, Reviews, Notifications, Search) is packaged as a Docker container. Containers are orchestrated using Kubernetes, which manages scaling, load balancing, and self-healing capabilities. The API Gateway serves as the single entry point, routing requests to appropriate microservices.

The database layer uses **Supabase (PostgreSQL)** hosted in the cloud, with each microservice owning its schema to ensure data autonomy and loose coupling. External integrations (payment gateways, mapping APIs, communication services) are accessed via HTTPS REST APIs.

**CI/CD pipelines** automate build, test, and deployment processes using GitHub Actions or Jenkins. The system supports blue-green deployments to minimize downtime during updates. **Prometheus** and **Grafana** provide monitoring and alerting, tracking system health, latency, and error rates.

Deployment occurs on a cloud-based environment with horizontal scaling enabled within predefined cost ceilings. Multi-region deployment capabilities ensure high availability and disaster recovery. All traffic is encrypted using TLS 1.3, and authentication is enforced at the API Gateway using JWT/OAuth2.

This deployment architecture ensures the platform can scale elastically with demand while maintaining security, reliability, and operational efficiency.

---

## 8. Crosscutting Concepts

Crosscutting concepts are design principles and technical mechanisms that span across multiple modules and layers of the system. These concepts ensure consistency, maintainability, and adherence to quality attributes throughout the platform.

### Introduction to Platform Engineering
In addition to the above microservices, in the long run, we envision enhancements and scaling challenges to come. We would like to invest early in writing future-proof software from the start.
Many companies are increasingly investing in platform engineering as a strategic approach to boost developer productivity and accelerate software delivery.
By building standardized, automated internal developer platforms, platform engineering reduces the operational burden on developers, allowing them to focus more on building valuable features rather than managing infrastructure.
For our home services platform, considering platform engineering can help simplify complex microservice deployments, ensure security, and best practices.
Some examples are CI/CD pipelines, one-click Jenkins deployments across various development environments (Dev, staging, and production).
Although the MVP would easily suffice without a platform, for the later usage of this system, we see a platform as a vital part of the system as the team and feature set grow.

---

## Testing Strategies and Parameters

There are various conceptual modules in our system, as explained in the previous sections. The boundary for all these modules is determined by the cohesion of the various elements towards a singular objective within the system. Therefore, It is paramount for us (The Developers) to ensure that each and every module functions properly in isolation (Unit Testing) and also when coupled together with other modules (Integration Testing). Integration Testing is done to ensure that the functions that require the involvement of more than one module are carried out properly, and unit tests are done to ensure that the code within a module
is **almost always completely responsible** for the operations taking place within the module (High Cohesion) and that these elements work as intended. These testing strategies are highly important to verify the **Key-Attributes** of the system.

---

## Unit Tests - A Modular Overview

Before delving deep into the Unit test strategies applied to each module, we need to get to know about the tool that is responsible for carrying out unit tests, which is

### JUnit5

- JUnit 5 is the latest testing framework, which is used for creating unit tests
- It has three main modules:

    - **JUnit Platform:** This launches testing frameworks on the JVM
    - **JUnit Jupiter:** This is the programming model, basically main API that is used for writing tests.
    - **JUnit Vintage:** This module is used for backwards compatability with older versions of JUnit.

- It provides annotations, assertions, and extensions for writing clean and maintainable tests.
- This framework will serve as the backbone for us to generate Unit tests.

### User Management

- Testing for Registration, User-Login and Role-Assignment (such as: Admin, Service Provider, Customer). This testing is done using a mock User Database.
- Session Token generation for managing user sessions is also tested.

### Service Provider Management

- Updates to the Service Provider's profile, verification of the service provider through document upload, and the transition logic for the availability status of the service provider are tested here.

### Booking and Scheduling

- Service-Provider time-slot conflicts are voluntarily created, and the system behavior is studied and modified accordingly to avoid such conflicts.

### Payments

- Total price calculation and proper tax logic are tested.
- Focus on testing the refund logic; testing is primarily done by creating a mock payment service, operating on a mock currency.

### Ratings and Reviews for the Service

- Test for review eligibility (reviews only available for customers that have availed the service).
- Testing involves the creation of a Mock user with a valid booking history

### Notification

- Tests to see if the notification messages are formatted properly, with proper date and timestamps.
- Fallback logic, where, in case the primary notification mode fails, an alternate notification method must be employed to notify the customer, This logic is also to be tested with the creation of mock message queues and email-services (which would act as a fallback mechanism).

### Search

- Involves testing the sorting and filtering logic, done with the creation of a mock provider database for testing purposes.

---

## Integration Testing & Performance Metrics

Integration tests make sure that every module works together correctly as a single system, to ensure seamless working. Focusing on the communication between the modules is of great importance. Since integration tests usually test the entire system, it is also a great stage to test the performance of the system and the common API gateway of the system. One Key parameter for measuring the performance is the **Positive Flow Duration** which is the time taken by the system to complete a specific, pre-defined operation from start to finish, ideally we aim to reduce the duration of positive flow for a snappier user-experience, i.e. the time spent around looking at a "loading screen" or a "spinning wheel" is to be minimized. This section covers Integration testing from a **Modular Perspective**, i.e. "Functionalities of a particular module that are being tested". The section is ordered on the basis of the interdependency among the modules.

### User Management

- Test the complete registration/login flow
- **Performance Metrics:** Login/Register Requests per second, the time taken to authenticate a user or auth latency.
- **Positive Flow:** Registration -> Login

### Service Provider Management

- Test the verification of the service provider through document upload, status changes for the service provider (Inactive <-> Active).
- **Performance Metrics:** Response time to validate the verification, Time taken to reflect the status updates
- **Positive Flow:** Register as a Service Provider -> Verify Documents -> Get Registration Status

### Booking and Scheduling

- Test out booking with availability checks and conflict handling.
- **Performance Metrics:** Booking latency, Amounts of Bookings handled by the system per second, conflict handling latency
- **Positive Flow:** Search for a provider -> Choose a provider -> Confirm Booking -> Receive Booking Status

### Payments

- Complete payment logic is to be tested, i.e., Successful payment, handling failed payments, and handling refunds.
- **Performance Metrics:** Payment latency, time taken to process refund.
- **Positive Flow:** Initiate Payment -> Process Payment details -> Provide Payment Receipt

### Reviews and Ratings

- Test out various features post-booking reviews, such as the ability to change/edit reviews, and logic for maintaining a reputation score for each service provider.
- **Performance Metrics:** Review-Submission latency, Time taken to update the reputation score.
- **Positive Flow:** Write a Review -> Submit -> Update Service Provider's score

### Notification

- Testing out if booking triggers notification to the customer's mobile number/email id, also testing out the notification fallback logic.
- **Performance Metrics:** Message Delivery Rate, Messaging-Queue processing speed.
- **Positive Flow:** Booking Event -> Notification Received

### Search

- Search results filtering, sorting, and pagination of search results are tested out.
- **Performance Metrics:** Query response times, Search-result relevance.
- **Positive Flow:** User Input -> Filters (Optional) -> Search results

### API Gateway Testing

- Since we use a common API gateway as a point of communication between the modules, it is necessary to test it to ensure that we get the maximum efficiency (or reduced latency) out of the API in terms of requests and responses managed in a unit time. Testing is also necessary to ensure that message passing from one module to another is routed properly
- Test out all possible user-flows that can occur in the system through the API, to ensure proper routing, and latency values are also measured to find out potential points of improvement.
- **Performance Metrics:** Requests handled/Second, Failure rates, Max. Concurrent users.

---

Now we have verified that the system is functional, but this testing environment is not a **1 to 1 copy** of the real-world scenario, in the real-word things can break due to many reasons such as:

- Software bugs in either the API or the code of the microservice.
- Unintended data can be transmitted, causing the processing logic to come to a halt.
- it can also be due to infrastructure failure due to a large load on the compute units.
- Unaccounted downtimes in the database servers.
- Networking faults where the networking hardware fails and this eventually causes payload corruption.

From these examples we can notice 2 things, major failures are mainly attributed to two factors: Failures in the code / dependencies, and the second one being the failures in the infrastructure (either due to limited compute power or due to random failures such as power disruption). We want to test our system against these scenarios, so we will be trying to simulate it. "Prevention is Better than Cure" is what the popular proverb says, so we plan to prevent a complete shutdown of our system by testing out these scenarios and coding in self-sustaining solutions within our code. We'll be testing against failures in two separate sections: 1. Fault Injection (Voluntarily adding errors), 2. Stress tests.

## Fault Injection

In this section we'll be covering about testing strategies where we voluntarily add in faults (like a database downtime) or inputs that is know to break the code into the environment to see how the system handles such a scenario, this helps us to code in a self-sustaining solution for such scenarios.

### Chaos Engineering

**WHAT?:** This is a technique where we deliberately introduce faults into the system to test its resilience.

**WHY?:** To discover hidden exploits within the system and to find out whether the system can recover gracefully.

**HOW?:**
- There is a tool called **Chaos Monkey for Spring Boot which randomly kills a Spring Bean, can add latencies or throw exceptions within the system.
- We run these experiments within a staging environment integrated with the Spring Boot application.
- In addition, we also take the help of monitoring tools such as **Micrometer** to track the injected inconsistency.
- **Real-World Example:** Chaos Monkey could randomly terminate a service bean during a load test. The application must then try to retry or degrade gracefully without failing the user request.

### Dependency/API Failure Simulation

**WHAT?:** Simulate failures of external dependencies (like a payment gateway).

**WHY?:** To test the fallback mechanism and the internal error-handling logic of the system.

**HOW?:**
- Use an application to simulate API responses such as **WireMock** and use it to return errors or slow responses.
- **Real-World Example:**use WireMock to return a "503 Service Unavailable" HTTP status when the Payment gateway microservice is called, allowing us to verify retry logic or error messages that are to be printed.

### Injection of Network Faults

**WHAT?:** We introduce network-level faults such as latency, packet losses, DNS failures affecting the API calls produced by the application.

**WHY?:** To simulate real-world network instabilities that usually affect our app's connectivity to a remote service (such as the database, in our case Supabase).

**HOW?:**
- Use a framework like **Toxiproxy** as a network proxy, which would inject random latencies and connection drops.
- **Real-World Example:** Toxiproxy injects 400ms latency into calls from the Spring Boot backend to the call to the Supabase database. The code should be facilitated with a timeout logic for requests and should retry appropriately.

### Database Fault Injection

**WHAT?:** Simulation of database errors, slow queries and permission issues that could be commonly faced in the environmental scope of a Spring Boot application.

**WHY?:** These issues are highly risky and could cause major application failures.

**HOW?:**
- **Real-World Example:** Revoke write access on Superbase table during the test and verify if the Spring Boot application, the application must provide a meaningful error and must not leave the transaction open.

## Stress Testing

Now we look at the errors that are encountered due to the limitations of computing power, hardware failures, and power disruptions. These errors have nothing to do with the code logic. Before getting into detail with the strategies, we need to take a look at an important tool, which is the cornerstone for monitoring stress tests, which is: Java Virtual Machine runtime logs.

### Java Virtual Machine Runtime Logs

Since the entire system is developed in Java, we have access to the JVM runtime logs through which we can monitor the system to ensure that all the API endpoints are live and running, this also helps us to log many **_Key Performance Metrics such as_: Response Times for all the endpoints, Memory usage, Thread counts, API Throughput Failure rates under load**. These metrics enable us to build a reliable and fast system. The usage of this tool will be referenced in the subsequent subsections.

Now, let us delve deeper into the strategies.

### High Concurrent Load

**WHAT?:** Simulate many concurrent requests hitting the Spring Boot Backend

**WHY?:** To identify potential bottlenecks and to maximize the throughput

**HOW?:**
- Use a tool like **Apache JMeter** to create tests simulating the login of a large number of concurrent users hitting the REST endpoint
- **Real-World Example:** Run a JMeter test environment simulating 4000 concurrent users logging in and hitting the API endpoints of the system

### Resource Saturation

**WHAT?:** Push the system resources and the JVM to their limits and observe the behavior of the system.

**WHY?:** To test the stability of the application under compute pressure.

**HOW?:**
- Run a snippet of code involving heavy calculations for long iterations to stress the CPU.
- Monitor the JVM logs to make note of the degradation in the response times to the requests.
- **Real-World Example:** Run a CPU intensive job (like adding an iterator with its square root for 1 million iterations) in batches and simultaneously run the Spring Boot app and monitor the response time degradations.

### Large Payloads

**WHAT?:** Send large requests to test memory and processing limits.

**WHY?:** To detect issues with the size of the buffer, timeouts and memory spikes.

**HOW?:**
- Use JMeter to send large JSON bodies.
- **Real-World Example:** Test a Spring Boot API endpoint by uploading a 600 MB file (in the Provider verification document upload section) and check for memory handling or timeouts

### Endurance Testing

**WHAT?:** Sustained load on the system over a long period of time.

**WHY?:** To catch memory leaks, connection pool exhaustion or to log file issues.

**HOW?:**

- Run long-duration JMeter tests.
- Monitor JVM heap, threads, and Database connections.
- Use Spring Boot actuator health and metrics endpoints.
- **Real-World Example:** Run a 4-hour test with a continuous moderate load, checkin for the increase in JVM heap usage or connection leaks.

### Database Stress

**WHAT?:** Pushing Supabase with reads/writes for large data.

**WHY?:** To identify deadlocks, slow queries or connection issues.

**HOW?:**
- Connect the Spring Boot application to the Supabase.
- Create a stress test module that spawns multiple concurrent threads, each thread carrying out a computationally heavy operation.
- Each thread runs the operation for a given time.
- The throughput, latency, and errors displayed are monitored.
- **Real-World Example:** Run 1000 concurrent insert queries with Spring Data JPA and observe Database response times and deadlocks.

---

Now comes the most important part, testing the security standards of the system

## Security Tests

### Protection against SQL injection attacks

- Check out the Prepared Statement of the Database Management System and ensure that the input given by the user is only treated as data and not as an SQL command (like **'admin** _Which grants root access of the database to the user_) to prevent injection attacks.

### Authentication and Authorization

- Test out the internal authorization logic and check if the passwords are hashed properly.
- Check the system security against brute-force attacks, by trying out different hashing algorithms to ensure maximum security.

### API Security

- Test out the rate-limits for important endpoints by voluntarily flooding it with requests.
- Ensure that HTTPS is completely enforced for the data in transit.

### Session Management

- Test if the sessions are invalidated after logout, and check if the session-timeout logic is functioning properly.
- Test session regeneration logic during login to counteract session fixation attacks, by generating a new session token after login.

---

Now that we have a testing strategy ready, we can verify that the system has **most, if not all of the** key attributes mentioned in the earlier section. While our ultimate goal is to ensure that the system has all the mentioned key attributes, we cannot gurantee the same, as there could be trade-offs when acheiving a specific attribute, which could hamper the adherence to a different attribute (i.e, Verification of the Security attribute might hamper the verification of the performance attribute, as data is processed further in the form of hashing, before it is stored.). Therefore, as developers we need to prioritize among the attributes and ensure that the high-priority ones are primarily satisfied. A table for attribute priority and inter-dependent trade-offs are as follows:

| Attribute           | Priority | Trade-offs                                                                                               | Inter-dependent Attributes                 |
|---------------------|----------|----------------------------------------------------------------------------------------------------------|--------------------------------------------|
| **Reliability**     | High     | May add latency due to retries/fallbacks.                                                                | Availability, Performance, Maintainability |
| **Scalability**     | High     | Distributed scaling may lead to **eventual consistency** and increased coordination.                     | Flexibility, Performance, Reliability      |
| **Availability**    | High     | Multi-region infra increases cost and ops burden.                                                        | Reliability, Scalability, Security         |
| **Security**        | High     | Strong security can impact usability and latency (e.g., encryption, MFA).                                | Usability, Availability, Maintainability   |
| **Maintainability** | High     | Over-abstraction or over-modularization can slow down performance.                                       | Flexibility, Testability, Reliability      |
| **Usability**       | High     | Simplifying user flows can conflict with security (e.g., login friction).                                | Security, Performance                      |
| **Performance**     | High     | Speed optimization may compromise reliability (e.g., avoiding retries), and make testing harder.         | Usability, Scalability                     |
| **Flexibility**     | Medium   | Increased **infra and orchestration complexity**; requires good service boundaries and CI/CD discipline. | Maintainability, Scalability               |
| **Testability**     | Medium   | Mocks/logging can slow down runtime and increase test maintenance cost.                                  | Maintainability, Performance               |

The ultimate goal is to try and achieve all the above attributes, while keeping the trade-offs to a minimum. The comprehensive testing strategies described above would actually help us to find the right combination.

---

## 9. Architecture Decisions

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

## 10. Quality Requirements

| Quality Attribute   | Importance and Approach                                                                                                                                 |
|---------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------|
| **Reliability**     | Ensures service availability and fault isolation through microservices to prevent cascading failures.                                                   |
| **Scalability**     | Enables horizontal scaling of independent microservices based on load (e.g., payment, search).                                                          |
| **Availability**    | Multi-region deployment and redundancy keep the platform accessible 24/7.                                                                               |
| **Security**        | Protects user data and enforce provider verification via authentication, encryption, and background checks.                                             |
| **Maintainability** | Modular microservices facilitate independent updates and reduce code complexity.                                                                        |
| **Usability**       | Intuitive interface for booking, managing services, and communication fosters customer adoption and retention.                                          |
| **Performance**     | Fast response times in search, booking, and notifications improve user experience.                                                                      |
| **Flexibility**     | Microservices allow easy addition of new service categories or geographic expansion without big disruptions.                                            |
| **Testability**     | Software written should be easily testable through variety of tests (e.g. JUnits, JVM Runtime log analysis, API Latency calculation through cURLs etc.) |

### How Key Attributes Were Derived

The attributes arise naturally from the platform's context: busy users demand high **availability**, **usability**, and **reliability**; multiple providers and transactions require **scalability** and **security**; expanding service scope and regions needs **flexibility** and ease of **maintenance**.

To achieve and maintain these quality attributes at scale, an internal developer platform is necessary; hence, we introduce platform engineering.

---

## 11. Risks and Technical Debt

While the previously mentioned testing strategies would aid us with the development of a robust system, testing alone won't be sufficient to identify deeper design-level risks or long-term maintainability issues. As this system is developed as a short-term academic outcome, a full-fledged description regarding the technical debt would be inconsequential, but in case we or someone else wished to revisit, redeploy or extend the system, this section would help them to get a clear view regarding the potential risks and debts, which would be extremely beneficial for future reusability. Now we will outline a few key areas where technical risks or design trade-offs are likely to occur.

### Third-Party Interfaces and Integration Risks

As we integrate with external services such as Supabase. We will need to be aware of their instability, rate-limits and API changes. Though these services are extremely convinient for development, they can cause problems if they behave differently or become unavailable in the future. Without proper fallback logic, this could cause the entire system to fail. We aim to identify such risks and document them for future reference

### Architectural Trade-offs

Some of the architectural decisions we make might introduce tight coupling between the modules, insufficient abstraction, or even uneven distribution of responsibilities across the modules. While these decisions aid us in implementing the core features quickly, they can become a source of rigidity, when the situation for a future change occurs. Identifying these trade-offs would help provide clarity during future refactoring.

### Code-Level Complexity and Maintainability

Since the code-base is shared, there is a chance for the occurances of naming inconsistencies, repetitive logic. These are especially detrimental when it comes to interdependent modules, as functions with the same name might perform different operations depending upon the module in which it was imported from. To reduce this risk, we plan to keep the functions concise, and follow consistent naming conventions. We also plan on including brief comments in places where the intent of the following line of code might not be immediately clear.

---

# Declaration about the use of AI
We use AI to prototype code and fix bugs. It is limited to the POC.

## References:

\[1\] <https://entrepreneurshq.com/small-business-statistics/>

\[2\] <https://www.soci.ai/blog/soci-lvi-low-visibility-brands/>
