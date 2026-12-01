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

A GitHub Actions workflow named “WaveWeaver backend and page-code validation” runs syntax checks and ESLint. Its push trigger is currently restricted to the branch `waveweaver/secure-backend-baseline`; pull requests trigger it when specified project files change. This workflow configuration should be reviewed so that the intended protected development and release branches receive validation.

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
