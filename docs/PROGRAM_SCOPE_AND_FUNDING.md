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

The catalogue includes original work, autobiographical and journal formats, collaborative and interactive narratives, and fan works or works inspired by third-party franchises. Commercial printing, licensing and exclusivity for derivative works require rights review. Authors retain their own rights in original works; copyright protection and registration are distinct matters.

## Current implementation evidence and boundaries

The current GitHub project is a Wix/Velo JavaScript application. Its inspected backend provides member-bound author profiles and draft work/chapter creation and editing. The repository README describes Wix Git Integration and Wix CLI. Its package manifest lists Wix modules, the Wix CLI, ESLint and React. These facts establish an initial software base; they do not establish that every programme component, publishing workflow, editor integration, print workflow, payment workflow, or external service is already implemented.

The repository is public, but the checked root paths `LICENSE`, `LICENSE.md`, `LICENSE.txt`, `COPYING` and `COPYING.md` were not present. A public GitHub repository without a published licence is not thereby an open-source product with permission for reuse, modification and redistribution. Select and publish an appropriate licence after reviewing ownership and all included dependencies before presenting this repository as an open-source product to a funder.

The Base44 account currently exposes two applications named WaveWeaver. One inspected data model contains a user-owned Document record with title, HTML content, template, word count, starred state and last-opened timestamp. The other inspected application exposes only a User role schema. These observations should not be represented as proof of a complete production writing/publishing platform.

The upstream LibreOffice Online, OTW Archive and MediaWiki projects are separate applications with different technology stacks. They should remain separately deployable services unless a specific, tested integration contract justifies another architecture. Their source repositories are not interchangeable Wix/Velo modules. The connected GitHub account has read access, but not push permission, to those upstream repositories; it has push permission to JAPStudios/WaveWeaver.

## Funding strategy

### 1. NSF PESOSE — strongest US open-source ecosystem route, after licensing and eligibility work

Official solicitation: https://www.nsf.gov/funding/opportunities/pesose-pathways-enable-secure-open-source-ecosystems/nsf26-506/solicitation

The next full-proposal deadline is March 2, 2027, by 5 p.m. in the submitting organisation's local time. Track 1 has a maximum budget of $300,000 for up to one year and supports scoping and planning, not product development. Tracks 2 and 3 have maximum budgets of $1.5 million for up to two years. Track 2 establishes or expands a sustainable ecosystem around a robust, promising open-source product; Track 3 improves the safety, security and privacy of an existing ecosystem.

PESOSE is not restricted to a standalone cybersecurity project. Its solicitation describes open-source products and ecosystems in fields including cloud computing, banking, healthcare, education, mobility and national security. The WaveWeaver programme's range of alternatives is therefore not categorically outside the subject matter. The application must still identify the specific open-source product being transitioned, its societal or national need, and a credible ecosystem plan.

A critical threshold applies to every track: the proposal must point to an existing publicly available open-source product and describe its development/testing model, dissemination, user base and contributor base. The solicitation also requires three to five letters of collaboration from independent third-party current users and/or contributors. Track 1 is not a way to obtain funding to build a first product from nothing; it funds planning for an open-source ecosystem around an existing product. Tracks 2 and 3 require correspondingly stronger product and ecosystem evidence.

The current WaveWeaver repository has no licence file at the checked standard root paths. That should be corrected before claiming it is an open-source product. A licence decision must account for rights in the code, Wix dependencies, third-party components and the intended distribution model.

Eligible lead applicants include US-based and US-owned/controlled for-profit organisations with strong scientific or engineering research or education capabilities; qualifying US nonprofit non-academic organisations directly associated with education or research; US institutions of higher education; state and local governments; and other specified entities. A for-profit organisation must meet the solicitation's ownership/control and capability requirements. An unaffiliated individual cannot submit alone. The PI must be an employee of the eligible lead organisation and normally resident in the US. Eligibility must be confirmed for the actual applicant before preparing the proposal.

No voluntary committed cost sharing is permitted. Track 1 and Track 2 awardees must participate in the required I-Corps for PESOSE experiential activities.

Practical route: choose and license a real public product in the WaveWeaver programme; establish tests, releases, user evidence and outside contributions; obtain three to five genuine independent user/contributor letters; then select the track that matches the product's actual maturity. Do not describe planned services as deployed.

### 2. Open Technology Fund Internet Freedom Fund — rolling route only for genuine internet-freedom outcomes

Official fund: https://www.opentech.fund/funds/internet-freedom-fund/

