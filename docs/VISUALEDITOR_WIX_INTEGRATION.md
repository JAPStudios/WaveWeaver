# VisualEditor-to-Wix Integration Plan

Status: engineering design; not an implemented or tested integration.

## 1. Target architecture

WaveWeaver is an existing Wix/Velo application. The editor must integrate with that application rather than replace it with a separate React application or a MediaWiki installation.

Use the standalone VisualEditor core as the editing surface inside a Wix HTML Component. Do not use the MediaWiki-specific integration layer as if it were a Wix plugin. VisualEditor core can run independently, but it was designed around an annotated HTML document model; WaveWeaver must supply the document-loading, serialization, persistence, and revision services.

The browser-side flow is:

1. A Velo page loads the selected draft through an authenticated web method.
2. The page sends a versioned `load-document` message to the HTML Component.
3. The component initializes VisualEditor with the document representation and editing configuration.
4. VisualEditor changes are serialized to the agreed WaveWeaver HTML format.
5. The component sends debounced `document-changed` messages to the page.
6. The page calls an authenticated Velo save method. The backend verifies ownership, draft status, document size, and revision precondition before writing.
7. The page displays saved, saving, or save-failed state. A failed save must not discard the editor's unsaved content.

## 2. Existing repository facts

The current root package is a Wix CLI/Velo project. Its scripts are `wix sync-types`, `wix dev`, and `eslint .`; React 18.3.1 is a development dependency, not evidence that the Wix site is a React application.

The existing `src/backend/waveweaver.web.js` already:
- authenticates site members;
- resolves each member's author profile;
- creates draft works and chapters;
- updates an author's own draft chapter;
- rejects edits to another author's chapter and to non-draft chapters;
- accepts chapter body text up to 450,000 characters.

It does not currently provide a draft-chapter read method, a revision-history collection, optimistic concurrency, or a VisualEditor HTML Component bridge. The current chapter update method replaces the chapter body; it does not preserve prior versions.

## 3. Integration boundaries

### Wix page code
Add the editor controller to the actual authoring page code after confirming the HTML Component's Wix element ID in the Wix Editor. Do not guess the element ID or create a duplicate authoring page.

The page controller is responsible for:
- selecting the active work and chapter;
- calling the backend read/save web methods;
- subscribing to the HTML Component's message event;
- sending load and save-result messages;
- displaying save state and handling unload/navigation warnings.

### HTML Component
The HTML Component hosts the VisualEditor core bundle and its CSS. It exposes a narrow message protocol and never receives Wix credentials, collection permissions, or privileged backend functions.

Message envelope:

```json
{
  "protocol": "waveweaver-editor",
  "version": 1,
  "type": "load-document",
  "requestId": "opaque-request-id",
  "document": {
    "chapterId": "chapter-id",
    "revision": 12,
    "format": "waveweaver-html-v1",
    "html": "<p>Draft content</p>"
  }
}
```

Supported message types:
- Page to component: `load-document`, `save-result`, `set-readonly`.
- Component to page: `editor-ready`, `document-changed`, `save-requested`, `editor-error`.

Validate the protocol name, version, message type, request identifier, and payload shape on both sides. Do not trust an author ID, member ID, work ID, or permission supplied by the iframe. The backend derives the member and author from the authenticated Wix session.

### Backend
Extend `src/backend/waveweaver.web.js` with:
- `getMyDraftChapter(chapterId)`: return only a chapter belonging to the current member's author profile and still in DRAFT state.
- `saveMyDraftChapter(chapterId, input)`: validate ownership and draft status; validate the HTML format and size; require the caller's expected revision; write the new body and increment the revision atomically if the Wix data API supports the required conditional update.
- a revision record for every successful content change, containing chapter ID, author ID, revision number, HTML body, and timestamp.

Create and configure a `WaveChapterRevisions` collection with access restricted to backend code. Do not rely on front-end collection permissions. Confirm Wix Data's transaction/conditional-write capabilities before claiming that revision increments are race-safe. If atomic compare-and-swap is unavailable, serialize writes per chapter or use a backend service that supports conditional writes.

