# Sacred Light — Cross-Platform Web App (PWA) & Auto-Sync Guide

Works on **every modern browser**:
- **Android** (Chrome, Firefox, Edge, Brave, Samsung Internet)
- **iOS / iPadOS** (Safari, Chrome — installable via *Share -> Add to Home Screen*)
- **Windows** (Chrome, Edge, Firefox, Brave)
- **Linux** (Firefox, Chromium, Chrome, Brave)
- **macOS** (Safari, Chrome, Firefox, Edge)

---

## 1. Do You Need a New Project in AI Studio or Can It Be the Same Project?

**Short answer:**
- Inside **Google AI Studio Build**, **yes — create a separate Web App project** for the browser version, because this current AI Studio workspace is configured as an **Android (Kotlin / Jetpack Compose) APK project** and cannot simultaneously build/preview a Node.js web bundle inside the same AI Studio sandbox.
- Outside AI Studio (on **GitHub**), **both apps can live together in ONE shared repository** (a "monorepo") so they share the **exact same Firebase backend, offline datasets, artwork, and version updates**!

### How the Shared Monorepo Works
```text
sacred-light/
├── android/                  <-- This Android app (Kotlin + Jetpack Compose)
├── web/                      <-- The Cross-Platform Web App / PWA (React + TypeScript + Vite)
├── shared-data/              <-- Single source of truth for BOTH apps!
│   ├── offline_art/          <-- Bundled artwork, portraits, maps, relic photos
│   ├── offline_data/         <-- chronological_saints_index.json, manuscripts, hymns, tabs
│   ├── privacy-policy.html   <-- Shared privacy policy
│   └── changelog.json        <-- Shared What's New release notes
├── firebase.json             <-- Shared Firebase Hosting + Firestore rules
└── firestore.rules           <-- Exact same security rules for Android & Web
```

---

## 2. How to Keep the Web App Automatically Updated Alongside the Android App

Use **three shared pillars** so adding a feature or new content updates Android AND Web smoothly:

1. **Same Firebase Project (Live Sync Automatically!)**
   - Connect the Web App to the **exact same Firebase project** used by this Android app (in Firebase Console -> *Project Settings* -> *Add app* -> **Web (`</>`)**).
   - Instantly, **Google Sign-In**, **Journal entries**, **Bookmarks**, **Community Bulletin Board**, **Prayers, Writings & Testimonies** (with Amen counts), **Shared Music Posts**, **Suggestion Polls**, **Faith Fellowship Chat**, **1-on-1 Direct Chat**, and **Firebase AI Logic (Gemini)** stay 100% live-synced across Android, iOS, Windows, and Linux!

2. **Shared Offline Content & Artwork (`shared-data/`)**
   - Keep JSON data files (like `chronological_saints_index.json`, prayers, novenas, hymns, tablatures, intercessors & petitions, multi-faith glossary, Bible history, earth stewardship & family how-to entries, and `offline_art/` images) in one shared folder on GitHub.
   - A tiny sync script copies `shared-data/` into both `android/app/src/main/assets/` and `web/public/` before building, so every new saint, song, bible, or painting appears in both apps automatically.

3. **Auto-Deploy Web Updates via GitHub Actions (Zero Manual Uploads)**
   - Every time you push an update from AI Studio to GitHub (`git push`), a GitHub Action automatically builds the `/web` PWA and deploys it to **Firebase Hosting** (or **GitHub Pages** / **Cloudflare Pages**) in ~60 seconds.
   - Because the Web App is a **Progressive Web App (PWA)** with a Service Worker, users on Android, iOS, Windows, and Linux receive the newest version automatically the next time they open the URL—no app-store review wait!

---

## 3. Recommended Cross-Platform Web Tech Stack (100% Browser-Native)

