# WaveWeaver funding and PESOSE readiness

Status date: 1 December 2026  
Repository reviewed: https://github.com/JAPStudios/WaveWeaver  
Funding opportunity reviewed: NSF solicitation 26-506, PESOSE

## Project definition

WaveWeaver is intended to be a free publishing and writing service. Authors create and publish narratives through the service. Readers can discover works and, where an author enables physical editions, order copies using an author-set reader price. WaveWeaver Publishing is the publishing business name (DBA) associated with the publishing operation. The stated model is that authors are not charged for publishing and retain their independent work; the publishing operation coordinates printing and shipping.

The catalogue is intended to include fiction, poetry and nonfiction; serial narratives, short stories, journals, collaborative writing, interactive/choice-based literature and educationally interactive literature. The examples supplied for the project include original concepts and works based on established entertainment franchises. They demonstrate intended breadth, but they do not by themselves establish publication rights or permission to commercially print derivative works.

The broader development ambition is to build a not-for-profit competitor to the services named in the project brief: web search; remote desktop; Daybreak Defense Factory; WebMCP; web-app creation; Android app testing; macOS app development; product design; Stack Overflow for Agents; GitHub; GitLab; Linear; Base44; Notion; Render; Railway; AWS Core; AWS Data Analytics; Wix; and Zillow. This is an ambition spanning multiple product categories, not a claim that the current WaveWeaver code already implements those products. Each category needs its own product definition, technical scope, user need, interfaces and evaluation criteria before it can be costed or represented as an existing capability.

## Verified repository baseline

The public repository's default branch is `main`. The repository tree reviewed on 1 December 2026 contains a Wix/Velo project structure, a backend web module, page-code files, a package manifest, Wix configuration and a GitHub Actions validation workflow.

The inspected backend module currently provides these member-authenticated draft functions:

- Retrieve the signed-in member's author profile.
- Create one author profile for a signed-in member.
- Create a draft work associated with that author's profile.
- Update the author's own draft work.
- Create a draft chapter for the author's own draft work.
- Update the author's own draft chapter.

The backend uses the Wix Members and Data APIs and checks author ownership before modifying works and chapters. Draft works are initialized with an `UNDECLARED` rights category, `PENDING` rights-clearance status, and `DRAFT` publication status. The inspected module does not contain a public publishing/release operation, reader discovery/search API, reader purchase flow, print-provider fulfilment integration, author payout implementation, or the broad developer/cloud/property services listed above. Their absence from this inspected module is not proof that no related Wix configuration exists elsewhere; those features were not verified in this repository review.

A GitHub Actions workflow named “WaveWeaver backend and page-code validation” runs syntax checks and ESLint. The current workflow runs on pushes to `main` and the active `waveweaver/**`, `repair/**`, `engineering/**`, `research/**` and `funding/**` branch namespaces. Pull-request validation is path-filtered to the package manifest/lockfile, backend code, page code and the workflow itself. The earlier branch-only push restriction has been removed in commit `6aff0769f320a19a31b24b1710a1b837d0bae1d6`.

The repository does not currently contain a root licence file in the reviewed tree. A public GitHub repository without an explicit licence does not grant general permission to use, modify or redistribute its code. No licence has been selected in this document; that is a project-owner decision and should not be silently assumed.

## Funding fit: NSF PESOSE

The relevant opportunity is NSF solicitation 26-506, Pathways to Enable Secure Open-Source Ecosystems (PESOSE). The next listed full-proposal deadline is 2 March 2027, by 5 p.m. in the submitting organization's local time.

- Track 1: up to $300,000 for up to one year; scoping and planning only, not product development.
- Track 2: up to $1,500,000 for up to two years; establish or expand a sustainable ecosystem based on a robust, promising existing open-source product.
- Track 3: up to $1,500,000 for up to two years; improve safety, security and privacy of an existing open-source ecosystem.

