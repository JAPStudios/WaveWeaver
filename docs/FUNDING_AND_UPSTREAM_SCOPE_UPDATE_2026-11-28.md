# WaveWeaver funding and upstream work — additional findings

Research date: 28 November 2026

## Funding: a local individual-artist grant that does not require WaveWeaver to be a nonprofit

### CREATE Council on the Arts — 2027 Statewide Community Regrant, Individual Artist Commission

Official programme: https://www.createcouncil.org/grants/scr/  
2027 resources and application: https://www.createcouncil.org/grants/scr-resources/  
Individual artist application: https://form.jotform.com/252234754238155  
Grant information session: https://www.createcouncil.org/grants/grant-seminars/

The programme serves artists and arts organisations in Columbia, Greene, and Schoharie Counties. Its individual-artist application is separate from the organisation/community-project application. The 2027 individual artist form specifies a $3,000 request.

The current programme page and application state:
- The 2027 proposal deadline is 28 January 2027 at 5:00 p.m.
- The project period is January–December 2027; projects may be funded retroactively if an award is made.
- An applicant must reside in one of the three served counties and provide proof of residence.
- The applicant must attend or view a required grant information session. The individual application expressly accepts an in-person session, a live Zoom session, or receipt and viewing of the recorded session.
- The individual application requires a contact telephone number, email address, proof of residence, project budget, artist resume or biography, and work samples.
- The application requests a project description, community benefit, audience, accessibility, promotion, timeline, and the use of grant funds.
- Current NYSCA applicants and grantees are ineligible.

This is an individual artist commission, not a grant to WaveWeaver Publishing and not unrestricted software-development or publisher operating money. It does not require the publishing business to be a nonprofit because the individual artist is the applicant. It could support the creation of a new literary work or a defined literary project with a credible community-engagement component. It should not be presented as funding the entire WaveWeaver platform.

A possible project concept is a new original literary work or digital literary presentation developed through WaveWeaver and made accessible to a public audience in Schoharie County. Before drafting an application, ask CREATE whether a fully digital project with no in-person event meets its community-engagement requirements and whether the applicant may use WaveWeaver as the publication/presentation venue. Do not assume online publication alone meets the programme's community-engagement standard.

The official application form is the operative source for the January 28 deadline and required information-session attendance. CREATE's resources page also lists January 28 at 5:00 p.m. Use the official pages rather than third-party summaries that show inconsistent dates.

## Causability Creator Grant — deadline and practical fit

Official application: https://causability.org/grant-form/  
Official FAQ: https://causability.org/faq/

The 2027 application closes 30 November 2026 at 6:00 p.m. Central (7:00 p.m. Eastern). The grant expects three awards of up to $5,000. A creator must work with an existing local U.S. registered 501(c)(3) nonprofit partner. The partner must confirm the collaboration and remain involved in project planning, community engagement, meetings, and reporting. Awardees have required Zoom meetings, surveys, progress documentation, and final reporting.

This is not a WaveWeaver company grant and not a general software-development grant. No eligible nonprofit partner or defined community project has been established in the materials reviewed. Do not list it as an available WaveWeaver funding route without those facts. The mandatory Zoom obligations also need to be checked against the creator's actual participation constraints before applying.

## Other publisher/platform funding leads

### Interledger Grant for the Web

Official programme: https://www.interledger.org/grant/innovation/grant-web/

This remains the clearest thematic match for WaveWeaver's platform model: digital publishers, creators, and developers exploring Web Monetization and creator/publisher tools beyond advertising and subscriptions. The programme is closed and expected to reopen in 2027. The next deadline, award amount, and permitted expense rules are not yet published.

### Lyrasis Catalyst Fund

Official programme: https://lyrasis.org/catalyst-fund/  
FAQ: https://lyrasis.org/catalyst-fund-faq/  
Contact: CatalystFund@lyrasis.org

The 2027 window is 11 January–7 March 2027. Small grants are up to $14,999 and large grants are $15,000–$50,000. The 2027 fund is open to current Lyrasis members. It supports innovative work advancing member organisations' missions and reach. Software funded by the award must be available royalty-free under an open-source licence in a public repository. The FAQ says all Lyrasis members may submit proposals and receive awards.

WaveWeaver must establish current membership and a project that advances the mission/reach of a member organisation. A library, archive, museum, or research-infrastructure collaboration may strengthen the public benefit, but do not assume that a non-member publisher is independently eligible or that an institutional lead can subcontract WaveWeaver without approval.

### CLMP 2027 programmes

Official 2027 portal: https://clmp.submittable.com/submit

The 2027 consulting programme is open in the portal and offers 10–20 hours of consulting paid directly to the consultant, not cash to the publisher. The separate NYSCA NYTAP regrant offers $2,500, $5,000, or $7,500 for capacity-building projects, not routine publishing expenses. The NYTAP programme has nonprofit or fiscal-sponsor eligibility conditions. CLMP also applies publisher eligibility rules concerning literary content and the proportion of works by authors who are not on the publisher's staff.

