# WaveWeaver Publishing — funding and upstream recheck

Research date: 29 November 2026

## Operating scope

WaveWeaver is intended to be an entirely free publishing and reading service: authors create and publish narratives in the service; readers discover and read them without a reader charge. Authors may enable physical editions and set the retail price. Orders are intended to be listed through Sweet Shop: Digital Pantry and fulfilled through participating book providers and UnterSous delivery. Authors are not charged publication or fulfilment fees. The stated model also includes audience support paid to authors and possible fixed-term exclusive author contracts with direct payments.

This is the stated product model, not a claim that every workflow is already implemented or that WaveWeaver Publishing has a particular tax classification. Funding must distinguish platform development, publishing operations, print fulfilment, payment-processing costs, and author contract payments.

## Funding opportunities verified for 2027

### NYSCA/NYFA Artist Fellowship — $8,000

Official programme: https://www.nyfa.org/awards-grants/nysca-nyfa-artist-fellowship/
Application portal: https://apply.nyfa.org/submit

The 2027 cycle includes Fiction and offers an $8,000 unrestricted cash award to an eligible individual artist. The deadline is 12 January 2027 at 5:00 p.m. ET. This is not a project grant or a grant to WaveWeaver Publishing. Applicants must be at least 25 by the deadline and meet the New York residency and other eligibility rules. Fiction applications require a completed work sample, with a manuscript of up to 20 pages plus a title page. A suitable application would present the artist's completed literary work, not a request to finance the platform. Eligibility must be checked against the full official criteria before applying.

### CREATE Council on the Arts — 2027 Individual Artist Commission

Official programme and resources:
- https://www.createcouncil.org/grants/scr/
- https://www.createcouncil.org/grants/scr-resources/
- Individual artist application: https://form.jotform.com/252234754238155

The programme serves artists and arts organisations in Columbia, Greene, and Schoharie Counties. The individual-artist application is distinct from the organisation/community-project route and specifies a $3,000 request. The 2027 deadline is 28 January 2027 at 5:00 p.m. ET. The project period is January–December 2027. Applicants must reside in a served county, provide proof of residence, and attend or view a required information session; the application accepts an in-person session, live Zoom, or the recorded session. The application requests work samples, an artist biography or resume, budget, project narrative, community benefit, audience, accessibility, promotion, and timeline.

This is an individual artist commission, not unrestricted publisher or platform operating money. A literary project developed through WaveWeaver may be worth proposing, but CREATE should first confirm that a fully digital presentation with no in-person event satisfies the community-engagement requirement and that WaveWeaver may serve as the presentation venue.

### CLMP Professional Development Consulting Program 2027

Official guidelines: https://www.clmp.org/funding-for-publishers/professional-development-consulting-program/
Application portal: https://clmp.submittable.com/submit

The 2027 application opened on 9 November 2026 and closes 11 January 2027 at 11:59 p.m. ET. The programme supports 10–20 hours of consulting for eligible U.S.-based literary magazines and presses. The award is paid directly to the consultant, not to the publisher as unrestricted cash. The current 2027 guidelines require the publisher to have published at least one title or issue in the preceding 18 months and to have more than 50% of its published work in fiction, poetry, creative nonfiction, drama, and/or literary reviews. Publishers primarily publishing children's literature, hybrid publishers, and self-publishers are excluded. A consultant must be confirmed before applying. New York publishers that received NYSCA funding for 2027 are ineligible. Both nonprofit and for-profit publishers may apply; nonprofit status is not a requirement.

The 2027 published guidelines state these eligibility tests directly and do not require a separate written eligibility determination. The publication-window and literary-content tests are assessed against the press's actual publication record; WaveWeaver's existence as a publishing service is a separate fact and should not be described as unestablished. The 2027 guidelines exclude self-publishers but do not further define that term on the published page. A 2026 programme information-session document described self-publishers using a staff-authorship threshold, but that wording should not be presented as a confirmed 2027 rule. If a specific classification remains unclear, ask CLMP about that point rather than treating a written determination as a programme requirement. The programme can fund consultant work on publishing operations, distribution, fundraising, or website development if the publisher qualifies; it is not direct platform-development cash.

### Lyrasis Catalyst Fund 2027

Official programme: https://lyrasis.org/catalyst-fund/
FAQ: https://lyrasis.org/catalyst-fund-faq/
Contact: CatalystFund@lyrasis.org

The 2027 application window is 11 January–7 March 2027. Small Grants are up to $14,999; Large Grants are $15,000–$50,000. Current Lyrasis membership is required. The fund supports projects advancing member organisations' missions and reach, particularly work with community impact and relevance to libraries, archives, museums, and research communities. Software developed with grant support must be available royalty-free under an open-source licence in a public repository.

The next step is to confirm membership eligibility and discuss a concrete project with the Catalyst Fund administrator. A library, archive, museum, or research-community collaboration may strengthen the proposal, but membership and applicant eligibility must not be assumed.

### Interledger Foundation — Grant for the Web

Official programme: https://www.interledger.org/grant/innovation/grant-web/

The programme is currently closed and expected to reopen in 2027. It funds digital publishers, content creators, and platform developers exploring Web Monetization, creator/publisher tools, and open-web revenue models beyond advertising and subscriptions. The next deadline and award amounts have not been published.

