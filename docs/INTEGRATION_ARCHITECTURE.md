# WaveWeaver integration architecture

## Purpose

WaveWeaver is the authoring and publishing service. Authors create and manage their own narratives; readers discover works and, where enabled, order physical editions. The systems below are potential software components supporting that service. They are not story authors and should not be treated as interchangeable applications.

## Integration decision

Do not merge the upstream repositories wholesale into this Wix/Velo repository. They are independently maintained applications with different runtimes, deployment requirements, data models, and licences. Keep each upstream application in its own source repository and deployment. Connect them to WaveWeaver through documented interfaces and narrowly scoped adapters.

## Components

### LibreOffice Online

- Upstream: https://github.com/LibreOffice/online
- Upstream default branch: `master`
- Upstream describes a Web Services Daemon, isolated kit processes, shared C++ code, a JavaScript client, and C++/JavaScript tests.
- Upstream source identifies the Mozilla Public License 2.0.
- Intended WaveWeaver role: browser-based document editing for authors.
- Integration boundary: a separately deployed document-editing service, connected through its supported document-hosting protocol and a WaveWeaver-controlled document-storage adapter. Do not copy the C++ server or client into the Wix/Velo application.

### OTW Archive

- Upstream: https://github.com/otwcode/otwarchive
- Upstream default branch: `master`
- Upstream describes a Ruby on Rails web application for archives of fanworks.
- Upstream README explicitly states that the software currently has no API.
- Upstream licence: GPL-2.0-or-later.
- Intended WaveWeaver role: evaluate archive-specific capabilities such as fanwork metadata, collections, and discovery.
- Integration boundary: deploy separately for evaluation. A production connection requires a deliberately designed and maintained interface; the upstream README does not provide an API to connect to. Until such an interface exists, use a clearly separate service boundary rather than pretending direct integration is available.

### MediaWiki

- Upstream: https://github.com/wikimedia/mediawiki
- Upstream default branch: `master`
- Upstream is a PHP wiki application.
- Upstream licence: GPL-2.0-or-later.
- Intended WaveWeaver role: optional knowledge-base or collaborative reference service, not the primary narrative editor or publishing database.
- Integration boundary: independent deployment with links or a separately designed API integration. Do not merge PHP application files into Wix/Velo.

## WaveWeaver application boundary

The current WaveWeaver backend is implemented with Wix modules (`@wix/web-methods`, `@wix/members`, `@wix/data`, and `@wix/essentials`). The inspected backend currently provides member-bound author profiles and draft work/chapter creation and editing. It does not yet implement publication, document-editor integration, archive synchronization, print ordering, payments, or fulfilment.

Keep WaveWeaver as the authoritative owner of author identity, work metadata, publication state, rights declarations, and reader-facing listings unless a future, explicitly designed service contract assigns a specific responsibility elsewhere. Avoid duplicating author or work records across services without stable identifiers and synchronization rules.

## Required work before production integration

1. Select and deploy the document editor independently; define document ownership, storage, save callbacks, version history, permissions, and recovery behavior.
2. Design an archive integration only after an API or other supported interface exists for the selected archive software.
3. Keep any MediaWiki knowledge base separate from the authoring and publishing data model.
4. Define authentication, authorization, data export, deletion, backups, audit logs, rate limits, monitoring, and service-failure behavior for every integration.
5. Review each upstream licence and all bundled dependencies before redistributing or modifying software. Preserve copyright and licence notices, publish corresponding source where required, and keep separately licensed components clearly separated.
6. Add automated contract and end-to-end tests before enabling cross-service writes or author-facing production features.

## Scope and status

This document records an integration architecture decision, not a claim that any upstream service has been deployed, merged, or connected. The three upstream projects remain separately maintained. The current WaveWeaver Wix/Velo application remains the publishing-service codebase.