WaveWeaver's catalogue contains founder-authored works and works by other authors, including fanfiction and adaptations. The exact published-work percentages, publisher/staff status, and qualifying publication history have not been established. Ask CLMP to classify the actual WaveWeaver publishing model in writing before treating either programme as eligible. The individual CREATE artist grant above is a separate route that does not depend on the publisher meeting CLMP's organisational rules.

## Separate funding budgets

Do not combine every expense into one grant request. Keep these cost centres distinct:

1. Platform engineering: writing editor, autosave, version history, author profiles, chapters, publication controls, discovery, accessibility, and content moderation.
2. Publishing operations: editorial workflows, rights administration, manuscript preparation, and digitisation.
3. Physical editions: printing, packaging, provider handling, shipping, pickup coordination, and delivery.
4. Audience support: processing costs must be paid from a separate source if authors receive 100% of the designated support.
5. Exclusive author contracts: direct advances/commissioning payments for specified works and periods.

Reader-set physical-copy prices must cover the agreed author amount and the production/fulfilment costs, or WaveWeaver must budget a separate subsidy. Do not assume that a software grant or artist commission can pay routine fulfilment or multi-year exclusive-author advances.

## Catalogue and rights implications for applications

The supplied catalogue contains original works and fanfiction/adaptations based on named third-party franchises. A grant application for original literary creation should select work the applicant has rights to develop and present. A grant-funded public presentation of a derivative work must not imply that copyright registration by an attorney grants permission to adapt or distribute the underlying franchise.

The catalogue is not itself evidence that WaveWeaver Publishing has already published a qualifying title. Publication on Wattpad or WEBTOON does not automatically establish that WaveWeaver Publishing published the work.

## Upstream repository scope and limits

The three requested organisation listings are not a single software product:
- LibreOffice: 27 repositories were returned by the available organisation-scoped GitHub search.
- OTW Code: 16 repositories were returned.
- Wikimedia: the available search returns at most 1,000 results, while the organisation has a larger catalogue. A full inventory of all Wikimedia repositories therefore cannot be established through that search endpoint.

The current connection has read-only permission for the inspected repositories in all three upstream organisations. It has push permission to WaveWeaver. No commits can be pushed to LibreOffice, OTW Code, or Wikimedia without upstream write access. A pull request can be proposed only through the upstream contribution process and is subject to maintainer review.

A relevant Wikimedia search surfaced additional candidates beyond the initial shortlist:
- VisualEditor and the MediaWiki VisualEditor extension: editor architecture; not a drop-in Wix component.
- OOJS UI and OOJS Core: UI framework components; compatibility and maintenance status require project-level review.
- Parsoid: MediaWiki wikitext/HTML parser; not needed for WaveWeaver's own rich-text format unless MediaWiki interoperability is an explicit requirement.
- Wikisource extension and WS Export: proofreading and book-export workflows; WS Export README says development moved to Wikimedia GitLab.
- Wikimedia OCR: OCR service for MediaWiki-hosted images; its README says the repository moved to Wikimedia GitLab and declares GPL-3.0-or-later.
- MediaWiki Drafts, ReadingLists, AdvancedSearch, TextExtracts, PageAuthors, UserExport, and ContentTranslation: features with potentially useful concepts, but they are MediaWiki extensions/services and cannot be installed directly in Wix Velo.
- OTW Archive and Open Doors: relevant publishing/archive and migration references, but separate Rails/import infrastructure.
- LibreOffice Online: full server-backed office suite, not a Wix editor widget.

This is a relevance screen, not a full source audit of every repository in the three organisations. Search-result pagination and the 1,000-result GitHub search cap prevent a claim that every repository was reviewed. The selected repositories need individual licence, dependency, maintenance, runtime, and security review before any code is adapted.

## WaveWeaver repository state

The repository's current main tree includes:
- `docs/FUNDING_PATHS_2027.md`
- `docs/UPSTREAM_INTEGRATION_STATUS_2026-11-28.md`
- `docs/UPSTREAM_REUSE_AUDIT.md`
- `docs/WAVEWEAVER_FUNDING_AND_UPSTREAM_INTEGRATION_2027.md`
- `docs/WAVEWEAVER_PRODUCT_REQUIREMENTS.md`

The available repository snapshot shows only the main branch. PR #16 is confirmed merged at commit `3b1043a99b8a3f6d90f8a65cacbb897f631e948c`. A subsequent main commit exists with the message `commit`; its tree includes the funding and upstream documents. The commit message does not identify the content's origin, so no explanation is inferred.

No upstream source code from the three organisations is confirmed as imported by this work. No Android/macOS build, Wix runtime test, or complete upstream source audit has been completed.
