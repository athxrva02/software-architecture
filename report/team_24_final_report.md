# Problem domain and context analysis

In the modern world, with increasing land and property prices, new and small business owners usually don’t get to benefit from untapped market potentials just because of bad physical locations and lack of awareness / marketing about goods and services. Poor/ Lack of marketing \[1\] paired with low local visibility of brands \[2\] results in significant losses.

On the other hand, In a more local sense, the unorganized nature of different service providers often leads to a chaotic situation, where customers lose out on better and cheaper services. Often the same service request has very different rates, and quality metrics are often undefined. For e.g., A cycle repair shop might charge you a much higher fee when compared to some other place, a local plumber has very poor service quality, but the customer is stuck with them because of a lack of awareness about other services, etc.

With the initial idea to challenge this status quo in a way that can possibly help businesses get connected to their customers faster, so that they don’t lose out on potential business opportunities, and customers get the benefit of knowing the surrounding businesses without going through the hassle of manually finding service providers.

With some additional research on the above issue, a more thorough problem domain can be constructed with clear associated requirements (stakeholder requirements).

## Problem Domain

The Problem domain can be broadly categorised by the ‘benefit from function’, stakeholder requirements analysis, understanding the priority of all involved stakeholders and finally different scenarios as the articulating function.

### Benefit from the function

The primary externally delivered function of the system is to provide customers with a service that can connect them with reliable, fast, and trusted access to specialised businesses/ service providers.

To elaborate further, the proposed system combines some important sub-functions:

1. Helping customers find service providers and matching both entities together
2. Customers can book / schedule appointments of the required services
3. The customer can verify the service provider and even book well-reviewed providers
4. Seamless payment settlements online through the system, thus introducing standardized rates
5. Customers can give feedback regarding the service, and ratings can be retained for future reference.

### Stakeholders Requirements and Priorities

The system will primarily have 3 stakeholders whose requirements are as follows:

1. Customer
    1. Quick way to discover relevant service providers
    2. Safe and trusted service providers who are verified beforehand
    3. Transparent pricing model with standardised rates
    4. Well established quality of service
2. Service Providers
    1. Steady stream of customers and income
    2. Fair pricing that doesn’t affect profit margins
    3. Digital presence, which helps to market their services in a better way
    4. Trusted platform to receive payments
3. Government
    1. Ensure data privacy of both customers and service providers
    2. Ensure fair wages are paid and that temporary workers receive social security.

### Scenarios as Articulating function

Example Scenarios that help to capture the scope of the system and the components that the system will majorly comprise of:

1. **Logon**: The customer creates an account and logs in. They also have an option to use popular authentication services like Google and Apple ID to sign in.
2. **Service Discovery**: The customer can search for the service by describing his problem or by navigating through sections of the home page.
3. **Booking and Scheduling**: The customer can confirm a preferred booking slot that a service provider offers and book by pre-paying a token amount which is refundable.
4. **Provider Notification and Status Tracking**: The provider is assigned the booking and relevant details given by the provider are used as tracking notifications for the customer.
5. **Payment**: Depending on provider policy, the customer is redirected to an external secure payment gateway where they complete the payment process.
6. **Feedback and Support**: After the job is done, the customer can rate the service provider in cases of disputes raise concerns with the customer support.

## Context Analysis

In addition to the problem domain, it is important that we understand the environment in which the system operates. This includes identifying the system boundaries, its scope, external dependencies, and existing competition as displayed in the Wardley Map ![Finch Report Wardley Map](Finch-Report-Wardley-Map.png)

### Boundary with the environment

1. Customers interact with the website
2. Service Providers interact with the website (provider access site)
3. Payments through an external payment gateway

### External Dependency

1. Payment systems: Integration with IDEAL, Card systems, and wallets.
2. Maps / Location Services: For real-time matching of customers based on proximity
3. Regulation: Labour laws, data privacy laws ( GDPR compliance)

### Competitors

1. MarktPlaats: Classified page, but can be used to hire minor job service providers
2. Werkspot: Connects homeowners with handymen for repair, renovation, and small jobs
3. Zoofy: Platform for booking independent workers for standardized rates

### Forces in Context

1. Increasing urban demand due to lifestyle shifts.
2. Fragmented supply of unorganized workers.
3. Trust and safety expectations from customers.
4. Platform economics: Balancing provider earnings with customer pricing.

### Value flow in the context

1. Customers gain convenience and trust.
2. Providers gain access to a large pool of customers.
3. The platform earns revenue through commission.


