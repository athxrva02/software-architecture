# Appendix

## Appendix A
Disconnect between customers and providers has persisted largely because interactions occur through informal networks that lack verifiable information or standardized pricing. Government and regulatory bodies, meanwhile, seek better oversight of labour practices and data protection but have limited reach over such dispersed, small-scale exchanges

The  Wardley Map illustrates the key components of the urban home-services value chain and their relative stages of evolution.
The horizontal axis represents component maturity from novel or custom activities to established commodities, while the vertical axis reflects user visibility and importance.


## Appendix B

## Bounded Contexts

We talked about **Domain model** through which we obtained a description for the actions and interactions of each individual domain element, but just having that in our mind while designing the system won't be enough, as many of these elements can appear in multiple different contexts which would then modify their corresponding action, for example, **Provider** appears with **Bookings**, **Services**, **Availability**, **Reviews**, but the action being performed with the **Provider** element is different in each case. So now we have to fix certain boundaries across the domain, this is where **Bounded Context** comes into action. These allow us to partition the domain into independent, focused areas, where each element is interpreted and managed in a way that is consistent with that context's responsibilities. Within each context, we can define workflows and data boundaries without conflicting with how the same concept is used elsewhere. Therefore, this section provides further clarity in determining the responsibilites of the domain elements within the system. Based on these factors, we have divided our domain into various contexts, which are explained below:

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

## AI Use Acknowledgement
AI tools were used to check grammar and refine sentence structure in the report document. It was also used to generate some frontend code.

### Example Interaction

**Prompt:**
> Check for any grammar errors and point them out.

**AI Response:**
> There is a minor subject-verb agreement issue in the third sentence; consider revising it for clarity.

