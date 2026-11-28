# WaveWeaver upstream integration and implementation status

Audit date: 28 November 2026  
Target repository: https://github.com/JAPStudios/WaveWeaver  
Funding reference: [FUNDING_PATHS_2027.md](FUNDING_PATHS_2027.md)

## Scope

The requested upstream sources are the LibreOffice, OTW Code, and Wikimedia GitHub organisations. Their repository catalogues contain many independent projects with different purposes, licences, runtimes, dependencies, and contribution procedures. An organisation-wide repository listing is not a coherent software dependency and does not establish that every repository should be copied into WaveWeaver.

This review examines the repositories most closely related to browser-based writing, online publishing, fanwork archiving, archive migration, and book export. It is a selective technical and licence review, not a complete audit of every repository in those organisations.

The connected GitHub identity has read access but no push permission for the inspected upstream repositories. WaveWeaver is writable. No source code from the upstream repositories listed below has been copied into WaveWeaver by this review.

## Selected upstream projects

### Wikimedia VisualEditor

Repository: https://github.com/wikimedia/VisualEditor

- Provides a browser-based rich-text editor for HTML documents.
- Its package metadata declares the MIT licence, but also marks the package as private.
- Its build and test scripts use Grunt and a substantial project-specific toolchain.
- Its README directs contributors to Wikimedia Gerrit.
- This is the closest direct candidate for WaveWeaver's in-service writing editor.

Decision: retain as the leading editor candidate for a separately built and tested editor bundle. It is not a ready-to-install Wix npm dependency. A WaveWeaver integration still needs an adapter for draft loading and saving, author permissions, content sanitisation, accessibility, autosave/version history, and the Wix page interface. Do not copy the full repository into the Velo project without building and testing that integration.

### OTW Archive (Archive of Our Own)

Repository: https://github.com/otwcode/otwarchive

- Provides an open-source archive application for fanfiction, fanart, and fan videos.
- Its README states that the application currently has no public API.
- It is a Ruby on Rails application with its own database, search, cache, and deployment requirements.
- The README declares GPL-2.0-or-later, while the repository's LICENSE file contains the text of GNU GPL version 2. Confirm the intended licensing position with OTW before copying code.

Decision: use as a domain and architecture reference for work/chapter metadata, tags, ratings, warnings, comments, and archive discovery. It is not a Wix Velo module. Importing the application would be a separate Rails-platform or replatforming decision, not a drop-in integration.

### OTW Open Doors import tooling

Repositories:
- https://github.com/otwcode/open-doors-code
- https://github.com/otwcode/open-doors-eFiction
- https://github.com/otwcode/ao3-import

The Open Doors scripts process archive backups and metadata into tables used by OTW's archive-import workflow. The documented setup includes Python and MySQL; some archive formats require bespoke processing. The scripts are designed for the Open Doors migration process and do not establish a ready-made Wattpad or WEBTOON importer.

Decision: use as a reference for a future migration pipeline only. A WaveWeaver importer still needs the source platform's available export format, field mapping, author identity verification, chapter/order preservation, rights declarations, and import validation. Do not claim an import is supported until an actual export has been tested.

### LibreOffice Online

Repository: https://github.com/LibreOffice/online

- Provides a browser-based office suite with a server-backed application architecture.
- The GitHub repository describes itself as a read-only mirror and directs development contributions to LibreOffice Gerrit.
- The inspected COPYING file identifies the Mozilla Public License 2.0.
- Its application requires a substantial server/runtime environment; it is not a Wix page widget or a simple Velo dependency.

Decision: architectural reference for collaborative document editing and office-format compatibility. A production deployment would require separately operated infrastructure and an MPL compliance review. Do not copy the whole application into the Wix Velo repository.

### Wikimedia WS Export

Repository: https://github.com/wikimedia/ws-export

The GitHub README says the project has moved to https://gitlab.wikimedia.org/toolforge-repos/wsexport. It exports Wikisource books to formats including EPUB and PDF. Its documented local setup uses PHP/Symfony and optional Calibre for PDF and other export formats.

Decision: the GitHub repository is not the current development location. It may be relevant to a separately evaluated book-export pipeline, but it is not a Wix component and should not be copied from the old GitHub mirror without checking the maintained GitLab project, licence, dependencies, and build process.

