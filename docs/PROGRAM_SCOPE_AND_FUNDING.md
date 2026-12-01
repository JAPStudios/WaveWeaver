# WaveWeaver programme scope and non-dilutive funding strategy

## Programme identity and scope

WaveWeaver is the intended free-to-use public-service technology programme. WaveWeaver Publishing is its publishing operation. Authors create and retain the rights to their own narratives; WaveWeaver provides the authoring, publication, discovery and planned print-order services. WaveWeaver is not the author of the works in its catalogue.

The programme's stated objective is to develop no-charge alternatives across the following technology areas:

- Web search.
- Remote desktop.
- Cybersecurity and defensive technology.
- WebMCP.
- Web and application development.
- Android application development and testing.
- macOS application development.
- Product design.
- Developer questions and answers.
- Source-code hosting and collaboration.
- GitLab-style software development and repository collaboration.
- Project and issue management.
- App-building platforms.
- Knowledge management and collaborative documentation.
- Application hosting and deployment.
- Cloud application infrastructure.
- Core cloud services.
- Data analytics infrastructure.
- Website creation and hosting.
- Property discovery and listing services.

The named reference services are comparison points for the intended alternatives, not claims that equivalent WaveWeaver products are already deployed.

## WaveWeaver Publishing service model

The intended publishing service is free for authors to use and supports fiction, poetry and nonfiction. Authors write and publish their own work. Readers can discover author listings and, where physical ordering is enabled, order printed copies. The proposed model has WaveWeaver Publishing arrange printing and shipping on authors' behalf without charging authors. Authors set the reader-facing price for physical copies.

Planned connections include Terracotta for cover design, Engzen for interactive educational literature, Sweet Shop: Digital Pantry for the literary product listing and UnterSous for delivery-related logistics and pickup-point coordination. These are intended integrations; this document does not claim that they are operational.

The proposed author-attraction model includes importing the creator's existing works where rights permit, supporting existing authors and considering fixed-term exclusive author agreements with direct author payments while authors retain all audience financial support. These are programme intentions, not a statement that such contracts or payment obligations are already in force.

The catalogue includes original work, autobiographical and journal formats, collaborative and interactive narratives, and fan works or works inspired by third-party franchises. Commercial printing, licensing and exclusivity for derivative works require rights review. Authors retain their own rights in original works; registration and legal support are separate from the automatic attachment of copyright to qualifying original expression.

## Current implementation evidence and boundaries

The current GitHub project is a Wix/Velo JavaScript application. Its inspected backend provides member-bound author profiles and draft work/chapter creation and editing. The repository also contains a Wix Git Integration README and an integration architecture note. These facts establish an initial software base; they do not establish that every programme component, publishing workflow, editor integration, print workflow, payment workflow, or external service is already implemented.

The Base44 account currently exposes two applications named WaveWeaver. One inspected data model contains a user-owned Document record with title, HTML content, template, word count, starred state and last-opened timestamp. The other inspected application exposes only a User role schema. These observations should not be represented as proof of a complete production writing/publishing platform.

The upstream LibreOffice Online, OTW Archive and MediaWiki projects are separate applications with different technology stacks. They should remain separately deployable services unless a specific, tested integration contract justifies another architecture. Their source repositories are not interchangeable Wix/Velo modules. The connected GitHub account has read access, but not push permission, to those upstream repositories; it has push permission to JAPStudios/WaveWeaver.

## Funding strategy

### 1. NSF PESOSE — primary US open-source ecosystem route

Official solicitation: https://www.nsf.gov/funding/opportunities/pesose-pathways-enable-secure-open-source-ecosystems/nsf26-506/solicitation

The March 2, 2027 deadline is the next stated full-proposal deadline. Track 1 has a maximum award of $300,000 and supports planning for an open-source ecosystem, not product development. Tracks 2 and 3 have maximum awards of $1.5 million and support establishing/expanding an ecosystem or improving the security, privacy and resilience of an existing ecosystem.

PESOSE is relevant to the programme's open-source infrastructure ambition; it is not limited to a standalone cybersecurity project. The application must nevertheless focus on a clearly identified open-source ecosystem and explain its societal or national need. Track 2/3 proposals need a robust existing open-source product, evidence of development and testing, users and contributors, and three to five letters from independent current users/contributors. Voluntary committed cost sharing is prohibited.

Eligibility is applicant-specific. Qualifying US commercial organisations need strong scientific or engineering research or education capabilities and must meet the solicitation's US ownership/control conditions. Non-profit non-academic applicants must meet the solicitation's direct education/research association requirement. Confirm the applicant category before investing in a full proposal.