OTF accepts concept notes on a rolling basis through a two-stage process. Its published award range is $10,000 to $900,000 for up to 24 months, with a stated preference for projects seeking approximately $50,000 to $200,000 for six to twelve months. It accepts individuals and organisations, including for-profit and nonprofit applicants.

OTF funds technology development, research and digital-security projects that advance internet freedom. A general-purpose competitor to commercial software is not automatically eligible. The application must identify the concrete freedom problem, affected communities, how the technology will address it and how the result will be deployed. Among WaveWeaver's listed areas, privacy-preserving search, secure communications, anti-censorship or defensive tools may have a credible fit if those are actual intended capabilities and the user need is evidenced. Do not relabel unrelated product development as internet freedom work.

### 3. NLnet Restack — open internet infrastructure, with geographic and GenAI restrictions

Official call: https://nlnet.nl/restack/

The current call closes January 3, 2027 at 12:00 CET. The published project range is €5,000–€50,000, with potential to scale up where proven potential exists. It explicitly supports free/open-source software and hardware, infrastructure, end-user applications, security, testing, documentation, usability and project management.

A strong European dimension is required. The usual route is to have team members in Horizon Europe-eligible countries receive at least 60% of the funding; exceptional proposals from elsewhere may be considered, but this is not the default. The current call excludes AI-related projects unless they meet the stated exception for widely used AI directly relevant to the stack.

NLnet's GenAI policy 2.0, effective October 20, 2026, prohibits generative AI in proposal writing and in producing funded code, designs and documentation. Read-only review is allowed, and there is an accessibility exception where AI is needed as assistive technology; use must be disclosed. Existing significant AI-generated code must also be disclosed. This is a major compatibility issue if the funded work or proposal would continue to be produced using generative AI.

### 4. SBIR/STTR — only for eligible for-profit small-business R&D

DOE programme information: https://www.energy.gov/technologycommercialization/doe-small-business-innovation-research-sbir-and-small-business

SBIR/STTR were reauthorized through September 30, 2031. DOE states that participation is limited to for-profit US small businesses meeting Small Business Administration eligibility requirements. These are competitive, phased R&D awards tied to specific agency topics, not general operating grants. They may be relevant only if a particular WaveWeaver technology solves a defined DOE research problem and the applicant meets the small-business rules. A nonprofit applicant cannot be the SBIR awardee.

### 5. Public-sector procurement — later revenue for demonstrated services

Government agencies can procure software, hosting, cybersecurity, search, data and application-development services through competitive contracts. Procurement pays for specified deliverables and service levels; it is not an advance grant to build an unproven platform. Pursue it when a service has a demonstrable working capability, security documentation, support arrangements, a cost model and a procurement-ready statement of work. Do not describe a procurement opportunity as secured funding until an award is made.

## Recommended execution sequence

1. Keep the complete programme scope intact while preparing a separate, evidence-based development roadmap and costed work packages for its service areas.
2. Resolve the WaveWeaver code licence and confirm that the code and dependencies can legally be released under it.
3. Distinguish implemented functions from planned ones, with tests, releases and public demonstrations for each implemented capability.
4. Build an actual user and contributor base. For NSF PESOSE, secure three to five letters from independent current users and/or contributors; do not substitute general endorsements from people who have not used or contributed to the product.
5. Prepare a realistic budget covering engineering, testing, security, hosting, accessibility, documentation, maintenance and the publishing service's proposed printing/fulfilment costs where the chosen fund permits them.
6. Confirm the legal applicant's eligibility and the named principal investigator's eligibility before applying.
7. Prioritise NSF PESOSE if the licensed open-source product, independent users/contributors and eligible applicant can be established by March 2, 2027. Assess OTF only against a genuine internet-freedom use case. Pursue NLnet only if the European funding allocation and GenAI rules can be met.
8. Keep public procurement as a later route for services with demonstrated operational capability.

## Source links

- NSF PESOSE solicitation: https://www.nsf.gov/funding/opportunities/pesose-pathways-enable-secure-open-source-ecosystems/nsf26-506/solicitation
- NSF PESOSE programme page: https://www.nsf.gov/funding/opportunities/pesose-pathways-enable-secure-open-source-ecosystems
- Open Technology Fund Internet Freedom Fund: https://www.opentech.fund/funds/internet-freedom-fund/
- NLnet Restack: https://nlnet.nl/restack/
- NLnet Restack eligibility: https://nlnet.nl/restack/eligibility/
- NLnet GenAI policy 2.0: https://nlnet.nl/foundation/policies/generativeAI/2.0/
- DOE SBIR/STTR: https://www.energy.gov/technologycommercialization/doe-small-business-innovation-research-sbir-and-small-business
