# WaveWeaver import-source map

The import flow is intentionally export-based. It imports files supplied by the author; it does not sign in to third-party writing accounts or scrape works from those services.

## Integration order

1. WaveWeaver Docs — create and organize drafts in the WaveWeaver writing library.
2. Google Docs — export a document as DOCX or PDF, then import the file.
3. Archive of Our Own (AO3) — use the work's author-authorized EPUB or PDF download.
4. Wattpad — import an author-authorized EPUB or PDF export.
5. WEBTOON — import an authorized CBZ export.
6. Amazon Kindle — for non-DRM books only, run KindleUnpack and import its HTML, EPUB or PDF output. DRM-protected files are not supported.

## Current file support

The WaveWeaver importer accepts TXT, Markdown, HTML, EPUB, PDF, DOCX, ODT and CBZ. Google Docs DOCX/PDF exports and LibreOffice ODT exports therefore use the same file-import path. The importer does not directly connect to Google Docs, AO3, Wattpad, WEBTOON or Kindle accounts.

## Repository review and reuse boundaries

- `kevinhendricks/KindleUnpack`: GPL-3.0. Its non-DRM unpacked output is compatible with the importer's HTML, EPUB and PDF inputs. No KindleUnpack source code is copied into WaveWeaver.
- `TheOnlyWayUp/WattpadDownloader`: repository root did not expose a license file during review. No code is copied or adapted from it. WaveWeaver accepts author-authorized exports instead.
- `Zehina/Webtoon-Downloader`: MIT. Its CBZ output matches the existing CBZ importer. No downloader code is copied into WaveWeaver.
- `otwcode/otwarchive`: GPL-2.0-or-later. Its README states that AO3 has no public API. WaveWeaver uses author-authorized AO3 EPUB/PDF downloads rather than copying AO3 server code.
- `LibreOffice/online`: the repository's COPYING file specifies MPL-2.0. WaveWeaver uses interoperable document formats (DOCX, ODT and PDF), not the LibreOffice application code.
- `wikimedia/mediawiki-extensions-Wikisource`: GPL-2.0. WaveWeaver accepts author-selected Wikisource EPUB/PDF exports; it does not embed the MediaWiki extension.
- The LibreOffice, OTW and Wikimedia `/orgs/.../repositories` URLs are organization listings, not Git repositories themselves. The relevant repositories above were selected for document formats, AO3 and Wikisource; the entire organizations were not cloned.

Only `JAPStudios/WaveWeaver` is a project repository to which this workflow commits. The external upstream repositories remain unchanged.
