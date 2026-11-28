# Upstream repository reuse audit

## Scope and access

The requested upstream organisations are LibreOffice, OTW Code, and Wikimedia. The connected GitHub account has read access but no push permission to the repositories returned for these organisations. WaveWeaver itself is writable.

The repository search returned 27 LibreOffice repositories, 16 OTW Code repositories, and at least 400 Wikimedia repositories across the first four result pages. This is a catalogue-level search, not a complete source-code audit of every repository in those organisations.

No upstream source code has been copied into WaveWeaver by this audit.

## Closest functional candidates

### Wikimedia VisualEditor

Repository: https://github.com/wikimedia/VisualEditor

- Purpose: browser-based rich-text editor for HTML documents.
- Licence: MIT; retain the copyright and permission notice with copied or substantial portions.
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
- Licence: GNU General Public License, version 2.
- Relevance: strong domain reference for fan works, ratings, tags, chapters, comments, and archive discovery.
- Integration constraint: this is a Ruby on Rails application with its own database, search, cache, and deployment dependencies. It is not a Wix Velo module.
- Decision: use as an architectural reference; any source-code reuse or derivative distribution requires GPLv2 compliance review.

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

The current GitHub default branch contains Wix page scripts and site scaffolding. The open draft pull request #1 adds a backend author/work/chapter foundation, but the required Wix SDK packages are not declared in the current package.json, and the commit has no reported CI status checks. The PR itself states that the new module has not been installed, type-checked, linted, or runtime-tested.

Consequently, the backend foundation must not be described as a completed or tested publishing workflow. The next engineering work requires dependency resolution, Wix-site identity/member-flow verification, data-schema validation, and end-to-end testing before merging that backend change.