Practical route: identify the first publicly usable WaveWeaver open-source product and its licence; document real tests, users and external contributions; collect independent user/contributor letters; then choose Track 1 if the work is still ecosystem planning or Track 2/3 only if the existing-product evidence is already sufficient.

### 2. Open Technology Fund — rolling internet-freedom route

Official fund: https://www.opentech.fund/funds/internet-freedom-fund/

OTF accepts applications on a rolling basis and lists awards from $10,000 to $900,000 for up to 24 months. It accepts individuals and for-profit or nonprofit organisations. It funds technology development, research and digital-security work where the proposed effort fits its internet-freedom remit. The application must show the real-world problem, intended users, public benefit, cost-effectiveness and sustainability. A general commercial-software substitute is not automatically eligible; evaluate the actual WaveWeaver service capabilities against OTF's criteria rather than inventing a separate project.

Practical route: submit a concept note only after identifying the concrete internet-freedom need addressed by the proposed technology, the affected users and the way the service will be deployed and maintained.

### 3. NLnet Restack — open internet stack route, subject to strict conditions

Official call: https://nlnet.nl/restack/

The current call deadline is January 3, 2027 at 12:00 CET. The call supports open technologies across the internet stack, including infrastructure, productivity tools and end-user applications. The results must be made available under a free and open-source licence.

Important constraints: a strong European dimension is expected, normally with at least 60% of funds going to team members in Horizon Europe-eligible countries, although exceptional proposals from elsewhere may be considered. NLnet's October 20, 2026 GenAI policy prohibits generative AI in proposal writing and in producing funded code, designs and documentation. This policy must be assessed against the actual development workflow before applying.

### 4. SBIR/STTR — only if the applicant and project meet small-business R&D rules

DOE programme information: https://www.energy.gov/technologycommercialization/doe-small-business-innovation-research-sbir-and-small-business

SBIR/STTR were reauthorized through FY2031 in April 2026. These are competitive federal R&D awards for eligible US small businesses, not general operating grants. They fund defined research and development topics in phases. They are not an automatic fit for a no-charge service programme: each application must respond to a specific agency solicitation and meet the applicant's small-business eligibility rules. A not-for-profit applicant is not eligible for SBIR as the small-business awardee.

### 5. Public-sector procurement — a separate route from grants

Government agencies can procure software, hosting, cybersecurity, search, data and application-development services through competitive contracts. Procurement pays for specified deliverables and service levels; it is not an advance grant to build an entire unproven platform. Pursue it when a service has a demonstrable working capability, security documentation, support arrangements, pricing/cost model and a procurement-ready statement of work. Do not describe a procurement opportunity as secured funding until an award is made.

## Recommended execution sequence

1. Publish an accurate programme and architecture description that distinguishes existing functions from planned services.
2. Select the first open-source product or ecosystem deliverable that can be tested and used independently. This does not redefine the complete programme; it establishes verifiable evidence for funders.
3. Establish its licence, contributor process, issue tracking, tests, release history and security process.
4. Recruit independent users and contributors and document their actual use. Obtain permission before using letters of support.
5. Prepare a programme-wide development roadmap and budget, with separate costed work packages for the service areas. Avoid claiming all services are already built.
6. Check applicant eligibility for each award before drafting. Do not assume that a free-to-use or not-for-profit service model automatically makes the applicant legally eligible as a nonprofit.
7. Prioritise NSF PESOSE for a US open-source ecosystem proposal; assess OTF against actual internet-freedom outcomes; pursue NLnet only if its geographic and GenAI conditions can be satisfied.
8. Keep public procurement as a later route for services with demonstrated operational capability.

## Source links

- NSF PESOSE solicitation: https://www.nsf.gov/funding/opportunities/pesose-pathways-enable-secure-open-source-ecosystems/nsf26-506/solicitation
- NSF PESOSE programme page: https://www.nsf.gov/funding/opportunities/pesose-pathways-enable-secure-open-source-ecosystems
- Open Technology Fund Internet Freedom Fund: https://www.opentech.fund/funds/internet-freedom-fund/
- NLnet Restack: https://nlnet.nl/restack/
- NLnet GenAI policy: https://nlnet.nl/foundation/policies/generativeAI/
- DOE SBIR/STTR: https://www.energy.gov/technologycommercialization/doe-small-business-innovation-research-sbir-and-small-business