## Current WaveWeaver implementation constraints

### Wix site and repository behaviour

The Wix site context checked for this review reports:

- Published Wix Editor site with Velo enabled.
- Free plan.
- Installed apps: Promote SEO, Wix Forms & Payments, Wix Invoices V1, Wix Online Programs, and Wix Payments.
- The installed-app list does not include Wix Members Area or Wix Stores.

The repository README states that the default branch is connected to the Wix site and that code committed and pushed to that branch appears on the site. Therefore, merging untested source changes into `main` can affect the published site's code.

The repository's `src/pages/README.md` also states that page-code files are associated with pages created in the Wix Editor and cannot be created as new page files from an IDE alone. A new author-writing page therefore requires the corresponding Wix Editor page to exist before its page code can be connected.

### Existing code

The current backend module contains initial functions for:
- Retrieving and creating a member's author profile.
- Creating and updating draft works.
- Creating and updating draft chapters.

The existing backend is a foundation, not a complete publishing service. The inspected source does not yet provide the integrated writing interface, version history, publication/retraction workflow, public discovery, Wattpad/WEBTOON import, print-order integration, or author-support payment flow.

The current package manifest contains Wix SDK dependencies and a Wix CLI development dependency. The connected Wix site context does not show a Members Area app. The member identity and permission path therefore needs to be verified in the actual Wix site before relying on the author backend end to end.

### Testing and release boundary

No Remote Desktop Commander device is connected in this session. The Wix site is a standard Wix Editor site, not a headless or Studio Two site that can be edited through the available remote build workflows. The Product Design plugin's full build workflow is not available in standard chat.

The existing GitHub Actions workflow validates backend syntax and lint only when relevant backend/package/workflow paths change. It does not run the Wix runtime, verify CMS collection permissions, exercise member authentication, or test the published site.

Decision: do not merge upstream source code or new production code into `main` until a compatible build and test environment is available and the member/page/data integration has been verified. Documentation changes can be reviewed independently; they are not evidence that the software integration is complete.

## Rights and publication controls

WaveWeaver's catalogue includes original works and works described as fanfiction, crossovers, retellings, or adaptations of third-party franchises. The platform must preserve that distinction.

The U.S. Copyright Office explains that a derivative-work registration covers only the new material added to the derivative work, not the underlying third-party material. Registration assistance by an attorney does not itself provide permission to make or distribute an adaptation. Before publication or physical printing, the platform needs a rights declaration and a process for identifying permissions, licences, public-domain status, or another legally supportable basis for each work.

For user-submitted works, counsel should also review the platform's notice-and-takedown, repeat-infringer, designated-agent, and counter-notice procedures. These are platform operating responsibilities and are not transferred wholesale to retained attorneys.

Official references:
- https://www.copyright.gov/what-is-copyright/
- https://www.copyright.gov/eco/help-limitation.html
- https://www.copyright.gov/512/

## Recommended technical sequence

1. Establish the Wix author/member identity and permissions model on the existing site.
2. Create the author-writing page in the Wix Editor so its page-code identity exists in the connected repository.
3. Build and test the VisualEditor integration as a separate editor bundle before connecting it to draft storage.
4. Implement draft autosave and version history, then author-controlled publication and public discovery.
5. Implement rights declarations, ratings, content warnings, age controls, takedown handling, and attribution before opening publication to third-party works.
6. Evaluate imports only against actual Wattpad and WEBTOON export files and their rights/format constraints.
7. Design print fulfilment and audience-support flows as separate financial systems. A promise that authors retain 100% of audience support requires processing costs to be funded separately; physical-copy pricing must cover production and fulfilment or a separate subsidy.

## Completion status

- Selected upstream source files and project documentation inspected: yes.
- Full source audit of all repositories in the three organisations: no.
- Upstream code copied into WaveWeaver: no.
- Commits pushed to LibreOffice, OTW Code, or Wikimedia: no; the connected identity has read-only access to the inspected repositories.
- New source-code integration merged into WaveWeaver: no.
- WaveWeaver implementation and testing constraints documented: yes.

A repository being reviewed, referenced, or listed in this document does not mean its code has been imported, built, tested, or merged.