PESOSE is not a general-purpose publishing grant. It funds the transition of science- and engineering-focused open-source products into sustainable ecosystems. It explicitly calls for an existing publicly available open-source product, a description of its current development and testing, dissemination methods, user and contributor bases, the problem addressed, and evidence that the team is qualified. Track 2 additionally requires a detailed licensing approach, build/test infrastructure, security and quality processes, ecosystem governance, sustainability and measurable milestones. Three to five collaboration letters from independent current users and/or contributors are required; they must describe actual contributions and continued participation, not merely endorse the idea. Track 1 and Track 2 awardees must participate in I-Corps for PESOSE activities.

Official sources:
- Solicitation: https://www.nsf.gov/funding/opportunities/pesose-pathways-enable-secure-open-source-ecosystems/nsf26-506/solicitation
- Programme page: https://www.nsf.gov/funding/opportunities/pesose-pathways-enable-secure-open-source-ecosystems

## Eligibility checks before an application

The applicant must be a qualifying US-based organization in one of the solicitation's eligible categories. For-profit applicants must be US-based and US-owned and controlled, with strong scientific or engineering research/education capabilities. Eligible nonprofit applicants are specified US nonprofit, nonacademic organizations directly associated with educational or research activities; nonprofit status alone is not sufficient. The PI must meet the solicitation's employment and US-residency requirements for the applicant type. The legal applicant must be identified accurately: a DBA is a trade name, not by itself a separate applicant entity.

Do not submit until the applicant's legal form, US location, ownership/control (if applicable), PI employment status, UEI/SAM.gov status and authority to accept federal funds have been checked against the solicitation. This document does not assert that WaveWeaver Publishing or any associated organization already satisfies these requirements.

## Work required to make the software case credible

1. Confirm the product boundary. Identify the specific existing open-source software product proposed for PESOSE. Do not bundle every competitor category into one undifferentiated product claim. Define which capabilities are part of the proposed ecosystem and which are separate future products.
2. Establish licensing. Select and apply an appropriate open-source licence to the code intended for public use. Review third-party dependencies, assets and contributions for compatible licensing. Do not publish a licence choice without the project owner's approval.
3. Establish a reproducible build and test process. Document the supported runtime, dependency installation, build, test and release commands; make CI run on the intended branches; add meaningful automated tests beyond syntax and lint checks.
4. Complete and test the core publishing workflow. Validate author registration, author profile, work and chapter creation/editing, draft persistence, publication review, publication/retraction, public reading, discovery and permissions. Distinguish implemented, tested, deployed and planned functionality.
5. Complete rights and safety controls. Retain the draft rights-declaration and clearance states, then define evidence and review steps before publication or print fulfilment. Establish author ownership and licence terms, takedown/counter-notice handling, privacy, account security, age-appropriate access and content-rating/warning rules. Franchise-based fan works require separate rights review, especially before commercial printing.
6. Establish real ecosystem evidence. Record actual independent users, contributors, issues, pull requests, releases, deployments, feedback and use cases. Obtain three to five eligible collaboration letters only from independent current users/contributors who can truthfully describe their contributions and future involvement.
7. Define governance and sustainability. Document who maintains the project, how decisions are made, how security reports are handled, how releases are reviewed, how contributors are onboarded and how the service remains available without charging authors for publication.
8. Build a measurable evaluation plan. Select metrics that can actually be collected, such as successful author onboarding, draft save/recovery reliability, publication workflow completion, accessibility findings, security defects resolved, release frequency, active independent contributors, reader discovery and fulfilment accuracy. Establish baselines before setting numerical targets.

## Separate publishing operations from software development

The software-development budget and the publishing-operation budget should be separately modelled.

Software and ecosystem costs may include engineering, testing, accessibility, security review, hosting, storage, build infrastructure, documentation, contributor support and governance, subject to the funder's cost rules.

Publishing-operation costs may include editorial and rights review, print proofs, per-copy manufacturing, packaging, shipping, returns, customer support and any separately funded author-exclusive contracts. Do not assume PESOSE will cover all of these publishing costs. For physical orders, calculate the full unit economics for each print provider and delivery route. If authors set the reader-facing price and retain audience support, the order flow must still identify who pays manufacturing and fulfilment costs and how those costs are recovered without charging authors.

