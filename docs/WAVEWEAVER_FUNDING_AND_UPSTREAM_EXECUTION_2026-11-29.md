# WaveWeaver Funding and Upstream Execution Review — 2026-11-29

## Scope

This review concerns the publisher doing business as WaveWeaver Publishing and the WaveWeaver publishing service. The service is intended to provide free online authoring and publication for fiction, poetry and nonfiction, reader discovery, author-controlled audience support, and optional physical editions. Authors set the retail price for optional physical copies; print production, packaging, provider handling and fulfilment require a separately funded cost model. Exclusive author contracts and direct author payments are a separate funding commitment and are not assumed to be covered by software grants.

The catalogue described for WaveWeaver spans original fiction, short-story collections, journals, interactive/educational literature, fanfiction and franchise-inspired adaptations. Applications should describe the platform and its public benefit accurately without presenting every planned feature as implemented. Commercial distribution of franchise-based works requires a separate rights review.

## Current WaveWeaver repository and development surface

Repository: https://github.com/JAPStudios/WaveWeaver  
Default branch: main  
Reviewed HEAD: c9d489596b4c49a4c98929ddf841927c46975069

The repository is a Wix Git Integration / Velo project, not a standalone React or Rails application. Its package manifest declares Wix data, members, essentials and web-method dependencies, React 18.3.1, and the Wix CLI. The repository README describes the local Wix CLI workflow and Local Editor testing. Current top-level source areas include backend, pages and public. Existing backend work includes author-profile, draft-work and draft-chapter foundations; that does not establish that the complete authoring, publication, discovery or print-order workflows are implemented.

No connected Remote Desktop Commander device was available during this review. Therefore no local dependency installation, Wix Local Editor session, build, lint, browser interaction test, Android emulator test or macOS build was run. The published Wix site was not modified in this review.

## Upstream repository inventory and permissions

The connected GitHub account was able to enumerate 27 repositories returned for LibreOffice and 16 for otwcode. For Wikimedia, five pages of 100 repository search results were inspected (500 results, not a complete organisation-wide inventory). The connected account has read access but no push permission for the inspected upstream repositories. It has administrative and push permission for JAPStudios/WaveWeaver.

The organisations' repositories are independent projects with different languages, architectures, licences, dependencies and contribution procedures. The objective is selective reuse of suitable components, not wholesale merging of every repository into WaveWeaver.

### Selected candidates

| Repository | Verified characteristics | Assessment |
|---|---|---|
| https://github.com/wikimedia/VisualEditor | Browser-based JavaScript rich-text HTML editor; package manifest identifies MIT licence; build and tests use Grunt; README points to Gerrit for contributions | Best first candidate for evaluating the Google-Docs-like writing surface. It is not a ready-made Wix/Velo component. A packaging strategy, editor lifecycle, persistence adapter, autosave, author permissions, version history, accessibility and security review are required. |
| https://github.com/wikimedia/mediawiki-extensions-VisualEditor | MediaWiki extension | Not suitable as a standalone Wix editor; it belongs to the MediaWiki/Parsoid ecosystem. |
| https://github.com/wikimedia/oojs-ui | JavaScript UI library | Potential reference only; upstream README identifies maintenance mode and recommends Codex for new work. |
| https://github.com/LibreOffice/online | Browser client plus Web Services Daemon, isolated document-rendering kit, shared code and tests; repository COPYING identifies MPL 2.0 for the covered source form | Full document-editing service requiring server infrastructure. Not a Wix widget or a direct import into the current Velo application. Any bundled or third-party component requires its own licence review. |
| https://github.com/LibreOffice/core | Large C++ office-suite codebase | Not a practical component-level integration target for the current Wix/Velo project. |
| https://github.com/otwcode/otwarchive | Ruby on Rails archive application for fanworks; README states GPL-2.0-or-later and no public API | Useful as a product/workflow reference for fanwork archive concepts. Not a Wix module. Adapting code would require a separate architecture decision and GPL compliance review. |

### Integration sequence

1. Evaluate VisualEditor as a standalone browser editor and identify a supported, reproducible build output.
2. Confirm that its build output can be loaded safely within the Wix site and that the required dependencies do not conflict with Wix's runtime.
3. Define a WaveWeaver adapter for draft loading and saving through the existing Velo backend. Preserve author ownership, permissions and server-side validation.
4. Implement autosave, revision history, draft recovery and publication-state transitions before exposing the editor to authors.
5. Add editor tests and Wix integration tests, including keyboard accessibility, mobile layout, content sanitisation, permission boundaries and failure/retry behaviour.
6. Review every imported file and transitive dependency for licence, attribution, security and maintenance status. Record source commit, licence and modifications.
7. Only then consider a production deployment.

LibreOffice Online and OTW Archive should remain reference projects unless a concrete, independently justified service boundary is identified. Their entire repositories should not be merged into the Wix application.

## Funding routes checked for 2027

### Lyrasis Catalyst Fund

Official pages:
- https://lyrasis.org/catalyst-fund/
- https://lyrasis.org/catalyst-fund-faq/
- https://lyrasis.org/membership/

