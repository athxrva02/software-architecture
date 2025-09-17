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