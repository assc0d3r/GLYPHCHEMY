<div align="center">

<br />

<img src="./src/assets/images/hero_custom_keycaps_1796644542841.jpg" alt="GLYPHCHEMY — Custom frosted mechanical keyboard with acid-lime accent keycaps" width="100%" />

<br />
<br />

<h1>GLYPHCHEMY</h1>

<p><strong>Your keyboard, modded your way.</strong><br />
Live Morphe patch source for Gboard — pick the exact frosted glass, AMOLED black, key sounds, and swipe tweaks you want.</p>

<p>
  <a href="https://morphe.software/add-source?github=assc0d3r/GLYPHCHEMY">
    <img src="https://img.shields.io/badge/Add%20to%20Morphe-↗-C8FF2E?style=for-the-badge&labelColor=111111&color=C8FF2E" alt="Add source to Morphe" />
  </a>
  <a href="https://github.com/assc0d3r/GLYPHCHEMY/blob/main/patches-list.json">
    <img src="https://img.shields.io/badge/Patches-122%20live-111111?style=for-the-badge&labelColor=111111&color=27272A" alt="122 live patches" />
  </a>
  <a href="https://github.com/assc0d3r/GLYPHCHEMY/releases">
    <img src="https://img.shields.io/badge/Manifest-v1.0.66-111111?style=for-the-badge&labelColor=111111&color=27272A" alt="Manifest v1.0.66" />
  </a>
  <a href="./LICENSE">
    <img src="https://img.shields.io/badge/License-GPL--3.0-111111?style=for-the-badge&labelColor=111111&color=27272A" alt="GPL-3.0 License" />
  </a>
</p>

<p>
  <a href="#pick-your-typing-vibe">Vibes</a> &nbsp;·&nbsp;
  <a href="#whats-in-the-web-catalogue">Web App</a> &nbsp;·&nbsp;
  <a href="#get-started-in-3-steps">Install</a> &nbsp;·&nbsp;
  <a href="#patch-roadmap-36-ideas">Roadmap</a> &nbsp;·&nbsp;
  <a href="#run-the-site-locally">Dev Setup</a>
</p>

</div>

---

## No bloated all-or-nothing mods.

Every patch in **GLYPHCHEMY** is individually selectable, manifest-backed (`patches-list.json`), and checked against exact `com.google.android.inputmethod.latin` build signatures before you patch in Morphe.

| Live Inventory | Bundled Snapshot | License | Source Format |
| :---: | :---: | :---: | :---: |
| **`122`** patches | **`v1.0.66`** | **`GPL-3.0`** | **Morphe** (`patches-list.json`) |

---

## Pick your typing vibe

Four curated setups drawn from the live patch catalogue — mix, match, or toggle off anything you don't need.

<table>
  <tr>
    <td width="50%" valign="top">
      <p align="center">
        <img src="./src/assets/images/sticker_frosted_glass_1796644544555.jpg" alt="Frosted glass prism sticker" width="110" />
      </p>
      <h3>01. Frosted Glass & Key Effects</h3>
      <p>Translucent blur behind every row, smooth press ripples, glide trails, and tactile key sounds that feel like a custom desk board.</p>
      <p><sub><code>Frosted Glass</code> · <code>Glass Panel</code> · <code>Key Press Visual Effects</code> · <code>Glide Trail</code></sub></p>
    </td>
    <td width="50%" valign="top">
      <p align="center">
        <img src="./src/assets/images/sticker_swipe_arrow_1796644545049.jpg" alt="Chrome cursor swipe arrow sticker" width="110" />
      </p>
      <h3>02. Speed & Gestures</h3>
      <p>Spacebar cursor scrubbing, swipe-to-delete words, custom long-press flicks, and zero-lag typing shortcuts built for fast thumbs.</p>
      <p><sub><code>Samsung Spacebar Gestures</code> · <code>Swipe Right to Undo</code> · <code>Custom Hold Popups</code></sub></p>
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <p align="center">
        <img src="./src/assets/images/sticker_thock_keycap_1796644543974.jpg" alt="Acid-lime mechanical keycap sticker" width="110" />
      </p>
      <h3>03. True Midnight AMOLED</h3>
      <p>Pitch-black OLED surfaces across body, header, and nav bar with clean rounded key shapes, custom sounds, and zero grey washout.</p>
      <p><sub><code>AMOLED Dark Keyboard</code> · <code>Custom Key Sounds</code> · <code>Key Shape</code> · <code>Rounded Panel</code></sub></p>
    </td>
    <td width="50%" valign="top">
      <p align="center">
        <img src="./src/assets/images/sticker_incognito_visor_1796644547159.jpg" alt="Sunglasses mascot peeking over spacebar sticker" width="110" />
      </p>
      <h3>04. Ghost Mode & Privacy</h3>
      <p>Manual incognito toggle, stripped trackers, blocked app hijacking, and offline-first clipboard & dictionary control.</p>
      <p><sub><code>Manual Incognito</code> · <code>Block App Hijacking</code> · <code>Remove Permissions</code> · <code>Offline Only</code></sub></p>
    </td>
  </tr>
