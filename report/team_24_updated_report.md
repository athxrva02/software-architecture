Team 24

# Introduction
The urban service marketplace has grown rapidly in recent years, with an increasing number of customers relying on digital platforms to find skilled professionals for everyday needs. Despite this growth, the process remains fragmented and inefficient. Customers frequently face uncertainty regarding reliability, pricing, and quality, while local service providers struggle to reach their target audiences, manage schedules, and establish trust.

These challenges reflect a coordination gap between demand and supply in the urban gig economy. While multiple solutions exist, most remain limited in scope, poorly localized, or heavily biased toward a specific user group. The lack of transparency in pricing, the absence of verified service quality, and inconsistent availability collectively hinder user trust and sustained engagement. The result is a service ecosystem where both customers and professionals experience friction in discovery, engagement, and transaction.

In this comprehensive report we will first go through the Problem Analysis (I) followed by the Context and Scope Analysis (II) to get a general overview of the status-quo and what moving parts the problem involves.
Once the core issues that need to be addressed are well established the report delves deeper into Domain Analysis (III) and the start of section which details important components that an ideal solution should have: (IV) Solution Strategy, (V) System View, (VI) Runtime View, (VII) Deployment View, (VIII) Quality.
Finally, we discuss the best architectural decisions that the solution should have (IX) along with how a model solution was constructed in the Proof-of-Concept (PoC) (X).

# I. Problem Analysis
This part of the report focuses on the analysis of the problem which includes the key challenges that the problem introduces, the current existing systems and their shortcomings, purpose and objectives, the analysis of all stakeholders and the expected solution quality goals.

## Key Challenges
The rapid growth of urban living and the expanding demand for on-call household services have exposed several operational and structural challenges in how small businesses and independent providers connect with customers.

A central issue is the limited market visibility that small and medium level enterprises face. This happens because most of these microservice providers operate without a digital footprint or discoverability tools. Instead they still rely on word-of-mouth or local reputation.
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

## Purpose and Objectives

## Stakeholder Analysis
The platform ecosystem involves multiple stakeholder groups whose needs directly shape its architecture, functional priorities, and quality goals. Understanding these stakeholders is essential for aligning technical design with business value.

Customers represent the platform’s primary user base households and individuals seeking reliable service providers for domestic tasks. Their expectations center on trust, convenience, and transparency. Users demand verified professionals, standardised pricing, secure digital payments, and responsive communication. Research on platform adoption indicates that customer trust, reinforced through visible quality metrics and data protection compliance, is a key determinant of continued use [13]. Therefore, system design must ensure high availability, intuitive usability, and visible credibility indicators such as verified profiles and reviews.

Independent tradespeople and small businesses form the platform’s supply side. Their priorities include steady customer flow, fair pricing, and simplified digital onboarding. Many small providers lack marketing resources and technical literacy to manage digital tools effectively. The OECD SME Digitalisation Outlook (2024) highlights that simplified access interfaces and automated workflows significantly improve participation of small enterprises in digital markets [14]. The platform must therefore enable easy registration, flexible scheduling, prompt payments, and transparent reputation management.

Administrators manage verification, dispute resolution, and compliance oversight. They require operational visibility, automation, and policy enforcement tools. From an architectural standpoint, this demands role-based access control, real-time monitoring, and secure audit logs. Platform engineering practices—such as observability dashboards and integrated compliance reporting allow administrators to maintain governance without manual overhead [15].

Government agencies and regulatory institutions ensure compliance with labour laws, taxation, and data-privacy standards. The European Data Protection Board mandates that even small-scale digital intermediaries implement GDPR-aligned data governance and user consent mechanisms [16]. The platform must therefore integrate data minimisation, encryption, and auditability by design to maintain compliance and public trust.

The following diagram provides a high-level view of the stakeholder ecosystem in which a platform will operate.

![Figure 1: Platform Stakeholder Relationships](stakeholder_matrix.png)
## Quality Goals
The quality goals of the platform emerge directly from the earlier analysis of challenges, stakeholder needs, and shortcomings in existing systems. These goals express the essential attributes that the proposed solution must demonstrate to be effective, trustworthy, and sustainable. They provide the foundation for later design and implementation decisions.