The above can be visualised by using a C4 context-level diagram:
![Finch-Report-C4-Context-Diagram.jpg](Finch-Report-C4-Context-Diagram.jpg)

### Problem and Context Analysis - Storyline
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

## System Vision or Mission Statement

Empower busy urban households and the aging population by offering a trusted, centralized digital platform that provides easy access to professional home services, cleaning, maintenance, and specialized tasks with transparency, reliability, and convenience, while enabling service providers to expand their business through verified engagements.

---


## Initial Concept Architecture

The platform is designed as a microservice-based system connecting homeowners with verified service providers offering cleaning, maintenance, gardening, and specialized home services. Key microservices include:

- **User Management:** Handles user registration, authentication, profile management.
- **Service Provider Management:** Manages provider verification, profile, availability.
- **Booking and Scheduling:** Facilitates service bookings, calendar management.
- **Payments:** Processes payments, refunds, and transactions.
- **Reviews and Ratings:** Collects and displays service provider feedback.
- **Notification:** Sends alerts, emails etc. Also, Push Notifications for increasing user reach.
- **Search:** Matches users with relevant providers based on criteria.

An API Gateway acts as the single entry point, routing requests to these services, enabling modular development, independent deployment, and selective scalability. The architecture ensures fault isolation for reliability and better maintainability.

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

The attributes arise naturally from the platform’s context: busy users demand high **availability**, **usability**, and **reliability**; multiple providers and transactions require **scalability** and **security**; expanding service scope and regions needs **flexibility** and ease of **maintenance**.

To achieve and maintain these quality attributes at scale, an internal developer platform is necessary; hence, we introduce platform engineering.


### Introduction to Platform Engineering
In addition to the above microservices, in the long run, we envision enhancements and scaling challenges to come. We would like to invest early in writing future-proof software from the start.
Many companies are increasingly investing in platform engineering as a strategic approach to boost developer productivity and accelerate software delivery.
By building standardized, automated internal developer platforms, platform engineering reduces the operational burden on developers, allowing them to focus more on building valuable features rather than managing infrastructure.
For our home services platform, considering platform engineering can help simplify complex microservice deployments, ensure security, and best practices.
Some examples are CI/CD pipelines, one-click Jenkins deployments across various development environments (Dev, staging, and production).
Although the MVP would easily suffice without a platform, for the later usage of this system, we see a platform as a vital part of the system as the team and feature set grow.

---

# Architectural Implications

The selected architecture and technology stack directly address the platform’s business goals, quality attributes, and usage scenarios. The following implications outline how these decisions shape the design and operation of the system.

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

| Attribute           | Priority | Trade-offs                                                                                       | Inter-dependent Attributes                 |
| ------------------- | -------- | -------------------------------------------------------------------------------------------------------- | ------------------------------------------ |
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

## Documenting Technical Risks and Technical Debt (For Future Reusability)

While the previously mentioned testing strategies would aid us with the development of a robust system, testing alone won't be sufficient to identify deeper design-level risks or long-term maintainability issues. Though this system is developed as a short-term academic outcome, a full-fledged description regarding the technical debt would be inconsequential, but in case we or someone else wished to revisit, redeploy or extend the system, this section would help them to get a clear view regarding the potential risks and debts, which would be extremely beneficial for future reusability. Now we will outline a few key areas where technical risks or design trade-offs are likely to occur.

### Third-Party Interfaces and Integration Risks

As we integrate with external services such as Supabase. We will need to be aware of their instability, rate-limits and API changes. Though these services are extremely convinient for development, they can cause problems if they behave differently or become unavailable in the future. Without proper fallback logic, this could cause the entire system to fail. We aim to identify such risks and document them for future reference

### Architectural Trade-offs

Some of the architectural decisions we make might introduce tight coupling between the modules, insufficient abstraction, or even uneven distribution of responsibilities across the modules. While these decisions aid us in implementing the core features quickly, they can become a source of rigidity, when the situation for a future change occurs. Identifying these trade-offs would help provide clarity during future refactoring.

### Code-Level Complexity and Maintainability

Since the code-base is shared, there is a chance for the occurances of naming inconsistencies, repetitive logic. These are especially detrimental when it comes to interdependent modules, as functions with the same name might perform different operations depending upon the module in which it was imported from. To reduce this risk, we plan to keep the functions concise, and follow consistent naming conventions. We also plan on including brief comments in places where the intent of the following line of code might not be immediately clear.

---

---

## References:

\[1\] <https://entrepreneurshq.com/small-business-statistics/>

\[2\] <https://www.soci.ai/blog/soci-lvi-low-visibility-brands/>