</table>

---

## Get started in 3 steps

> [!NOTE]
> The website is a **catalogue and interactive preview** — actual patch selection and APK patching happen inside **Morphe**.

1. **Add the source** — Tap [**Add source to Morphe ↗**](https://morphe.software/add-source?github=assc0d3r/GLYPHCHEMY) or paste `assc0d3r/GLYPHCHEMY` into Morphe's patch sources.
2. **Match your Gboard build** — Check the target `com.google.android.inputmethod.latin` version listed in the Compatibility table before patching.
3. **Pick & patch** — Enable only the tweaks you want, configure patch options, build, and install your custom APK.

---

## What's in the web catalogue

Built with **React 19 · TypeScript · Vite · Tailwind CSS v4** in a tactile archival-paper & obsidian dual-theme design (`Bricolage Grotesque` + `Plus Jakarta Sans` + `JetBrains Mono`).

- **Interactive Sticker-Bomb Hero** — Drag, shuffle, pop, and toggle 6 vinyl die-cut stickers on the hero keyboard board (saved automatically to `localStorage`).
- **Live Key Sound Check** — Playable mini keycap strip powered by a zero-dependency Web Audio synthesizer (`Thock`, `Click`, `Soft`, `Mute`).
- **One-Tap Vibe Presets** — Asymmetric bento cards showing live matched patch counts that filter straight into the Patch Library.
- **Live Manifest Explorer** — Syncs `patches-list.json` from GitHub on load, tab focus, and every 3 minutes, with a bundled `122`-patch offline snapshot (`v1.0.66`).
- **Search, Filter & Sort** — Instant full-text search (`/` shortcut, `Esc` to clear), category tabs, default-state filter, sort modes, and expandable option/dependency specs.
- **Typing Playground & Visual Studio** — On-screen QWERTY/Symbols keyboard with physical key sync, plus skin (`Aurora`, `Obsidian AMOLED`, `Arctic`, `Ember`) and key-roundness controls.
- **Stock Gboard vs. GLYPHCHEMY Matrix** — Live manifest-matched comparison across 9 capability categories.
- **Interactive Roadmap & Idea Board** — Kanban and Grid board of 36 patch concepts with local upvoting, stage moves, custom idea composer, library cross-links, and Markdown/JSON export.
- **Dual-Theme Switcher** — Crisp `Light` (archival paper), `Dark` (matte obsidian), and `Auto` (system) modes.

---

## Patch Roadmap (36 Ideas)

Proposed, non-overlapping Gboard patch concepts grounded in existing GLYPHCHEMY hooks. Expand a subsystem below to browse them all (or vote/move cards inside the web app's **Roadmap** section).

<details>
<summary><strong>01. Typing, Gestures & Cursor Precision</strong> &nbsp;·&nbsp; 7 ideas</summary>

- **Smart Pair Auto-Close & Wrap Selection** (`Planned` · Quick win) — Typing `(`, `[`, `{`, `"`, or `` ` `` wraps selected text or inserts the pair and steps the cursor left; backspacing between an empty pair deletes both. *Builds on: Toolbar Text Action Service Capture.*
- **Shift + Spacebar Drag to Select Text** (`Prototyping` · Medium) — Hold `Shift` while sliding on the spacebar to highlight characters or words like desktop `Shift+Arrow`. *Builds on: Samsung Spacebar Gestures, Toolbar Text Action Service Capture.*
- **Word-Jump & Line-Edge Spacebar Acceleration** (`Exploring` · Medium) — Fast spacebar scrubbing snaps word-by-word or to line edges with subtle haptic ticks for char, word, and line boundaries. *Builds on: Samsung Spacebar Gestures, Keypress Vibration Intensity Control.*
- **Accidental Enter / Send Guard** (`Idea Backlog` · Quick win) — Require a double-tap or brief hold on `Send` in chat/form apps when a draft exceeds *N* characters or ends mid-sentence. *Builds on: Per-app profiles, Enter Key Tasker Event.*
- **Smart Backspace Un-Autocorrect Lock** (`Exploring` · Deep hook) — Backspacing right after an auto-correction reverts it and temporarily suppresses that replacement for the rest of the session. *Builds on: Swipe Right to Undo, Learn typed words.*
- **Number-Row Flick for Math & Units** (`Idea Backlog` · Quick win) — Quick-swipe down on the number row for superscripts, fractions, and math symbols (`²`, `³`, `½`, `°`, `±`, `×`, `÷`). *Builds on: Custom Hold Popups, Custom Symbols.*
- **Adaptive Edge-Mistap Guard** (`Planned` · Quick win) — Reduces accidental `.` taps in URL/search bars (`how.are.you`) and adds an optional cooldown on `Enter` right after fast `Backspace` repeats. *Builds on: Field adaptation, Backspace Repeat Haptic Feedback.*

</details>

<details>
<summary><strong>02. Suggestion Strip & Inline Intelligence</strong> &nbsp;·&nbsp; 6 ideas</summary>

- **Inline Unit, Currency & Timezone Converter** (`Planned` · Quick win) — Typing `72f`, `15kg`, `140usd`, or `3pm est` surfaces a one-tap converted chip in the suggestion strip. *Builds on: Simple Calculator.*
- **Inline Date & Relative-Time Resolver** (`Planned` · Quick win) — Typing `next fri`, `+3d`, `now`, or `iso` suggests formatted dates inline without opening a popup panel. *Builds on: Simple Calculator, Snippets & Scripts.*
- **Universal Slash-Commands & Trigger Expansion** (`Exploring` · Medium) — Typing `;addr`, `/shrug`, or `::sig` shows a native suggestion chip backed by `Snippets & Scripts` and dynamic QuickJS transforms. *Builds on: Snippets & Scripts, At-Mention & Email Strip Suggestions.*
- **Code & Identifier Strip Suggestions** (`Idea Backlog` · Medium) — Tokenize `camelCase`, `snake_case`, CLI flags (`--verbose`), and `#hex` colors in terminal/IDE fields instead of fighting them with prose spellcheck. *Builds on: Field adaptation, Learn typed words.*
- **Live Duplicate-Word & Unclosed-Bracket Chip** (`Idea Backlog` · Quick win) — Quiet one-tap fix chip when repeated words (`the the`) or unmatched parentheses/quotes appear in the current sentence. *Builds on: Spell Checker Chips, Grammar Checker.*
- **Multi-Locale Auto-Learn Expansion** (`Exploring` · Medium) — Expand local word learning beyond Arabic and English to any installed Gboard language, with one-tap sync to personal and Rambler voice dictionaries. *Builds on: Learn typed words, Rambler personal dictionary.*

</details>

<details>
<summary><strong>03. Clipboard & Productivity</strong> &nbsp;·&nbsp; 7 ideas</summary>

- **Clipboard Auto-Categorization & Filter Tabs** (`Planned` · Quick win) — Local regex filter row above the clipboard grid (`All`, `Links`, `OTP / Codes`, `Images`, `Pinned`, `Long`). *Builds on: Clipboard history, Clear Unpinned Clipboard Button.*
- **Smart OTP Auto-Expire** (`Planned` · Quick win) — Detects 4–8 digit verification codes, pins them to the first suggestion slot for 2 minutes, then auto-purges after paste or expiry. *Builds on: Clipboard history, Hidden Flags Override.*
- **Paste-With-Transform Long-Press Menu** (`Exploring` · Medium) — Long-pressing a clipboard card offers plain single-line text, case changes, Markdown link, quote (`> `), or a custom QuickJS script before pasting. *Builds on: Clipboard Drag-to-Reorder, Snippets & Scripts.*
- **Custom Link Cleaner Rules & Preview Diff** (`Exploring` · Quick win) — User-editable regex/domain rules (e.g., `x.com` → `fxtwitter.com`, trim Amazon URLs to `/dp/ID`, strip `amp`) with a subtle diff note and "paste raw" fallback. *Builds on: Clean clipboard links.*
- **Sensitive Clipboard Masking (Blur-Until-Tap)** (`Planned` · Quick win) — Blurs clipboard grid previews matching API keys, card numbers, or passwords until tapped. *Builds on: Clipboard history.*
- **Multi-Item Batch Paste** (`Idea Backlog` · Quick win) — Adds a "Paste combined" action in clipboard multi-select mode with selectable separators (newline, comma, space, bullet list). *Builds on: Clipboard history, Toolbar Editing Buttons.*
- **Inline Clipboard Search Bar** (`Idea Backlog` · Medium) — Compact filter input inside the clipboard header to locate older clips in long or permanent histories. *Builds on: Clipboard history, Web Clipboard.*

</details>

<details>
<summary><strong>04. Voice Typing (Rambler) & OCR</strong> &nbsp;·&nbsp; 5 ideas</summary>

- **Voice Instruction Presets (Quick Tone Chips)** (`Planned` · Medium) — One-tap chips on the Rambler listening bar (`Concise`, `Formal`, `Bullets`, `Code comment`, `Translate → EN`) that apply for a single utterance. *Builds on: Rambler custom instructions, Rambler Toolbar & Revert Extras.*
- **Ambient Noise Auto-Calibration** (`Exploring` · Medium) — Samples ambient noise during the first 300ms of recording so `Stop after silence` adapts to loud environments and quiet whispers. *Builds on: Rambler stop after silence, Rambler Custom Endpoint.*
- **Instant Dictation Rollback & Diff Strip** (`Idea Backlog` · Medium) — Shows a 5-second inline `Keep | Undo | Diff` strip after a cursor-aware voice edit replaces text. *Builds on: Rambler cursor-aware editing, Rambler Toolbar & Revert Extras.*
- **Offline Fallback Router for Custom Endpoint** (`Prototyping` · Quick win) — Falls back seamlessly to on-device Parakeet dictation when a custom Rambler endpoint fails a fast health check or times out. *Builds on: Rambler Custom Endpoint, Rambler voice typing.*
- **OCR Quick Post-Actions** (`Idea Backlog` · Quick win) — Instant filter chips on Scan Text results: numbers only, single line, extract URLs/emails, or send straight to Translate or Calculator. *Builds on: Enable OCR / Scan Text, Simple Calculator.*

</details>

<details>
<summary><strong>05. Visuals, Ergonomics, Audio & Haptics</strong> &nbsp;·&nbsp; 6 ideas</summary>

- **Per-Key-Class Haptic Profiles** (`Planned` · Quick win) — Distinct vibration amplitudes/waveforms for letters, `Space`, `Backspace`, `Enter`, and `Shift`. *Builds on: Keypress Vibration Intensity Control, Backspace Repeat Haptic Feedback.*
- **Dynamic Pitch & Velocity Key Sounds** (`Exploring` · Quick win) — Subtle ±4–8% random pitch/gain micro-variation per tap (and firmer tone during fast WPM bursts) for natural custom sound packs. *Builds on: Custom Key Sounds.*
- **Auto-Contrast Keycap Legibility for Glass** (`Exploring` · Deep hook) — Adapts frosted-glass keycap fill and label opacity to host app appearance and luminance. *Builds on: Frosted Glass, Glass Panel, Theme Follows Dark Mode.*
- **Auto Split / One-Handed Switch by Posture** (`Idea Backlog` · Medium) — Switches between split, one-handed, and standard layouts based on orientation or fold state with per-posture height memory. *Builds on: Enable split keyboard, Per-app profiles.*
- **Caps-Lock & Incognito Subtle Rim Glow** (`Idea Backlog` · Quick win) — Thin accent perimeter or spacebar underline when Caps Lock, Manual Incognito, or a temporary profile override is active. *Builds on: Rounded Keyboard Panel, Per-app profiles.*
- **On-Device Typing Heatmap & Mistap Lab** (`Idea Backlog` · Deep hook) — Opt-in local visualizer of tap offsets relative to key centers (disabled in password/incognito fields) to spot thumb drift. *Builds on: SwiftKey Mode, Key Press Visual Effects.*

</details>

<details>
<summary><strong>06. Privacy, Architecture & Quality-of-Life</strong> &nbsp;·&nbsp; 5 ideas</summary>

- **Patch Conflict & Synergy Advisor** (`Planned` · Quick win) — In-settings diagnostics listing missing companion patches, overlapping gestures, and recommended pairings. *Builds on: Developer options, SwiftKey Mode, At-Mention & Email Strip Suggestions.*
- **Safe-Mode Boot Trigger** (`Prototyping` · Quick win) — If Gboard crashes twice within 10 seconds, relaunch with experimental visual/shader overlays temporarily paused so PIN entry stays accessible. *Builds on: Expressive Keyboard (Beta), Key Press Visual Effects, Crash reporter (debug).*
- **Scheduled & Focus-Mode Profiles** (`Idea Backlog` · Medium) — Tie per-app keyboard profiles to time-of-day or Do Not Disturb schedules. *Builds on: Per-app profiles, AMOLED dark keyboard, Custom Key Sounds.*
- **Sanitized Shareable Recipe Export** (`Exploring` · Quick win) — Export non-sensitive preset bundles (theme, key shape, toolbar layout, sound pack ref, public snippets) without leaking learned words or clipboard data. *Builds on: Backup & Restore, Suggested Settings.*
- **Force-Incognito by Field Hint & Host** (`Idea Backlog` · Medium) — Automatically engage incognito mode on banking/medical browser hosts or fields whose hint mentions sensitive terms (`otp`, `cvv`, `seed`, `recovery`). *Builds on: Per-app profiles, Field adaptation.*

</details>

---

## Run the site locally

```bash
npm install
npm run dev      # starts Vite on http://localhost:3000
npm run lint     # TypeScript type-check (tsc --noEmit)
npm run build    # production build -> dist/
```

<details>
<summary><strong>Project structure</strong></summary>

```text
├── index.html
├── package.json
├── tsconfig.json
├── vite.config.ts
└── src/
    ├── main.tsx
    ├── App.tsx
    ├── index.css
    ├── assets/images/          # Hero keycaps photo + 4 die-cut vinyl sticker JPGs
    ├── components/             # Header, Hero, VibePresets, LiveDemo, Studio, Library, Comparison, Roadmap, Compatibility, Updates, Install/FAQ, Footer
    ├── data/
    │   ├── fallbackManifest.json
    │   └── roadmapIdeas.ts
    ├── types/manifest.ts
    └── utils/
        ├── keySound.ts         # Web Audio keycap & sticker synth
        └── manifest.ts
```

</details>

---

<div align="center">
  <p>
    <sub>
      Licensed under <a href="./LICENSE">GPL-3.0</a> · See <a href="./THIRD-PARTY-NOTICES.md">THIRD-PARTY-NOTICES.md</a><br />
      GLYPHCHEMY — Alchemy for every key.
    </sub>
  </p>
</div>