## Proposed application work plan

- December 2026: confirm legal applicant and eligibility; define the specific open-source product; obtain project-owner licence decision; map implemented versus planned features.
- January 2027: complete repository and rights audit; strengthen CI and automated tests; document security, privacy, governance and build/release processes; gather verifiable usage and contribution evidence; prepare the evaluation plan and budget.
- Before 2 March 2027: confirm the applicant can meet NSF submission requirements; secure three to five valid independent collaboration letters; complete the proposal against the current PAPPG and PESOSE solicitation; submit only if all eligibility and evidence requirements are met.

This is a readiness plan, not a claim that the project is currently eligible, that collaborators have agreed, or that funding has been awarded.

## Decisions that must not be invented

- The legal applicant and its legal/tax classification.
- The open-source licence.
- The exact technical product boundary for a PESOSE proposal.
- Which listed competitor categories are included in the first funded work programme.
- The print providers, unit costs, delivery costs and allocation of reader payments.
- Any exclusive author-contract amounts or commitments.
- Independent users, contributors, partners or letters of collaboration.

## Source snapshot

Repository tree and files reviewed:
- https://github.com/JAPStudios/WaveWeaver
- https://github.com/JAPStudios/WaveWeaver/blob/main/src/backend/waveweaver.web.js
- https://github.com/JAPStudios/WaveWeaver/blob/main/src/backend/permissions.json
- https://github.com/JAPStudios/WaveWeaver/blob/main/.github/workflows/waveweaver-backend-validation.yml
- https://github.com/JAPStudios/WaveWeaver/blob/main/package.json


## Additional verified funding routes and eligibility gates

Status date: 1 December 2026. These routes are separate from PESOSE and must not be treated as interchangeable sources of operating cash.

### CLMP 2027 Professional Development Consulting Program

The 2027 cycle closes 11 January 2027 at 11:59 p.m. ET. It supports 10–20 hours with a professional consultant for organizational-capacity work such as distribution, website development, fundraising, marketing and operations. The applicant must be a US-based literary magazine or press, have published at least one title or issue within the previous 18 months, publish more than 50% fiction, poetry, creative nonfiction, drama and/or literary reviews, not be a hybrid publisher or self-publisher, and have a consultant confirmed before applying. Award funds are paid directly to the consultant, not as unrestricted cash to the publisher. Eligibility depends on WaveWeaver's actual publication record and publishing model.

Official guidelines: https://www.clmp.org/funding-for-publishers/professional-development-consulting-program/

### CLMP / NYSCA 2027 NYTAP Regrant

The 2027 application deadline is 11 January 2027 at 11:59 p.m. ET. Awards are $2,500, $5,000 or $7,500 for capacity-building projects, not routine publishing expenses. Applicants must be New York State-based literary magazines or presses, be nonprofit organizations or use a New York-based fiscal sponsor, have published at least one title or issue in the previous 18 months, publish primarily literary work (over 50% fiction, poetry, creative nonfiction, drama and/or literary reviews), and not be hybrid publishers or self-publishers. A DBA is not a separate legal applicant. If the actual applicant is a for-profit business, this route is unavailable without a qualifying nonprofit applicant structure; if the project owner does not want a fiscal sponsor, the applicant itself must satisfy the nonprofit requirement.

Official guidelines: https://www.clmp.org/funding-for-publishers/nysca-nytap-regrant-program/

### Lyrasis Catalyst Fund 2027

The cycle opens 11 January 2027 and closes 7 March 2027. The two categories are Small Grants up to $14,999 and Large Grants from $15,000 to $50,000. Only Lyrasis members may submit. The fund favours community-driven projects with cross-institutional value, open infrastructure, open source and benefit to libraries, archives, museums and related research communities. A proposal would need a clearly defined shared-infrastructure use case and membership eligibility; the fund is not a general subsidy for the publishing business.