The 2027 cycle is scheduled for January 11 through March 7, 2027. The programme lists Small Grants up to $14,999 and Large Grants from $15,000 to $50,000, with $250,000 total available. Current Lyrasis membership is required. The next action is to ask CatalystFund@lyrasis.org whether the publisher doing business as WaveWeaver Publishing can obtain eligible membership and whether the proposed project fits the fund's member/community scope. Do not assume membership or eligibility has been approved.

Potential proposal: a bounded, open-source authoring and digital-literature preservation component with demonstrable value to library, archive, museum or research communities. Budget only eligible direct project costs; the programme's published guidance should be checked for the final budget and reporting rules.

### Interledger Foundation — Grant for the Web

Official page: https://www.interledger.org/grant/innovation/grant-web/

The programme is currently closed and expected to reopen in 2027. Its stated focus includes digital publishers, content creators, platform developers, creator tools and Web Monetization as an alternative to advertising and subscriptions. A future proposal could focus on optional, creator-controlled audience support and open-web payment infrastructure while keeping reading and publication free. No next-cycle award amount or deadline is currently confirmed.

### Interledger Local Impact Mini-Grants

Official page: https://www.interledger.org/grant/local-impact-grant/

The 2026 round is closed; the foundation says it plans to reopen in Q1 2027 with grants of $500–$3,000. The next round will require free Interledger membership. Eligible work is direct community activity about open payments and digital financial access, such as workshops, research, storytelling and educational content. General operating expenses, organiser compensation and capital expenditures are excluded. This is not a general platform-development or author-advance grant.

### NLnet Restack

Official pages:
- https://nlnet.nl/restack/
- https://nlnet.nl/propose/
- https://nlnet.nl/foundation/policies/generativeAI/

The current deadline is January 3, 2027 at 12:00 CET. The call supports open internet commons and end-user applications, but requires open licensing and a strong European dimension for EU-supported funds, usually with most applicants/team members in Horizon Europe-eligible countries. Its October 2026 generative-AI policy prohibits generative AI in proposal writing and imposes restrictions on AI use in funded work. Given those conditions, this is a conditional opportunity and should not be presented as an uncomplicated fit for a U.S.-based project.

### CREATE Council on the Arts — Statewide Community Regrants

Official pages:
- https://www.createcouncil.org/grants/scr/
- https://www.createcouncil.org/grants/scr-resources/

The 2027 deadline is January 28, 2027 at 5 p.m. The programme offers project grants up to $5,000 across Community Projects, Individual Artist Commissions and Arts Education. This is project funding, not unrestricted platform or publisher operating support. A defined literary/educational project may be worth discussing with the council; eligibility, applicant type, community-engagement requirements and whether a fully digital project qualifies must be confirmed before preparing an application.

### CLMP Professional Development Consulting Program

Official page: https://www.clmp.org/funding-for-publishers/professional-development-consulting-program/

The 2027 programme requires at least one title or issue actually published within the preceding 18 months. WaveWeaver has zero published titles or issues, so the publisher does not meet that requirement at this time. The award is paid to the consultant, not to the publisher. It is not a current platform-development funding source.

## Budget structure for funding applications

Keep these cost centres separate and tie each to a deliverable:

- Platform development: editor integration, backend persistence, autosave, revision history, author profiles, publication workflow, search and discovery.
- Publishing operations: editorial administration, accessibility, moderation, rights review and manuscript preparation.
- Physical editions: printing, packaging, book-provider handling, shipping and delivery.
- Author support: payment processing for audience support, with the authors' designated support proceeds accounted for separately.
- Exclusive contracts: direct author payments for specifically defined works and exclusive periods. These require a separately identified funding source and must not be represented as covered by a grant unless the grant explicitly permits them.

No reviewed programme guarantees funding for all of these costs together. A proposal should request a defined, eligible project budget rather than imply that a single award will finance the entire service and its long-term obligations.

## Rights and publication policy issue

The existing FAQ wording that attorneys register works on behalf of users and thereby ensure users retain full legal rights should not be published as written. Copyright in original work generally arises when fixed; registration is a separate process. Registration of a derivative work does not grant rights in the underlying third-party work, and fair use is fact-specific. Before offering commercial physical editions, establish a rights-review process that distinguishes original works from fanfiction, adaptations and other franchise-based material.

Official references:
- https://www.copyright.gov/what-is-copyright/
- https://www.copyright.gov/eco/help-limitation.html
- https://www.copyright.gov/help/faq/faq-fairuse.html
- https://www.copyright.gov/circs/circ14.pdf

## Execution status at review close

- Repository inventory: completed for the returned 27 LibreOffice and 16 otwcode results and the first 500 Wikimedia search results.
- Candidate source review: README, package manifest/build information and relevant licence files inspected for the selected projects.
- Upstream source import: none.
- Upstream commits or pull requests: none; the connected account has no upstream push permission.
- WaveWeaver application-code changes: none in this review.
- Documentation update: this review is being recorded in the WaveWeaver repository.
- Local build, lint, Wix Local Editor and browser tests: not run because no Remote Desktop Commander device is connected.
- Android and macOS builds: not applicable to the current Wix/Velo web application and not run.
- Production Wix changes: none.
- Google Docs/Drive source material: supplied links were not accessible through an available Google Drive/Docs connector in this session, so their contents were not reviewed.

This document records verified findings and constraints. It does not claim that upstream software has been integrated or that funding has been awarded.