## 4. Document format and security

Define `waveweaver-html-v1` as a constrained HTML document format. Preserve semantic headings, paragraphs, lists, emphasis, links, block quotes, and supported images. Do not persist editor-internal transient state as the public document.

Sanitize on the server before persistence and again before public rendering. Use an explicit allowlist for elements and attributes; reject scripts, event-handler attributes, executable URLs, embedded objects, and unsafe styles. Validate link protocols and image sources. Do not assume that contenteditable output is safe HTML.

Keep the canonical stored document separate from rendered reader markup so later editor upgrades can migrate the format without rewriting publication presentation.

## 5. VisualEditor source and licensing gate

Before adding VisualEditor source to this repository:
- pin an exact upstream commit;
- verify the applicable MIT license and retain its copyright/license notices;
- identify the minimal standalone-core build and its actual build/test commands;
- exclude MediaWiki-specific integration code unless a separately justified WaveWeaver requirement needs it;
- document the bundle-generation process and third-party notices.

The upstream repository's build system and private package metadata mean it must not be treated as a ready-to-install Wix npm widget. Build and package the standalone core deliberately, then test it in the Wix HTML Component sandbox.

## 6. Implementation sequence

1. Confirm the authoring page and HTML Component element ID in Wix.
2. Agree and document the HTML format and message protocol.
3. Configure the private revision collection and its indexes.
4. Add authenticated chapter-read and revision-aware save methods.
5. Build the standalone VisualEditor bundle with pinned source and notices.
6. Add the HTML Component bridge and Wix page controller.
7. Connect autosave, visible save status, retry behavior, and unsaved-change protection.
8. Add preview rendering using the same sanitized canonical format.
9. Test in Wix Local Editor and on a non-production test work before enabling the editor for authors.

## 7. Acceptance tests

The integration is not complete until all of these pass:

- An authenticated author can load their own draft chapter.
- An author cannot read or save another author's chapter by changing an ID.
- A published chapter cannot be modified through draft methods.
- Typing, formatting, undo, redo, and reload preserve the supported document structure.
- Autosave persists the latest content and a reload returns that content.
- A failed network save leaves the current editor content intact and offers retry.
- Two tabs saving the same revision do not silently overwrite each other's changes.
- Every successful save creates a retrievable prior revision.
- Restoring a prior revision creates a new revision rather than deleting history.
- Script tags, event handlers, javascript URLs, and unsafe embeds are rejected or removed.
- Public rendering uses sanitized output and does not expose editor-only state.
- The editor works in the actual Wix HTML Component sandbox at mobile and desktop viewport sizes.

## 8. Wix site inspection (2026-11-29)

The published WaveWeaver site was inspected through Wix's site-context page-list API:

- The static-page list returned 13 pages: About, Diverse Literature, FAQ, Fanfiction, Fantasy, Historical Fiction, Home, Humour, Non-Fiction, Romance, Science Fiction, WaveWeaver Originals, and Werewolf.
- The dynamic-page list returned no pages.
- None of the returned static pages was identified as an authoring or editor page.
- The current GitHub page-code tree contains no page-code file clearly named for authoring, writing, or editing.

This inspection does not prove that no app-managed or member-only Wix page exists: Wix's static-page API omits some app-managed pages. It does establish that the authoring page and its HTML Component cannot be identified from the currently exposed page list or repository page-code filenames. Do not ask the site owner to supply an element ID before checking the page itself, and do not invent an ID. The next technical step is to inspect the actual authoring page in the Wix Editor or establish that the page must first be created.

## 9. Current execution boundary

This design can be committed to the repository now. A tested implementation cannot honestly be claimed until the Wix HTML Component ID and collection configuration are confirmed and the Wix Local Editor build/test environment is available. The previously checked Remote Desktop connection had no available device, so no local Wix CLI or browser test has been run.
