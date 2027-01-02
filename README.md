# WaveWeaver (Android)

WaveWeaver is a native Android literary discovery, reading, and rich-text story writing studio built with **Kotlin**, **Jetpack Compose**, **Material 3**, **Navigation Compose**, and **Room**.

## Core Features

- **Home Discovery**: Featured gothic hero billboard (*Dracula*) paired with 10 curated genre shelves containing 53 public-domain classics, plus a dynamic **Published on WaveWeaver** row displaying stories published from your library.
- **Reader / Work Detail**: View curated classic details or read published user stories with full rich-HTML formatting and table of contents parts.
- **Docs Library**: Search documents, filter by **All** / **Starred**, start from 6 literary templates (*Blank document*, *Short story*, *Poem*, *Essay*, *Chapter outline*, *Letter*), import `.txt`, `.md`, `.html`, `.docx`, `.odt`, and `.epub` files via Android's document picker, and rename/star/delete drafts.
- **Story Info**: Configure cover art (device Photo Picker or image URL), title, description, language, story type, tags, copyright, Mature / Completed / Published toggles, and multi-part Table of Contents.
- **Rich Text Document Editor**: Native formatting toolbar with undo/redo, heading styles, fonts, bold/italic/underline, text & highlight colors, alignment, bulleted/numbered lists, dividers, clear formatting, live word/character/paragraph counts, debounced Room auto-save, and `.txt` / `.html` export via Android share sheet.

## Architecture

- **UI**: Jetpack Compose + Material 3 dark theme (`Playfair Display`, `Roboto`, `Merriweather` bundled locally), edge-to-edge layout, adaptive `NavigationBar` / `NavigationRail`.
- **Persistence**: Room SQLite database (`waveweaver.db`) for documents/stories and DataStore Preferences for the local author profile.
- **DI**: Manual `AppContainer` in `WaveWeaverApplication`.
- **Navigation**: Type-safe Navigation Compose routes (`@Serializable`).

## Build

```bash
./gradlew assembleDebug
```

## Notes & Known Limitations

- The original web project used a proprietary Base44 backend and authentication service. In this standalone Android rewrite, documents and published stories are stored locally on the device via Room, and the author profile is stored locally via DataStore.
- PDF text extraction and DRM-protected Kindle formats (`.mobi`, `.azw`, `.azw3`) require external conversion to `.txt`, `.md`, `.html`, `.docx`, or `.epub` before import.