Official programme: https://lyrasis.org/catalyst-fund/  
Official FAQ: https://lyrasis.org/catalyst-fund-faq/

### Interledger Foundation 2027 Digital Financial Services Grant

The expression-of-interest deadline is 11 December 2026 at 11:59 p.m. ET. Up to three awards of $350,000 may support an 18-month implementation integrating Interledger/Rhyza and Open Payments into a real-world digital financial service. The programme is aimed at financial-service providers with technical, operational and regulatory readiness. It is not a fit for WaveWeaver's publishing platform unless the actual applicant is a qualifying financial-service provider and the funded project is a genuine payment-network deployment. It must not be presented as general software-development funding.

Official programme: https://www.interledger.org/grant/innovation/financial-services/  
Eligibility and EOI: https://submit.interledger.org/submit/369477/2027-digital-financial-services-grant-expression-of-interest/eligibility

### Funding order and practical decision

1. Determine the actual legal applicant, its legal form, ownership/control, tax classification, authority to contract and ability to receive restricted grant funds. WaveWeaver Publishing is the publishing DBA, not automatically a separate legal entity.
2. For publishing-specific support, check the CLMP 2027 consulting programme first only if the publication-history, literary-share, publisher-type and consultant requirements can be documented. Treat it as paid consultancy rather than cash operating capital.
3. Check NYTAP only if the legal applicant itself is a qualifying nonprofit and all publication and literary-share tests are met. Do not assume a not-for-profit operating intention satisfies a nonprofit legal-status test.
4. Consider Lyrasis only if membership is obtained and the proposal benefits its library/archive/museum/research community beyond WaveWeaver alone.
5. Treat PESOSE as the principal technical grant candidate only after identifying one existing open-source software product, choosing its licence, demonstrating actual users and independent contributors, establishing build/test/security processes, and confirming applicant and PI eligibility.
6. Do not pursue the Interledger award as general WaveWeaver funding. Its use case and applicant requirements are specific to operational financial-service providers.
7. For physical-book fulfilment and exclusive author contracts, build separate per-order and per-contract budgets. None of the listed opportunities guarantees unrestricted cash for printing, postage, returns, author advances or multi-year exclusive contracts.

## Copyright and catalogue-rights correction

Original human-authored writing is generally protected by US copyright automatically once fixed in a tangible medium. Registration is a separate process that can provide important legal benefits; it is not what initially creates copyright. An attorney can advise and assist with registration when authorized, but a blanket promise that attorneys will register every user's work or guarantee every user's rights is not a substitute for an author-controlled rights agreement and work-by-work review.

WaveWeaver should obtain an explicit, limited licence from each author for hosting, displaying, distributing and, when selected, printing and fulfilling that author's work, while stating clearly that the author retains ownership of independent work. The author should authorize any registration request and approve the work and claimant details. A registration does not clear third-party rights in franchise characters, settings or other protected expression. Works inspired by or based on franchises—including fanfiction intended for commercial print—need separate rights review before being offered for sale or physical fulfilment.

Official US Copyright Office explanation: https://www.copyright.gov/what-is-copyright/


## Additional funding routes reviewed on 1 December 2026

### NSF Small Business Innovation Research (SBIR)

NSF SBIR is a conditional route for a genuinely novel technology project with commercial potential and positive societal impact. The Information Technologies topic includes innovation in the generation, analysis, use, transmission or protection of information. Current NSF eligibility guidance requires a US small business with fewer than 500 employees, at least 50% ownership by US citizens or permanent residents, all funded work performed in the United States, and a principal investigator legally employed by the applicant company for at least 20 hours per week. The PI must commit at least 173 hours per six months of project duration. A specific technical innovation and NSF-fit project pitch are required; building a broad collection of existing competitor features is not, by itself, an SBIR innovation case. This is a non-dilutive R&D award route, not equity financing.

Official topic and eligibility: https://seedfund.nsf.gov/topics/information-technologies/  
Official programme and 2027 dates: https://www.nsf.gov/funding/opportunities/small-business-innovation-research-small-business-technology

