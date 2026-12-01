# WaveWeaver upstream project reuse audit

Review date: 1 December 2026  
Target repository: https://github.com/JAPStudios/WaveWeaver  
Target application stack: Wix/Velo JavaScript web project

## Scope and permissions

The requested upstream repositories were inspected as separate projects. The connected GitHub account has read access but no push permission to LibreOffice/online, otwcode/otwarchive or wikimedia/mediawiki. No commits can be pushed to those repositories from this connection. Their code has not been merged into WaveWeaver.

The current WaveWeaver repository is a Wix/Velo project. Its inspected backend uses Wix Members, Wix Data and Wix web methods. Importing entire upstream repositories would not make their server runtimes, data models, build systems or deployment processes operate inside Wix/Velo. A safe reuse path requires extracting a specific component or running a separately deployed service behind a documented API boundary.

## Upstream findings

### LibreOffice Online

Repository: https://github.com/LibreOffice/online  
Default branch: `master`  
Inspected README: https://github.com/LibreOffice/online/blob/master/README  
Inspected COPYING: https://github.com/LibreOffice/online/blob/master/COPYING  
Declared licence in inspected COPYING: Mozilla Public License 2.0.

The README describes a multi-process document-rendering service: a Web Services Daemon, a client running in its own chroot, shared C++ code, a JavaScript client and C++/JavaScript test suites. It is a separate document-editing/rendering platform, not a Wix page module. It may be relevant to WaveWeaver's stated rich writing/editor ambition only after a deployment, API, identity, storage, collaboration, security and licensing integration design is completed. No code was copied or merged.

GitHub access: read-only; no push permission.

### OTW Archive

Repository: https://github.com/otwcode/otwarchive  
Default branch: `master`  
Inspected README: https://github.com/otwcode/otwarchive/blob/master/README.md  
Inspected LICENSE: https://github.com/otwcode/otwarchive/blob/master/LICENSE  
Declared licence: GNU GPL version 2.

The README describes an open-source archive application for fanworks, sponsored and managed by the Organization for Transformative Works. It states that there is currently no API for the software and directs contributors to its issue tracker and contribution policy. This is conceptually relevant to fanwork archive features, but it is not an embeddable Wix module and has no public API contract to integrate against. Any fork or derivative distribution must comply with GPL-2 obligations and the project's contribution and attribution requirements. No code was copied or merged.

GitHub access: read-only; no push permission.

### MediaWiki

Repository: https://github.com/wikimedia/mediawiki  
Default branch: `master`  
Inspected README: https://github.com/wikimedia/mediawiki/blob/master/README.md  
Inspected COPYING: https://github.com/wikimedia/mediawiki/blob/master/COPYING  
Declared licence: GNU GPL version 2 or later; the project notes that components may have other licences.

The README describes a PHP wiki engine with extensions, internationalisation and large-scale deployment. It is a standalone PHP application, not a Wix/Velo dependency. It could be evaluated as a separately deployed knowledge/documentation service if WaveWeaver defines a concrete wiki-like requirement. Its GPL terms and any component-specific licences must be reviewed before reuse or distribution. No code was copied or merged.

GitHub access: read-only; no push permission.

## Safe integration decisions

- Do not copy whole repositories into the Wix/Velo tree.
- Do not describe these projects as already integrated.
- For a document editor, assess LibreOffice Online as a separately hosted document service and define the editor-to-WaveWeaver identity, document storage, save/recovery, collaboration and export interfaces before implementation.
- For fanwork archiving, assess whether WaveWeaver needs a separate archive service or only selected product requirements. OTW Archive's lack of a public API means no API integration can be claimed.
- For knowledge-base or structured wiki content, assess MediaWiki as a separate service only if that requirement is explicitly part of WaveWeaver's scope.
- Before any code reuse, inspect the exact files, copyright notices, licence compatibility, dependency licences, security posture and required source-disclosure obligations. The target repository currently has no root licence file, so no target licence compatibility conclusion can yet be made.
- Keep upstream code and WaveWeaver-specific code separately attributable. Do not remove upstream notices or imply endorsement by the upstream projects.

## Verified result

This audit is a repository and integration assessment, not a code merge. No changes were made to the three upstream repositories. The only safe immediate repository action is to document the findings and define an integration boundary; actual implementation requires an approved component and technical contract.
