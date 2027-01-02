# WaveWeaver import and source map

Review date: 2027-01-02

## One product, multiple source locations

WaveWeaver is the product. The following records describe where its code is currently stored and which synchronization relationships are evidenced; they do not describe separate WaveWeaver products.

| Source | Verified state | Synchronization status |
| --- | --- | --- |
| GitHub: `JAPStudios/WaveWeaver` | One repository on `main`. Its root README is titled “Git Integration & Wix CLI” and says the connected Wix site tracks the repository's default branch. The same repository currently contains Kotlin/Android source under `src/main`, root Gradle configuration, Firebase configuration and `docs/import-source-map.md`. | This is the repository identified by the README as connected to Wix. The README describes default-branch-to-site publishing; it does not by itself verify the current live site's rendered state. |
| Wix: `https://japbstudios.wixsite.com/waveweaver` | The account resolves this exact WaveWeaver site as published, with Velo enabled and Editor type “Editor”. Its site ID is `1c4aeaab-9a68-44ed-b6db-98e5a126a6ff`. | The GitHub README says this site's connected repository tracks the default branch. The site's existence and published status are verified; a fresh visual comparison of the live site against repository files has not been completed. |
| Base44: WaveWeaver app | App ID `6b0bd16169b68160526bdc36`; `app_type: user_app`; TanStack Start with React 19 and JavaScript. Its detailed app record reports `git_remote_source: cloudflare_artifacts`, `github_repo_url: null`; the GitHub connection reports `connected: false`. | No GitHub repository is connected to this Base44 app. The native `link-existing` operation is limited to Base44 CLI-created apps; this app is a `user_app` created through a browser session. The regular connect operation creates a new private repository, not a link to the existing `JAPStudios/WaveWeaver` repository, so it was not used. |
| Base44 URL variants | The supplied URLs are `waveweaver-link.base44.app`, `waveweaver-0251bb16.base44.app` and `waveweaver.base44.app`. | The authenticated Base44 app inventory returned one app named WaveWeaver, not three separate WaveWeaver app records. The URL variants have not been mapped to distinct app IDs. |

The term “TanStack Start” identifies the framework used by the Base44 source tree. WaveWeaver remains one product. The GitHub repository and Base44 source tree are stored in different systems, and the Base44 app currently has no GitHub connection. The supported native link-to-existing-repository flow is not available for this browser-created `user_app`; the ordinary connect flow would create another private repository instead of attaching the existing Wix-connected repository.

The GitHub repository's root `settings.gradle.kts` includes `:app`, while the current recursive GitHub tree does not show an `app/` directory. The repository also contains Android source under `src/main`. This is a repository/build-structure issue to resolve before claiming that its Android Gradle project builds. The Wix Git Integration README remains in the same repository and identifies the connected Wix publishing relationship.

## Current Base44 document importer

The Base44 WaveWeaver source contains an author-selected file importer in `src/components/docs/ImportDialog.jsx`. It accepts TXT, Markdown, HTML, EPUB, PDF, DOCX, ODT and CBZ files, with a 10 MB per-file limit. PDF extraction uses private file storage and the Base44 document-extraction integration. Imported HTML is sanitized before placement in the writing library.

The importer does not log in to third-party writing accounts, scrape works or fetch paid/private content. Authors supply files they are authorized to export or use.

## Import workflow

1. WaveWeaver Docs — create and organize drafts in the WaveWeaver writing library.
2. Google Docs — export a document as DOCX or PDF, then import the file.
3. Archive of Our Own — import an author-authorized EPUB or PDF export.
4. Wattpad — import an author-authorized EPUB or PDF export.
5. WEBTOON — import an authorized CBZ export.
6. Amazon Kindle — for non-DRM books only, use KindleUnpack to produce HTML, EPUB or PDF, then import that output. DRM-protected files are not supported.
7. LibreOffice — export to ODT, DOCX or PDF and use the same file-import path.
8. Wikisource — import an author-selected EPUB or PDF export.

These are file-format workflows, not direct account connections or API integrations.

## Upstream repository review

The listed upstream repositories were fetched for inspection. The connected GitHub account has pull access but no push access to these external repositories. No external upstream repository is modified by this project.

| Upstream | Default branch | License/status observed on 2027-01-02 | WaveWeaver use |
| --- | --- | --- | --- |
| `kevinhendricks/KindleUnpack` | `master` | GPL-3.0; pull permitted, push unavailable | Use as a tool for non-DRM files. No source code copied into WaveWeaver. |
| `TheOnlyWayUp/WattpadDownloader` | `master` | GitHub reports no declared license; pull permitted, push unavailable. Repository description advertises downloading paid stories. | Do not copy or integrate its downloader. Use author-authorized exports supplied by the author. |
| `Zehina/Webtoon-Downloader` | `master` | MIT; pull permitted, push unavailable | Its output format is compatible with the CBZ importer. No downloader code copied into WaveWeaver. |
| `LibreOffice/online` | `master` | GitHub API reports NOASSERTION; repository COPYING was previously reviewed as MPL-2.0. The repository describes itself as a read-only mirror; push unavailable. | Use interoperable ODT, DOCX and PDF formats, not the LibreOffice application code. |
| `otwcode/otwarchive` | `master` | GPL-2.0; pull permitted, push unavailable | AO3 platform source is not embedded. Import author-authorized EPUB/PDF exports. |
| `wikimedia/mediawiki-extensions-Wikisource` | `master` | GPL-2.0; pull permitted, push unavailable. GitHub identifies it as a mirror; upstream contribution uses Gerrit. | Import author-selected EPUB/PDF exports; do not embed the MediaWiki extension. |

The organization URLs for LibreOffice, OTW, Wattpad and Wikimedia are repository listings, not Git repositories themselves. They contain many unrelated projects and are not treated as instructions to clone every repository in each organization. Relevant repositories are selected by function and compatibility.

## Wattpad developer resources

The supplied `developer.wattpad.com` address and `https://www.wattpad.com/developer/docs` could not be read during this review. Historical references describe a former public API, but those references do not establish that an official public developer API is currently available. No undocumented endpoint, credential flow or private API is assumed.

## Boundaries

- Import only works and files the submitting author is authorized to use.
- Do not bypass DRM, paid access, login controls or platform restrictions.
- Do not copy third-party application code into WaveWeaver merely because its repository is public.
- Preserve each upstream project's licence and attribution requirements if a future component is reused.
- Commit project changes only to `JAPStudios/WaveWeaver`; do not attempt to push to external upstreams where the account has no push permission.
