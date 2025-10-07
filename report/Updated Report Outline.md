# Updated Report Outline based on Feedback and Arc42

I have tried to include what we currently cover already and what additionals items we will need to update / add based on the feedback given to us and to adhere to general arc42 requirements

## 1. Introduction and Goals (https://arc42.org/overview#introduction-goals)
### Existing Items: 
- "Problem Domain” (up to “Stakeholder Requirements and Priorities” in the current report)
- System Vision / Mission Statement

### Additions:
- Include a short problem overview here (without establishing any details of the acutal system)
- **Add Stake holder matrix Diagram** as requested by Daniel for the last report's feedback
- End the section with the "-ility" goals that we want to achieve viz. Trust, Scale and Usability

## 2. Constraints (https://arc42.org/overview#constraints)
 - We are missing this section where we can talk about our constraints that we are facing while designing the ssytem. Can be on the lines of tech stack constraints, regulatory constrainsts, even org constraints like limited dev count etc.
 - This section will kind of help us to claim our design boundary 

## 3. Context and Scope 
### Existing Items: 
- “Context Analysis” (Boundaries, External Dependencies, Competitors, Forces in Context)

### Refinements and additiosn
- Add small intro para to each sub section as suggested in the review
- Competitors can be refactored as "existing solutions"?
- Add the C4 Context Diagram (system + external actors)
- According to Arc42, a table describing external systems and the kind of interaction or data flow is also a good addition

## 4. Solution Strategy
### Existing Items:
- “Initial Concept Architecture” (microservices, API Gateway, Supabase)
- “Architectural Implications” (microservice isolation, resilience patterns)

### Refinements and Additions
- Include comparison of architecural styles (Monolith vs microservice)
- Justify why microservices was selected as the best option
- Add brief end with the future proofing vision (platform engineering)

## 5. Building Block View
### Existing Items:
- Microservice structure described under “Initial Concept Architecture”
- Service breakdown (User, Provider, Booking, Payment, Reviews, etc.)

### Refinements and Additions
- Level 1 context Diagram (container diag)
- Description of microservices in tabular format

## 6. Runtime View
### Existing Items
- “Typical Usage Scenarios” (Booking, Subscription, Admin flows)

### Addition and Refinement
- Merge 'Typical Usage Scenarios' and 'Scenarios' (as per feedback given by Daniel)
- We can introduce a diagram which shows sequences for main flows (activity diagram)
- Link "-ility" points here where we talk about how each flow represents something (booking = usability)

## 7. Deployment View (not sure if this section is relevant)
### Additions 
- Discuss possible options about where we plan to deploy our PoC? (is this required?)

## 8. Crosscutting Concepts
By the arc42 document on this header it seems like abstract components that holistically function throughout the system
So I thought the current ending section can be covered here majorly

### Existing Items:
- “Architectural Implications” and “Testing Strategies”
- “Security Tests” and “Platform Engineering”

### Addiiton / Refinement
Current sections can be re-organized
- Security (JWT, encryption, GDPR , even add something about bearer token?)
- Observability (logging, OpenTelemetry, tracing)
- Resilience (Resilience4j, retry patterns)
- Testing (unit, integration, chaos engineering)

## 9. Architectural Decisions
As per arc42 - "Important, expensive, large scale or risky architecture decisions including rationales. With “decisions” we mean selecting one alternative based on given criteria."

### Addiiton
Seems like a nice place to have a table addition summarising our arch deicision in a table (Decision / Impact)
Can be a refactored part of the Architectural Implications section wriiten by Arjun

## 10. Quality Requirements
### Existing Items
- "Key Quality Attributes" section

### Addition
- Discussion about why we decided to focus on these quality attributes??
- Maybe give eg about how maximising one attrib. can hamper another (trade-off)

## 11. Risks and Technical Debt
### Existing Items
- Maybe covered in the architecture and testing sections

### Addition
- https://docs.arc42.org/section-11/ - Only point I can come up with is finding bugs in code