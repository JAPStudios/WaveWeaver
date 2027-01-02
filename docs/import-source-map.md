# WaveWeaver import and source map

Review date: 2027-01-02

## Current implementation

WaveWeaver's Base44 web application contains an author-selected file importer in `src/components/docs/ImportDialog.jsx`. It accepts TXT, Markdown, HTML, EPUB, PDF, DOCX, ODT and CBZ files, with a 10 MB per-file limit. PDF extraction uses private file storage and the Base44 document-extraction integration. The importer sanitizes imported HTML before placing the document in the writing library.

The importer does not log in to third-party writing accounts, scrape works, or fetch paid/private content. Authors supply files they are authorized to export or use.

The current GitHub `main` repository is an Android/Gradle application (Kotlin, Firebase and Android UI files). The Base44 web application is a separate TanStack Start application. The Wix WaveWeaver site is a Classic Editor site with Velo enabled. These are separate implementations; this document does not claim that their source trees are automatically synchronized.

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
| `kevinhendricks/KindleUnpack` | `master` | GPL-3.0; pull permitted, push unavailable | Use only as a separate tool for non-DRM files. No source code copied into WaveWeaver. |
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
- Preserve each upstream project's licence and attribution requirements if a future, separately reviewed component is reused.
- Commit project changes only to `JAPStudios/WaveWeaver`; do not attempt to push to external upstreams where the account has no push permission.
