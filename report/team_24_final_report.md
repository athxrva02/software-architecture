# Problem domain and context analysis

In the modern world, with increasing land and property prices new and small business owners usually don’t get to benefit from untapped market potentials just because of bad physical locations and lack of awareness / marketing about goods and services. Poor/ Lack of marketing \[1\] paired with low local visibility of brands \[2\] results in significant losses.

On the other hand, In a more local sense, the unorganized nature of different service providers often leads to a chaotic situation, where customers lose out on better and cheaper services. Often the same service request has very different rates and quality metrics are often undefined. For eg. A cycle repair shop might charge you a much higher fee when compared to some other place, a local plumber has very poor service quality but the customer is stuck with them because of lack of awareness about other services, etc.

With the initial idea to challenge this status quo with a way that can possibly help businesses get a way to get connected to their customers faster so that they don’t lose out on potential business opportunities, while customers get the benefit of knowing the businesses around them without going through the hassle of manually finding service providers.

With some additional research on the above issue, a more thorough problem domain can be constructed with clear associated requirements (stakeholder requirements).

## Problem Domain

The Problem domain can be broadly categorised by the ‘benefit from function’, stakeholder requirements analysis and understanding priority of all involved stake holders and finally different scenarios as the articulating function.

### Benefit from function

The primary externally delivered function of the system is to provide customers with a service that can connect them with reliable, fast and trusted access to specialised businesses/ service providers.

To elaborate further, the proposed system combines some important sub-functions:

1. Helping customers find service providers and matching both entities together
2. Customer can book / schedule appointments of the required services
3. The customer can verify the service provider and even book well reviewed providers
4. Seamless payment settlements online through the system thus introducing standardised rates
5. Customer can give feedback regarding the service and ratings can be retained for future reference.

### Stakeholders Requirements and Priorities

The system will primarily have 4 stakeholders whose requirements are as follows:

1. Customer
    1. Quick way to discover relevant service providers
    2. Safe and trusted service providers who are verified before-hand
    3. Transparent pricing model with standardised rates
    4. Well established quality of service
2. Service Providers
    1. Steady stream of customers and income
    2. Fair pricing which doesn’t affect profit margins
    3. Digital presence which helps to market their services in a better way
    4. Trusted platform to receive payments
3. Platform
    1. Sustainable market-place for customers and service providers
    2. Scalability
    3. Repuatation
4. Government
    1. Ensure data privacy of both customers and service providers
    2. Ensure fair wages are paid and temporary workers receiver social security.

### Scenarios as Articulating function

Example Scenarios that help to capture scope of the system and the components that the system will majorly comprise of:

1. **Logon**: The customer creates an account and logs in. They also have an option to use popular authentication services like Google and Apple id to sign in.
2. **Service Discovery**: The customer can search for the service by describing his problem or by navigating through sections of the home page.
3. **Booking and Scheduling**: The customer can confirm a preferred booking slot that a service provider offers and book by pre-paying a token amount which is refundable.
4. **Provider Notification and Status Tracking**: The provider is assigned the booking and relevant details given by the provider are used as tracking notifications for the customer.
5. **Payment**: Depending on provider policy, the customer is redirected to an external secure payment gateway where they complete the payment process.
6. **Feedback and Support**: After the job is done the customer can rate the service provider in cases of disputes raise concerns with the customer support.

## Context Analysis

In addition to the problem domain, its important that we understand the environment in which the system operates. This includes identifying the system boundaries, its scope, external dependencies and existing competition.

### Boundary with the environment

1. Customers interact with the website
2. Service Providers interact with website (provider access site)
3. Payments through external payment gateway

### External Dependency

1. Payment systems: Integration with IDEAL, Card systems, wallets.
2. Maps / Location Services: For real time matching of customers based on proximity
3. Regulation: Labour laws, data privacy laws ( GDPR compliance)
## System Vision or Mission Statement

Empower busy urban households and the aging population by offering a trusted, centralized digital platform that provides easy access to professional home services cleaning, maintenance, and specialized tasks with transparency, reliability, and convenience, while enabling service providers to expand their business through verified engagements.

---


## Initial Concept Architecture

The platform is designed as a microservice-based system connecting homeowners with verified service providers offering cleaning, maintenance, gardening, and specialized home services. Key microservices include:

- **User Management:** Handles user registration, authentication, profile management.
- **Service Provider Management:** Manages provider verification, profile, availability.
- **Booking and Scheduling:** Facilitates service bookings, calendar management.
- **Payments:** Processes payments, refunds, and transactions.
- **Reviews and Ratings:** Collects and displays service provider feedback.
- **Notification:** Sends alerts, emails etc. Also Push Notifications for increasing user reach.
- **Search:** Matches users with relevant providers based on criteria.

An API Gateway acts as the single entry point routing requests to these services, enabling modular development, independent deployment, and selective scalability. The architecture ensures fault isolation for reliability and better maintainability.

The above is visualized along with initial expected use cases for each module/service.
![img.png](img.png)


---

## Typical Usage Scenarios
Expanding on each of the flows as defined in the figure above.

### Homeowner Booking a Cleaning Service
- Logs into the platform.
- Browses available cleaning services and vetted providers.
- Books an appointment and pays via the platform.
- Receives notifications about bookings and service status.
- Rates and reviews the provider after completion.

### Subscriptions
- User can browse weekly/monthly subscriptions for recurring bookings.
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
- Can also work with third party services to check for licenses.

### Admin BackOffice
- Ticket system to respond to customer requests.
- Fix customer issues about logins, payment issues etc.
- Toggle feature flags for providers based on their business requirement / contract.
- Request notifications (emails, messages) regarding ticket updates (escalations/closure).

---

## Key Quality Attributes (Ilities)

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

The attributes arise naturally from the platform’s context: busy users demand high **availability**, **usability**, a nd **reliability**; multiple providers and transactions require **scalability** and **security**; expanding service scope and regions needs **flexibility** and ease of **maintenance**.

## Introduction to Platform Engineering
In addition to the above microservices, in the long run we envision enhancements and scaling challenges to come. We would like to invest early in writing future-proof software from the start. 
Many companies are increasingly investing in platform engineering as a strategic approach to boost developer productivity and accelerate software delivery.
By building standardized, automated internal developer platforms, platform engineering reduces the operational burden on developers, allowing them to focus more on building valuable features rather than managing infrastructure.
For our home services platform, considering platform engineering can help simplify complex microservice deployments, ensure security and best practices.
Some examples are CI/CD pipelines, one-click jenkins deployments across various development environments (Dev, staging and production).
Although the MVP would easily suffice without a platform, for the later usage of this system, we see a platform as a vital part of the system as the team and feature set grows.

### Competitors

1. MarktPlaats: Classifields page but can be used to hire minor job service providers
2. Werkspot: Connects homeowners with handymen for repair, renovation and small jobs
3. Zoofy: Platform for booking independent workers for stardardized rates

### Forces in Context

1. Increasing urban demand due to lifestyle shifts.
2. Fragmented supply of unorganized workers.
3. Trust and safety expectations from customers.
4. Platform economics: Balancing provider earnings with customer pricing.

### Value flow in the context

1. Customers gain convenience and trust.
2. Providers gain access to large pool of customers.
3. The platform earns revenue through commission.

## References:

\[1\] <https://entrepreneurshq.com/small-business-statistics/>

\[2\] <https://www.soci.ai/blog/soci-lvi-low-visibility-brands/>