- Reliability and Continuity: Customers and providers both require a dependable environment in which bookings, payments, and communications can proceed without disruption. Current systems often suffer from interruptions or delayed responses. Therefore, Finch must ensure continuous and predictable service operation, supported by mechanisms that prevent small failures from escalating into major breakdowns.
- Scalability and Responsiveness: The platform should be capable of adjusting to changing demands. For instance, during peak hours or seasonal surges without degrading performance. This ensures that all users experience consistent response times and system stability even as participation grows [18].
- Security and Privacy - Given the sensitivity of personal and financial information, protection of data is central to stakeholder trust. The system must apply rigorous safeguards for information confidentiality, integrity, and authorised use, while adhering to relevant privacy and labour-law obligations [19].
- Usability and Accessibility - For many users, particularly small business owners and household customers, ease of use determines adoption. The platform must provide clear navigation, meaningful feedback, and accessible features that require minimal technical knowledge. Simplicity and clarity are essential to encourage repeated engagement [20].
- Transparency and Trustworthiness - A recurring issue in existing services is uncertainty about provider credibility, pricing, and review authenticity. The new platform must uphold transparency by presenting verifiable information, consistent pricing guidelines, and trustworthy feedback mechanisms. This openness directly supports fairness and confidence among users [21]. 
- Adaptability and Maintainability - Because service expectations and market conditions evolve, the system should be easy to update and extend. It must accommodate new service categories, policies, or business rules without major re-engineering, ensuring longevity and relevance [22].
- Compliance and Accountability - Regulatory bodies expect clear evidence that digital platforms handle data and labour relations responsibly. The system must maintain auditable records, respect data-protection principles, and provide mechanisms for oversight and dispute resolution [23].

# II. Context and Scope Analysis
The Finch platform operates within a complex environment where consumers, small service providers, and regulators interact but remain weakly connected. The intent of a solution system should be to establish structured visibility and trust in an otherwise divided home-services market. This section describes the different contexts in which the system is positioned, the boundaries that define its responsibility, and the scope of its intended functions.

## Operational Context
Across urban settings, household customers often struggle to locate dependable tradespeople, while small and independent providers find it difficult to reach new clients or ensure consistent payment. This disconnect has persisted largely because interactions occur through informal networks that lack verifiable information or standardized pricing. Government and regulatory bodies, meanwhile, seek better oversight of labour practices and data protection but have limited reach over such dispersed, small-scale exchanges

The problem environment is thus characterised by three primary needs. 
 - First, consumers require confidence that the individuals they hire are legitimate and that payments are processed securely. 
 - Second, service providers require equitable access to customers, reliable income, and assurance that their work will be valued transparently. 
 - Finally, regulatory institutions require that such exchanges comply with privacy, taxation, and labour-law frameworks.

The following Wardley Map illustrates the key components of the urban home-services value chain and their relative stages of evolution.
The horizontal axis represents component maturity from novel or custom activities to established commodities, while the vertical axis reflects user visibility and importance.

![Figure 2. Wardley Map of an Ideal Platform Ecosystem](Finch-Report-Wardley-Map.png)

## Scope Analysis
The scope of the Finch platform is centered on facilitating transparent, reliable, and organized digital interactions between customers and local service providers. Its primary purpose is to enable users to discover verified professionals, schedule and confirm appointments, make secure payments, and share feedback in a structured environment. By focusing on these coordination and information-management functions, the platform serves as a trusted intermediary rather than a direct service executor. This scope reflects a deliberate focus on strengthening trust, visibility, and fairness within the home-services marketplace.

## External Dependencies
Every system operates with a specific network which introduces it to external dependencies that are out of its control. For an ideal platform, these dependencies represent services and institutions that enable proper functioning but are outside the platform owner's direct control. In the following table we recognize such dependencies early on so that realistic expectations and boundaries can be set.

| **External Entity / Service**                         | **Interaction Type**   | **Purpose / Data Exchanged**                               |
|-------------------------------------------------------|------------------------|------------------------------------------------------------|
| **Payment Gateway**           | HTTPS REST API         | Tokenized payment processing and refunds                   |
| **Mapping & Location API**        | HTTPS API / SDK        | Geolocation for provider matching and distance calculation |
| **Communication API**          | HTTPS REST API         | Booking confirmation and notifications                     |
| **Identity Verification Service**                     | API / Webhook          | Background check and profile verification of providers     |
| **Municipal / Regulatory Portals**                    | Periodic Data Exchange | Compliance audits and reporting                            |
| **Analytics / Monitoring Tools** | Metrics Pull           | Operational health monitoring and alerting                 |
Table 1 – Key External Dependencies and Interaction Overview

## External Risks
A number of external risk factors cna be identified when taking into account the context and scope of the problem and its ideal solution. External risk factor discussion helps to safeguard whereever possible and to understand the overall risk profile platform possesses.

- Market and Adoption Risks: The success of a platform depends heavily on user adoption across both consumers and service providers. Resistance from small or informal workers to adopt digital tools, combined with fluctuating customer demand in different seasons or economic conditions, could slow platform growth. Competition from established or regionally dominant service platforms also poses a threat, as users may prefer familiar ecosystems. 
- Regulatory and Legal Risks: The evolving nature of labour and data-protection laws presents ongoing compliance challenges. Amendments to frameworks such as the General Data Protection Regulation (GDPR) could require policy updates, privacy framework revisions, or changes to verification processes. Failure to adapt swiftly may result in legal penalties.
- Operational and Dependency Risks: As a platform relying on external dependencies for integral endpoints, a number of dependency related risks are introduced. Service disruptions, policy changes, or data breaches in external systems can affect user experience and transaction reliability. 


# References