### Amazon Literary Partnership / CLMP Literary Magazine Fund

The next Literary Magazine Fund application cycle is expected in spring 2027. The current programme typically awards $5,000–$15,000. Applicants must be registered US nonprofits whose core mission is to develop emerging writers, build authors' careers, support diversity or celebrate storytelling. General operating support may be requested, but the application must explain the existing programmes, writers served, reach and intended use of funds. This is a conditional publishing route only if the actual applicant and programme satisfy the nonprofit and mission requirements; the current WaveWeaver catalogue and operating structure do not establish that eligibility.

Official programme: https://www.clmp.org/funding-for-publishers/lit-mag-fund/

### Lyrasis Catalyst Fund 2027

The 2027 cycle opens 11 January and closes 7 March 2027. The programme has Small Grants up to $14,999 and Large Grants from $15,000 to $50,000; only current Lyrasis members may apply. It supports member projects with community-wide value, open infrastructure, open source and cross-institutional collaboration, particularly for libraries, archives, museums and related research communities. This is a plausible route only for a clearly scoped shared digital-literature or archival infrastructure project with a demonstrated benefit to those communities and membership eligibility; it is not general publishing-business funding.

Official programme: https://lyrasis.org/catalyst-fund/  
Official FAQ: https://lyrasis.org/catalyst-fund-faq/

### Open Technology Fund Internet Freedom Fund

The Internet Freedom Fund accepts concept notes on a rolling basis and supports technology development, applied research and digital-security work related to internet freedom. Its published award range is $10,000–$900,000 for up to 24 months, with many applicants seeking $50,000–$200,000 for 6–12 months. Individuals and for-profit or nonprofit organizations may apply, but the project must directly fit OTF's internet-freedom remit. This is not a general grant for a free publishing platform or a broad competitor suite. It could be relevant only for a distinct WaveWeaver component that demonstrably addresses censorship resistance, secure access, privacy or safety for at-risk users.

Official programme: https://www.opentech.fund/funds/internet-freedom-fund/  
Application guide: https://docs.opentech.fund/otf-application-guidebook/our-funds-and-fellowships/internet-freedom-fund

### EDA Build to Scale FY2027 — not direct WaveWeaver operating funding

The FY2027 Build to Scale opportunity closes 26 February 2027 at 4:59 p.m. ET. Emerging Path offers up to $1 million and Growth Path up to $7 million, but applications must be submitted by eligible regional ecosystem entities (such as states, local governments or state-supported nonprofit/academic/public-private/economic-development organizations), not individuals. The programme requires a 50% match and funds regional innovation-support operations; award funds cannot be passed directly to startup beneficiaries or used for their general operating expenses. It is therefore not a direct grant for WaveWeaver's publishing or software-development costs. It would only be relevant if a qualifying regional programme independently chose to support a technology ecosystem initiative that included the project.

Official FY2027 notice: https://www.eda.gov/sites/default/files/2026-11/FY27_B2S_NOFO_Final.pdf

### Current application priorities

- Prepare a PESOSE proposal only around a defined, existing open-source software product and a credible ecosystem-building or security plan; do not present every listed competitor as already built.
- Assess NSF SBIR only if a specific technical innovation, eligible small-business applicant and qualifying employed PI can be demonstrated.
- Assess CLMP's 2027 consulting programme only if the publisher has a qualifying publication record, more than 50% eligible literary content, is neither hybrid nor self-publishing, and can name a consultant before applying. The award pays the consultant directly.
- Assess NYTAP only if the actual applicant is itself a qualifying nonprofit and meets the literary-content, publication-history and publisher-type tests. No applicant entity is presumed here.
- Treat the Amazon Literary Partnership as a future conditional option, not current available money.
- Consider Lyrasis only with current membership and a shared-infrastructure project serving its member communities.
- Consider OTF only for a separately scoped internet-freedom, censorship-resistance, privacy or digital-security project.
- Do not build a budget around EDA Build to Scale unless a qualifying regional applicant, required match and genuinely regional programme are already available.