This is the closest thematic fit for WaveWeaver's free-reader and creator-support model. Prepare a proposal around creator-controlled audience support, open payment infrastructure, and a publishing model that does not depend on advertising or reader subscriptions. Do not budget an award amount until the next call publishes its terms.

## Funding plan and cost separation

Prepare separate budgets for:
1. Platform engineering: in-service writing/editor experience, author profiles, drafts, chapters, publication controls, discovery, accessibility, and moderation.
2. Publishing operations: editorial workflow, rights administration, manuscript preparation, and digitisation.
3. Physical editions: printing, packaging, provider handling, shipping, pickup coordination, and delivery.
4. Audience support: payment-processing costs, if authors are to receive 100% of the designated audience support.
5. Exclusive author contracts: direct payments or advances for specified works and defined exclusivity periods.

For each physical edition, the author-set retail price and any separately funded subsidy must together cover the agreed author amount and the actual production and fulfilment costs. None of the identified programmes has been verified as funding multi-year exclusive-author advances or routine order fulfilment. Do not treat a software award as funding for those liabilities.

## Upstream source review

The connected GitHub account has read-only access to the upstream repositories checked below and push access to JAPStudios/WaveWeaver. The account cannot push commits to LibreOffice, OTW Code, or Wikimedia. The inspected GitHub mirrors also direct contributors to their upstream review systems.

### Wikimedia — VisualEditor

Repository: https://github.com/wikimedia/VisualEditor

The README describes VisualEditor as a JavaScript rich-text editor for HTML documents that runs in a browser. Its licence file contains the MIT licence. Its contribution guide says patches are reviewed and managed through Gerrit and describes a Grunt-based build and test process.

Assessment: this is the strongest candidate for a technical investigation of the WaveWeaver writing editor. It is not a drop-in Wix/Velo component. Integration would require packaging, a Wix-compatible loading strategy, persistence and autosave integration, permissions, version history, accessibility checks, and browser testing. No VisualEditor source code has been imported into WaveWeaver.

### LibreOffice — Online

Repository: https://github.com/LibreOffice/online

The repository identifies itself as a read-only mirror and directs contributions to https://gerrit.libreoffice.org/. Its README describes a system containing a Web Services Daemon, a separate rendering client, shared code, a browser client, C++ unit tests, and JavaScript integration tests. The browser client README requires the server component to be installed first.

Assessment: this is a full document-editing service, not an embeddable Wix editor widget. Reusing it would require a separately deployed server-side system, integration, security review, and substantial compatibility work. No LibreOffice Online source code has been imported into WaveWeaver.

### OTW Code — Archive of Our Own software

Repository: https://github.com/otwcode/otwarchive

The README describes a Ruby on Rails web application for hosting fanworks. It states that there is currently no API and identifies the software as GPL-2.0-or-later. The connected account has read-only access.

Assessment: this is a separate archive application, not a Wix/Velo module or a ready-made API for WaveWeaver. Its feature and workflow design may be useful to study, but incorporating code would require a separate architecture and GPL compliance review. No OTW Archive source code has been imported into WaveWeaver.

## Scope of the requested repository import

The LibreOffice, OTW Code, and Wikimedia organisation repositories are separate projects with different runtimes, licences, dependencies, contribution rules, and purposes. They cannot be meaningfully merged wholesale into one Wix application. Each candidate must be selected for a defined WaveWeaver requirement, reviewed for licence and dependency obligations, adapted to the target runtime, and tested before it is committed.

The connected account cannot push to the upstream organisations. Upstream changes, if any, must follow each project's contribution process and be accepted by its maintainers. LibreOffice Online and Wikimedia VisualEditor direct contributions to Gerrit; OTW Archive accepts contributions through its own review process. No upstream pull request or upstream merge was made.

The WaveWeaver repository currently has no declared repository licence. Before redistributing adapted third-party source, the project must establish an appropriate licence for its own code and document all third-party notices and obligations.

## Current execution limits

- The current WaveWeaver repository is a Wix Git Integration/Velo project. Its package manifest contains Wix dependencies; this is not a standalone React/Next application.
- The connected GitHub account has administrator-level push permission on JAPStudios/WaveWeaver, but no push permission on the three inspected upstream repositories.
- The WaveWeaver main branch at the time of review is `babb19a1a3bdc202040bbe14b7bdf73c9a015bea`.
- No upstream source code was imported, and no code integration or production Wix change was made during this review.
- No Desktop Commander device is connected, so there is no attached local machine on which to run the Wix CLI or the upstream build systems.
- Daybreak Security access is denied for this workspace, so no Daybreak scan was run.
- No Android emulator or macOS build target was connected or tested.
- No WebMCP tool was added because the current WaveWeaver requirements do not define a concrete browser action to expose as a WebMCP tool.
- The supplied Google Drive folder could not be read through a Google Drive connector in this session.

## Copyright and catalogue safeguards

Original human-authored writing is generally protected by copyright when fixed in a tangible form. Registration is a separate process and does not create ownership of third-party franchise material. A registration for a derivative work covers only the new material contributed; it does not grant permission to use the underlying franchise work. WaveWeaver's catalogue includes both original narratives and works described as adaptations or fanfiction based on third-party franchises. Rights review and permissions must therefore be handled work by work before publication or commercial print fulfilment.

Official U.S. Copyright Office references:
- https://www.copyright.gov/what-is-copyright/
- https://www.copyright.gov/eco/help-limitation.html
- https://www.copyright.gov/help/faq/faq-fairuse.html
