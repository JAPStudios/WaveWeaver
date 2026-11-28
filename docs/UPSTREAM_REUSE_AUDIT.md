# Upstream repository reuse audit

## Scope and access

The requested upstream organisations are LibreOffice, OTW Code, and Wikimedia. The connected GitHub account has read access but no push permission to the repositories returned for these organisations. WaveWeaver itself is writable.

The GitHub organisation pages currently list 27 LibreOffice repositories, 16 OTW Code repositories, and 1,967 Wikimedia repositories (checked 28 November 2026). That is a combined catalogue of 2,010 repositories, not a complete source-code audit. Only selected repositories have been inspected in detail; the remainder have not been reviewed or imported.

No upstream source code has been copied into WaveWeaver by this audit.

## Closest functional candidates

### Wikimedia VisualEditor

Repository: https://github.com/wikimedia/VisualEditor

- Purpose: browser-based rich-text editor for HTML documents.
- Licence: MIT; retain the copyright and permission notice with copied or substantial portions.
- Repository status: this GitHub repository is a mirror of the project maintained through Wikimedia Gerrit; upstream code contributions follow the Gerrit workflow.
- Relevance: closest direct candidate for WaveWeaver's in-browser authoring surface.
- Integration constraint: its own package metadata marks the package private and its build/test workflow uses Grunt. It is not a ready-made Wix npm dependency. A production integration would need a controlled build, an embed/custom-element strategy, accessibility review, sanitization, save/load integration, and browser testing.
- Decision: candidate for a separately built editor bundle; do not copy its repository wholesale into the Wix Velo site.

### LibreOffice Online

Repository: https://github.com/LibreOffice/online

- Purpose: browser-based office suite.
- Licence: Mozilla Public License 2.0.
- Relevance: broad document-editing capabilities and a useful architectural reference for a browser office environment.
- Integration constraint: it is a server-backed C++ application with browser client code and a substantial runtime/deployment footprint. It is not a Wix page widget or a simple Velo dependency.
- Decision: architectural reference only unless WaveWeaver adopts and operates the required independent server infrastructure and completes an MPL compliance review.

### OTW Archive (AO3)

Repository: https://github.com/otwcode/otwarchive

- Purpose: archive platform for fan works, with work/chapter metadata and community features.
- Licence: the upstream README declares GPL-2.0-or-later, while the repository's `LICENSE` file contains the GNU GPL version 2 text. These sources do not align cleanly; confirm the intended licence with OTW before reusing code.
- Relevance: strong domain reference for fan works, ratings, tags, chapters, comments, and archive discovery.
- Integration constraint: this is a Ruby on Rails application with its own database, search, cache, and deployment dependencies. It is not a Wix Velo module.
- Decision: use as an architectural reference only; do not copy code until the licence discrepancy and resulting compliance obligations are clarified.

## Other potentially relevant repositories

- Wikimedia MediaWiki core, Parsoid, and the VisualEditor MediaWiki extension provide the runtime and content-model context around VisualEditor. They are not standalone Wix components.
- Wikimedia WikiEditor, DiscussionTools, RevisionSlider, and related extensions are useful references for source editing, discussions, and revision-history interaction, but depend on MediaWiki.
- OTW Open Doors repositories concern migration/import workflows and may be relevant to future Wattpad/WEBTOON import research. Each repository's licence and current maintenance state must be checked individually before reuse.
- LibreOffice core and other document-format libraries may help with import/export or file compatibility, but are not direct substitutes for a web publishing platform.

## Reuse rules

1. Select a repository or component by a specific WaveWeaver requirement, not by organisation membership alone.
2. Verify the exact repository's licence, notices, dependencies, supported runtime, maintenance state, and security posture before copying code.
3. Preserve required copyright and licence notices.
4. Keep source provenance in the repository.
5. Run dependency, build, security, and functional tests after integration.
6. Do not import unrelated applications or infrastructure merely to make an upstream repository appear merged.

## Current WaveWeaver implementation context

The WaveWeaver GitHub repository is connected to a published Wix Editor site with Velo enabled. The site context reports a Free plan and lists Wix Forms & Payments, Wix Payments, Wix Invoices V1, and Wix Online Programs. It does not list Wix Stores or a Members Area app.

The current GitHub default branch contains Wix page scripts and site scaffolding. Pull request #1 has now been merged. It adds the initial backend author/work/chapter foundation, restricts default web-method permissions to site owners, and declares the Wix SDK dependencies.

GitHub Actions successfully installed the declared dependencies, checked the backend JavaScript syntax, and linted the module. The validation job skipped Wix's postinstall hooks and did not run against the live Wix runtime. The connected Wix site has not had this module runtime-tested, and its app inventory does not show a Members Area app. No live CMS data, page layouts, or published site changes were made by the merge.

The merged code is an initial backend foundation, not a completed publishing workflow. Further work must verify the site's member sign-in and identity flow, validate CMS permissions and schemas, connect the authoring interface, and test end-to-end behaviour on the published Wix site.

## Verified repository access and licence clarifications

- The connected GitHub identity has `pull: true` and `push: false` for the inspected LibreOffice, OTW Code, and Wikimedia repositories. It has push permission for `JAPStudios/WaveWeaver`. Therefore upstream commits cannot be pushed to those organisations from this connection.
- `LibreOffice/online` identifies itself as a read-only GitHub mirror and directs contributors to LibreOffice Gerrit for development. A GitHub pull request against that mirror is not the contribution route.
- `otwcode/otwarchive` has a licence discrepancy: its README declares GPL-2.0-or-later, while its `LICENSE` file contains the GNU GPL version 2 text. Do not claim that GPL-2.0-or-later is incorrect; obtain clarification from OTW before source reuse.
- `wikimedia/VisualEditor` describes itself as a standalone browser-based rich HTML editor and provides an MIT licence. The licence permits reuse subject to retaining the required copyright and permission notices; the package/build and Wix integration constraints above still apply.
- These checks do not establish that every repository in the three organisations has been reviewed. Each additional candidate requires its own code, licence, dependency, maintenance, and security assessment before any source is incorporated.

