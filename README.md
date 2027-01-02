# WaveWeaver (Android)

WaveWeaver is a native Android literary discovery, reading, and rich-text story writing studio built with **Kotlin**, **Jetpack Compose**, **Material 3**, **Navigation Compose**, **Cloud Firestore**, and **Firebase Auth (Google Sign-In)**.

## Core Features

- **Home Discovery**: Featured gothic hero billboard (*Dracula*) paired with 10 curated genre shelves containing 53 public-domain classics, plus a live **Published on WaveWeaver** row streaming online stories published by authors.
- **Reader / Work Detail**: View curated classic details or read published user stories online with rich-HTML formatting and table of contents parts. Authors see an edit shortcut on their own published works.
- **Docs Library**: Sign in with Google to search your private cloud-synced documents, filter by **All** / **Starred**, start from 6 literary templates (*Blank document*, *Short story*, *Poem*, *Essay*, *Chapter outline*, *Letter*), import `.txt`, `.md`, `.html`, `.docx`, `.odt`, and `.epub` files, and rename/star/delete drafts.
- **Story Info**: Configure cover art (`https://` public image link), title, description, language, story type, tags, copyright, Mature / Completed / Published toggles, and multi-part Table of Contents. Turning **Published** on publishes the story live to Cloud Firestore for anyone to read.
- **Rich Text Document Editor**: Native formatting toolbar with undo/redo, heading styles, fonts, bold/italic/underline, text & highlight colors, alignment, bulleted/numbered lists, dividers, clear formatting, live word/character/paragraph counts, debounced Firestore auto-save with retry status, and `.txt` / `.html` export via Android share sheet.

## Architecture

- **UI**: Jetpack Compose + Material 3 dark theme (`Playfair Display`, `Roboto`, `Merriweather` bundled locally), edge-to-edge layout, adaptive `NavigationBar` / `NavigationRail`.
- **Cloud Backend & Auth**: Cloud Firestore (`stories/{storyId}`) secured by zero-trust `firestore.rules` (published stories readable by all; drafts and all writes restricted to the owning Google account) with Google Sign-In via Jetpack Credential Manager.
- **DI**: Manual `AppContainer` in `WaveWeaverApplication`.
- **Navigation**: Type-safe Navigation Compose routes (`@Serializable`).

## Build

```bash
./gradlew assembleDebug
```

## Notes & Known Limitations

- Cover images for published stories require a public `https://` image URL so online readers can load them.
- PDF text extraction and DRM-protected Kindle formats (`.mobi`, `.azw`, `.azw3`) require external conversion to `.txt`, `.md`, `.html`, `.docx`, or `.epub` before import.