| Android Feature | Cross-Platform Web (PWA) Equivalent (Android, iOS, Windows, Linux) |
|---|---|
| Jetpack Compose UI & 4 Section Themes | **React + TypeScript + Vite + Tailwind CSS** (CSS custom properties switching between Cathedral/Museum, Cartoony Kids Garden, Cozy Library Journal & Majestic Earth) |
| Offline Bibles, 4,400+ Saints, Intercessors & Art | **IndexedDB + Service Worker (Workbox / `vite-plugin-pwa`)** for 100% offline caching after first load |
| 9-Instrument Audio, MIDI & Music Creator Studio | **Web Audio API** (polyphonic oscillator + harmonic envelopes working on iOS Safari, Chrome, Edge & Firefox) |
| English & Spanish Voice Narration | **Web Speech API (`window.speechSynthesis`)** with gender/language voice selection + warm cadence tuning |
| In-App Ebook Viewer (Gutenberg.org & Archive.org) | Browser EPUB/TXT/HTML/PDF viewer (`epubjs` / `pdfjs-dist`) + IndexedDB offline book shelf |
| Fullscreen Zoomable Art Museum | Pointer Events pinch-to-zoom + mouse wheel zoom (`1x–5x`) |
| 10 Multi-Genre Kids Games | **HTML5 `<canvas>`** with both **touch controls** (Android/iOS) and **keyboard/gamepad controls** (Windows/Linux) |
| Sign-In, Journal, Community, Shared Music & AI | **Firebase Web SDK v11** (`firebase/auth`, `firebase/firestore`, `firebase/ai`, `firebase/app-check`) connected to the same Firebase project |

---

## 4. Step-by-Step: Launching the Sacred Light Web App (v25.0 Parity)

### Step A — Push This Android App to GitHub
1. In AI Studio, click **Push to GitHub** (or download the ZIP and push it to a GitHub repository such as `sacred-light`).
2. Keep the Android project inside the repo (root or `/android`).

### Step B — Create the Companion Web App Project in AI Studio
1. Open a **new Web App project** in Google AI Studio Build.
2. Prompt it to build **"Sacred Light Web (PWA)"** using React + TypeScript + Vite + `vite-plugin-pwa`, referencing the same v25.0 features and the 4 visual atmospheres:
   - **Today**: Revolving Daily Prayer, Devotional & Reflection card, 8-pillar Heart of the Faith (Jesus' Message of Love, Adoration, Dulia, Hyperdulia, Christian, Catholic, Ecumenism & Sacred Names of God starting with El Elyon), Daily Mass Readings, Daily Multi-Faith & Earth News Preview.
   - **Treasury** (*Cathedral / Museum / Library theme*): 120 Offline Bibles, 12-Chapter Detailed Bible History & Jehovah's Witnesses Faith & Perspectives, 4,400+ Saints & Santoral, Extensive Intercessors & Patron Saints Guide (How to Be an Intercessor, How to Ask for Intercession & 30+ Petitions with Full Prayers), Prayers/Rosaries (per-bead art)/Novenas (per-day art)/Consecrations, Grand Art & Relics Museum, 18 Manuscripts, Expanded Multi-Faith Glossary, Gutenberg.org & Archive.org In-App Ebook Viewer, Sacred Music/MIDI/9-Instrument Tablature & User Music Creator Studio, Daily News, Community Board (Topics, Prayers/Writings/Testimonies with Amen counts, Shared Music with inline preview & offline download, Feature Petition Polls & Chat).
   - **Kids Garden** (*Cartoony Storybook theme*): Illustrated & Weekly Auto-Generated Bible/Saint Stories, Kids Prayers, 24 Full Sing-Along Songs with 9 Playable Instruments & Bouncing Ball, 10 Canvas Games, Faith Books & K–6 Homeschool.
   - **Journal** (*Cozy Library theme*): Reflections, Bookmarks & Cloud Sync.
   - **Earth, Science, Space & Home** (*God's Majestic Creation theme*): Environmental Science, Climate Change, Medicine & Healing, Clean Energy, Wildlife, Space, plus the Family, Home, Morals, Ethics, Self-Help & Self-Sufficient How-To Workshop.
3. Connect the Web App to your **existing Firebase project** so accounts, journals, bookmarks, Community Board, Shared Music, and Prayers/Testimonies are shared seamlessly between Android and Web.

### Step C — Enable Installable PWA on iOS, Android, Windows & Linux
Make sure your Web App includes:
- `public/manifest.webmanifest` (`display: "standalone"`, app icons 192×192 & 512×512, theme color `#1F3A5F`).
- `<meta name="apple-mobile-web-app-capable" content="yes" />` and `<link rel="apple-touch-icon" ... />` for iOS Safari.
- `vite-plugin-pwa` Service Worker so offline Bibles, prayers, songs, intercessors, and saints work even in Airplane Mode on phones and laptops.

### Step D — Deploy Free with Auto-Updates
Deploy to **Firebase Hosting** (`firebase deploy --only hosting`) or **GitHub Pages**:
- Users get one universal link (e.g. `https://sacred-light.web.app`) that opens instantly on **Android, iOS, Windows, and Linux**, and can be installed right to their Home Screen or Desktop!

---

*Developer Support: `chovetito12@gmail.com` • Package: `com.aistudio.sacredlight.vkpqrm`*
