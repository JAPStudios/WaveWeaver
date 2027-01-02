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


## Upstream snapshot checked 2026-12-11

The following upstream heads were fetched for this review. They are reference repositories, not writable destinations for this account.

| Repository | Branch | Fetched head | Access / current status |
| --- | --- | --- | --- |
| `kevinhendricks/KindleUnpack` | `master` | `bf0ca6ece4e73494625e7950be3e259b6260774c` | Pull allowed; push not allowed. README identifies GPL-3.0. |
| `TheOnlyWayUp/WattpadDownloader` | `master` | `697590c1ce675d851686fc085663cd156050ca23` | Pull allowed; push not allowed. No repository-root LICENSE file was present in the fetched tree, so its code is not reused. |
| `Zehina/Webtoon-Downloader` | `master` | `3296ec9320d3e97cb6d3694ea816ef3c36f1bf8e` | Pull allowed; push not allowed. MIT license. |
| `LibreOffice/online` | `master` | `d0edfeabbdc969a9a66cf90976a63c2f4403a6d3` | Pull allowed; push not allowed. MPL-2.0. GitHub identifies this as a read-only mirror; upstream contributions go through LibreOffice Gerrit. |
| `otwcode/otwarchive` | `master` | `ee77ab8afd772674082ef82bcd3b991377c13971` | Pull allowed; push not allowed. GPL-2.0-or-later. Its README says the Archive has no API. |
| `wikimedia/mediawiki-extensions-Wikisource` | `master` | `44f713169f604048012e91655e67694c1046b440` | Pull allowed; push not allowed. GPL-2.0; GitHub is a mirror and upstream contributions use Wikimedia Gerrit. |

### Wattpad developer resources

The supplied `developer.wattpad.com` address and the newer Wattpad developer-docs URL did not return readable documentation during this check. The Wattpad organization’s `Wattpad/wattpad-php-sdk` repository is archived, has no repository-root LICENSE file and describes itself only as a PHP SDK for Wattpad's former public API. The current import path therefore remains author-supplied EPUB/PDF files. No undocumented endpoint, account credential flow or downloader code is assumed.

### Wikisource export project

The organization listing also surfaced `wikimedia/ws-export`. Its README says that the repository is archived and the project moved to `gitlab.wikimedia.org/toolforge-repos/wsexport`. It exports Wikisource books to formats including EPUB and PDF under GPL-2.0-or-later. WaveWeaver continues to accept an author-selected export file; this does not add a live Wikisource account connection.

### Push boundaries

The authenticated GitHub account has push permission only on `JAPStudios/WaveWeaver` among the repositories listed above. The external repositories were fetched and reviewed; no upstream branches were changed and no commits were attempted against repositories where push permission is false. The LibreOffice and Wikimedia organization URLs are repository listings, not Git remotes.