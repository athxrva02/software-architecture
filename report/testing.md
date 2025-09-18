
## Testing - Strategies and Parameters

There are various conceptual modules in our system, the boundary for all these modules is determined by the cohesion of the various elements towards a singular objective within the system. Therefore it is paramount for us (The Developers) to ensure that each and every module functions properly in isolation (Unit Testing) and also when coupled together with other modules (Integration Testing). Integration Testing is done to ensure that the functions that requires the involvement of more than one module is carried out properly and unit tests are done to ensure that the code within a module, is **almost always completely responsible** for the operations taking place within the module (High Cohesion) and that these elements work as intended. These testing strategies are highly important to build a reliable system.

---

## Unit Tests - A Modular Overview

### User Management

- Testing for Registration, User-Login and Role-Assignment (such as: Admin, Service Provider, Customer). This testing is done using a mock User Database.
- Session Token generation for managing user-sessions is also tested.

### Service Provider Management

- Updates to the Service Provider's profile, verification of the service provider through document upload and the transition logic for the availability status of the service provider are tested here.

### Booking and Scheduling

- Service-Provider time-slot conflicts are voluntarily created, and the system behavior is studied and modified accordingly to avoid such conflicts.

### Payments

- Total price calculation and proper tax logic are tested.
- Focus on testing the refund logic, testing is primarily done by creating a mock payment service, operating on a mock currency.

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

Integration tests make sure that every module works together correctly as a single system, to ensure seamless working, focusing on the communication between the modules is of great importance. Since integration tests usually test the entire system, it is also a great stage to test performance of the system and the common API gateway of the system. One Key parameter for measuring the performance is the **Positive Flow Duration** which is the time taken by the system to complete a specific, pre-defined operation from start to finish, ideally we aim to reduce the duration of positive flow for a snappier user-experience, i.e. the time spent around looking at a "loading screen" or a "spinning wheel" is to be minimized. This section covers Integration testing from a **Modular Perspective**, i.e. "Functionalities of a particular module that are being tested". The section is ordered on the basis of the inter-dependency among the modules.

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

- Complete payment logic is to be tested, i.e. Successful payment, handling failed payments, handling refunds.
- **Performance Metrics:** Payment latency, time taken to process refund.
- **Positive Flow:** Initiate Payment -> Process Payment details -> Provide Payment Receipt

### Reviews and Ratings

- Test out various features post-booking reviews such as: the ability to change/edit reviews, logic for maintaing a reputation score for each service provider.
- **Performance Metrics:** Review-Submission latency, Time taken to update the reputation score 
- **Positive Flow:** Write a Review -> Submit -> Update Service Provider's score

### Notification

- Testing out if booking triggers notification to the customer's mobile number/email id, also testing out the notification fallback logic.
- **Performance Metrics:** Message Delivery Rate, Messaging-Queue processing speed.
- **Positive Flow:** Booking Event -> Notification Received

### Search

- Search results filtering, sorting and pagination of search results are tested out.
- **Performance Metrics:** Query response times, Search-result relevance.
- **Positive Flow:** User Input -> Filters (Optional) -> Search results

---

## API Gateway Testing

- Since we use a common API gateway as a point of communication between the modules, it is necessary to test it to ensure that we get the maximum efficiency (or reduced latency) out of the API in terms of requests and responses managed in a unit time. Testing is also necessary to ensure that message passing from one module to another is routed properly
- Test out all possible user-flows that can occur in the system through the API, to ensure proper routing, latency values are also measured to find out potential points of improvements.
- **Performance Metrics:** Requests handled/Second, Failure rates, Max. Concurrent users

## Java Virtual Machine Runtime Logs

Since the entire system is developed in Java, we have access to the JVM runtime logs through which we can monitor the system to ensure that all the API endpoints are live and running, this also helps us to log many **_Key Performance Metrics such as_: Response Times for all the endpoints, Memory usage, Thread counts, API Throughput Failure rates under load**. These metrics enable us to build a reliable and fast system.

## Security Tests

### Protection against SQL injection attacks

- Check out the Prepared Statement of the Database Management System and ensure that the input given by the user is only treated as data and not as an SQL command (like **'admin** _Which grants root access of the database to the user_) to prevent injection attacks.

### Authentication and Authorization

- Test out the internal authorization logic and check if the the passwords are hashed properly. 
- Check the system security against brute-force attacks, by trying out different hashing algorithms to ensure maximum security.

### API Security

- Test out the rate-limits for important endpoints by voluntarily flooding it with requests.
- Esnure that HTTPS is completely enforced for the data in transit.

### Session Management

- Test if the sessions are invalidated after logout, and check out if the session-timeout logic is functioning properly.
- Test session regeneration logic during login to counteract session fixation attacks, by generating a new session token after login.