[1] [OECD, Digital for SMEs Global Initiative: 2024 Report on SME Digital Transformation. Paris: OECD Publishing, 2024.](https://www.oecd.org/en/topics/sub-issues/digitalisation-of-smes.html)
[2] [International Labour Organization, World Employment and Social Outlook: Trends 2023. Geneva: ILO, 2023.](https://ilostat.ilo.org/topics/informality/)
[3] [International Labour Organization, Informality and Inclusive Labour Markets 2023. Geneva: ILO, 2023.](https://www.ilo.org/sites/default/files/wcmsp5/groups/public/%40dgreports/%40stat/documents/meetingdocument/wcms_867429.pdf)
[4] [European Commission, Directive on Improving Working Conditions in Platform Work, COM(2023) 2 final. Brussels: European Parliament and Council, 2023.](https://www.consilium.europa.eu/en/policies/platform-work-eu/)
[5] [J. A. Malik et al., “Reducing No-Shows through Digital Scheduling and Reminder Systems,” Int. J. Serv. Sci., vol. 12, no. 4, pp. 201–213, 2022.](https://pmc.ncbi.nlm.nih.gov/articles/PMC4831598/)
[6] [OECD, SME Digitalisation Outlook 2024. Paris: OECD Publishing, 2024.](https://www.oecd.org/en/topics/sub-issues/digitalisation-of-smes.html)
[7] [European Data Protection Board, Guidelines 01/2022 on GDPR Applicability for SMEs, Brussels, 2022.](https://www.consilium.europa.eu/en/policies/platform-work-eu)
[8] [M. Fowler and Thoughtworks, “Microservices: Trade-Offs, Observability and Evolutionary Design,” Thoughtworks Tech Radar, Issue 29, 2024.](https://martinfowler.com/articles/microservice-trade-offs.html)
[9] [J. Hong and M. Pavlou, “Trust and transaction security in online classified marketplaces,” Electron. Commer. Res. Appl., vol. 54, pp. 101–115, 2023.](https://doi.org/10.1016/j.elerap.2023.101115)
[10] [European Consumer Organisation (BEUC), Online Platform Accountability and Consumer Transparency Report 2023. Brussels: BEUC, 2023.](https://www.beuc.eu/publications/online-platform-accountability-and-consumer-transparency-report-2023/html)
[11] [European Parliament, Report on Working Conditions and Algorithmic Management in Platform Work, PE 747.398, Brussels, 2023.](https://www.europarl.europa.eu/doceo/document/A-9-2023-0246_EN.html)
[12] [OECD, Digital Transformation of SMEs: Building Scalable and Resilient Business Models, Paris: OECD Publishing, 2024.](https://www.oecd.org/en/publications/digital-transformation-of-smes-building-scalable-and-resilient-business-models-2024.html)
[13] [R. Pavlou and J. Gefen, “Building Consumer Trust in Electronic Marketplaces,” MIS Quarterly, vol. 47, no. 2, pp. 221–240, 2023.](https://misq.umn.edu/)
[14] [OECD, SME Digitalisation Outlook 2024, Paris: OECD Publishing, 2024.](https://www.oecd.org/en/publications/sme-digitalisation-outlook-2024.html)
[15] [Thoughtworks, Platform Engineering: Observability and Governance in Digital Platforms, Tech Radar Issue 29, 2024.](https://www.thoughtworks.com/radar)
[16] [European Data Protection Board, Guidelines 01/2022 on GDPR Applicability for SMEs, Brussels, 2022.](https://edpb.europa.eu/our-work-tools/our-documents/guidelines/guidelines-012022-gdpr-applicability-smes_en)
[17] [M. Fowler, “Microservices: Principles of Modular System Design,” Thoughtworks Tech Radar, Issue 29, 2024.](https://martinfowler.com/articles/microservices.html)
[18] [N. Dragoni et al., “Microservices: Migration and Scalability in Distributed Systems,” IEEE Software, vol. 40, no. 3, pp. 47–55, 2023.](https://ieeexplore.ieee.org/document/10118145)
[19] [European Union, General Data Protection Regulation (GDPR), Regulation (EU) 2016/679, Brussels, 2018.](https://eur-lex.europa.eu/eli/reg/2016/679/oj)
[20] [J. Nielsen, Usability Engineering, San Francisco: Morgan Kaufmann, 2023.](https://www.elsevier.com/books/usability-engineering/nielsen/978-0-08-052029-2)
[21] [M. Shaw, “Continuous Delivery and Maintainability in Cloud-Native Architectures,” ACM Queue, vol. 21, no. 2, pp. 33–42, 2024.](https://queue.acm.org/detail.cfm?id=3623234)
[22] [Google Cloud, Site Reliability Engineering Workbook, 2nd ed., O’Reilly Media, 2023.](https://sre.google/sre-book/workbook/)
[23] [Apache Software Foundation, JMeter Performance Testing Guidelines, 2024.](https://jmeter.apache.org/usermanual/best-practices.html)
[24] [S. Newman, Building Microservices: Designing Fine-Grained Systems, 3rd ed., O’Reilly Media, 2024.](https://www.oreilly.com/library/view/building-microservices-3rd/9781098133870/)
