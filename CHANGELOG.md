# Changelog

Hackathon work for #BuildHybridAI 2026. The first commit is disclosed pre-existing code
(docs/PRE_EXISTING.md); everything listed here was built during the submission period.

## 2026-11-30, after the submission: version 1.0.1 (build 13) for Google Play

Not part of the hackathon entry. The submitted state is the tag `buildhybridai-2026-submission`.

- **Privacy policy inside the app**, as Google Play asks: Settings → Privacy → Privacy policy, and a link on the
  last getting-started step.
- **Anonymous usage statistics**, so that we can see how the app is used. A box on the last getting-started
  step ("Help us improve ContextFriend", ticked) and a switch under Settings → Privacy. Sent: how often the app
  is opened, the number of recordings, recorded and transcribed seconds, who wrote the notes, failures, links
  and shares, the kind of recording and the language spoken, plus the phone model, the Android and app version,
  the app language, Simple or Advanced mode and the Gemini Nano state. Never audio, text, titles or names:
  the app can only send numbers from a fixed list (`Telemetry.kt`, 5 unit tests). One Firestore document per
  installation in the EU under the anonymous sign-in id; apps cannot read the collection; switching the
  statistics off deletes the document, and Firestore deletes it after two years without use. Nothing is
  counted or sent before the user has left the getting-started screen, and the remote local-only switch stops
  the statistics too.
- Privacy policy page: a section about the statistics; the landing page no longer says "no tracking".
- Google Play: [docs/PLAY_STORE.md](docs/PLAY_STORE.md) for build 13 (how to replace build 12, new listing texts
  in the classroom line, Data safety with the statistics), seven store screenshots with new captions.
- Checked on the emulator with the signed build (docs/TEST_REPORT.md). 111 unit tests (493 strings per language).

## 2026-11-30

- **Submitted to #BuildHybridAI 2026 on Devpost** as "ContextFriend Pro: Classroom Memory in Your Pocket".
- **Release 1.0.0** (build 12) on GitHub, signed with the upload key, with checksums. The landing page's
  download serves it.
- **Demo video** (2:05, "Classroom Memory in Your Pocket"): the release build on the Pixel 11 Pro, filmed with
  the screen recorder, framed by illustrated classroom scenes. The phone records a talk by UC Berkeley under
  CC BY in the Lesson style. The illustrations, the opening animation, the music and the narration voice were
  made with AI tools; script, sources and how it was made are in docs/VIDEO_SCRIPT.md. It replaces a first
  cut of the same day that told the story from the teacher's meetings. On YouTube:
  https://youtu.be/Otd7ukxhbb8; the landing page has a "Watch the demo" button.
- **Phone run on a fresh install** of the release build (docs/TEST_REPORT.md): 121 s from Finish to Gemini Nano
  notes for 2:14 of speech (with the screen recorder running), offline notes in 16 s, cloud notes in 18 s
  through Play Integrity.
- **Privacy policy** page on the landing site (`site/privacy.html`); the Impressum link goes to the company's
  legal notice.
- **Google Play** preparation: docs/PLAY_STORE.md with the listing texts and the answers for the forms;
  store screenshots in docs/screenshots/play.
- Screenshots from the Pixel on the landing page and in the README; Devpost gallery images in
  docs/screenshots/devpost.
- **One story everywhere: classroom memory.** The Devpost text, the README and the landing page now lead with
  lessons ("Keep learning after the bell") and treat meetings as the second use. New gallery of ten images
  and a thumbnail in the look of the video; its three illustrations (in class, after the bell, at home)
  were generated with an image model and are marked as such. docs/DEVPOST.md is a copy of the Devpost form.
- A fictional lesson script for testers (docs/demo/lesson-water-cycle.md); docs/TESTING.md names the Lesson
  style and the current number of unit tests (106).

## 2026-11-29

- **Phone test of the release build** (1.0.0 candidate 2, signed, on the Pixel 11 Pro): recording, notes in
  the background, **cloud notes through App Check with Play Integrity**, **Gemini Nano with airplane mode on
  and Wi-Fi off**, the encrypted link and the privacy log all work (docs/TEST_REPORT.md).
- **Simple mode** (default) and **Advanced mode**: Simple shows only the recommended choices with larger
  buttons; a new recording asks one question, "What are you recording?" (Parent–teacher, Lesson, Another
  conversation), and uses the app language. Advanced (Settings) brings back summary styles, the spoken
  language, the notes engine, models, voice recognition, storage, app lock, screen capture and nearby transfer.
- **Splash scene** (replaces the animated logo): Android shows the logo, then a short classroom scene starts
  from that same logo: the board drops in and writes itself, the teacher steps in, three pupils come up, the
  phone with ContextFriend jumps in, listens and ticks off the notes, and the scene fades into the app (about
  3.5 s). Cold start only; a tap skips it; left out when animations are turned off on the phone. Drawn in
  Compose from one function of time (`Splash.kt`, 5 tests in `SplashTest.kt`); design reference
  `docs/design/splash/preview.html`, concept B chosen by Ron from three.
- Fixed: the setup screens chose the 3.3 GB ContextFriend engine before the Gemini Nano check had finished
  (Nano is now checked first, and the screens say "checking for Gemini Nano" until it answers).
- Fixed: Gemini Nano sometimes wrote the source ids into the text ("… constrained [s18]."); they now move to
  the source links, so the notes and shared summaries read cleanly.
- Version code 12; 106 unit tests (488 strings per language).

## 2026-11-28

- **Judge access:** Play Integrity for App Check. The Play Console app is linked to the Cloud project, the
  release certificate is registered on the Firebase app, and App Check accepts APKs installed from outside
  Google Play on devices that meet device integrity (FIREBASE_SETUP.md §4).
- **Release 1.0.0 candidates 1 and 2** on GitHub with checksums, signed with the upload key; candidate 2
  adds the Lesson format.
- **Landing page** on GitHub Pages (`site/`), deployed by a workflow: download, how it works, the hybrid
  table, install steps, local AI guide. No external fonts, scripts, cookies or tracking.
- **Animated splash** (Android 12+ splash API): the logo pops in, its sound bars move, the eyes blink.
- **First-launch introduction** in three steps, ending in one-tap "Get this phone ready" with the real
  state of speech, speakers and notes.
- **Local AI guide**: how to turn on Gemini Nano, with buttons to the Play Store and developer options,
  and the ContextFriend engine for phones without it.
- When Gemini Nano refuses, automatic mode writes the notes with the ContextFriend engine if it is
  installed; Meetings says which on-device engine is ready.
- docs/NEXT_STEPS.md: the timeline to the submission and the device test script.
- **Lesson format**: a teacher records a lesson and shares a summary with the pupils (topics, key ideas,
  examples, homework). The prompt writes for the pupils and never names a pupil (1 new unit test, 98 in total).

## 2026-11-26

- **Notes in the background.** A new foreground service (`ProcessingService`) makes the notes; it
  starts as soon as a recording ends, normally or interrupted, and keeps going with the screen off or
  another app open. Meetings cut off by a killed app continue from their saved progress on the next
  launch. Gemini Nano answers only while the app is on screen, so a meeting waits for the screen
  ("notes_waiting") and continues by itself when the app opens.
- **Percent done** on the meeting screen, in the list chip and in the notification, from real work:
  speech to text 65 %, speakers 25 %, notes 10 %.
- **Record while notes are made.** "New recording" stays available; a running notes job pauses for the
  recording (finished windows are kept, the chip says "Paused · N %") and continues afterwards. Heat and
  low-memory pauses are resumable too, no longer "failed".
- **Speed.** Debug builds compiled whisper.cpp, llama.cpp and sherpa at -O0; they are now optimised
  (-O3), about 3–4× faster than real time for speech to text on the Pixel 11 Pro.
- **Hearing sound.** The recording screen measured raw linear peaks, so a speaker a metre away looked
  like silence. The level is now 100 ms RMS in decibels with an adaptive noise floor (`SoundMeter`,
  4 unit tests): "picking up sound", "sound is coming in, but quietly — move closer", "no sound", and a
  live "Sound heard: mm:ss" counter.
- **Recording notification** no longer sorted under "Silent": status bar icon, running timer,
  Pause/Resume and Finish, a tap returns to the recording screen, shown on the lock screen without the
  meeting's title; no sound or vibration. A leftover "Creating notes" notification after processing is gone.
- **Recorder** is sturdier: a larger buffer, a slow write skips one second instead of ending the
  recording, read errors reopen the microphone up to three times, and interruptions show their reason.
- **Gemini Nano** tries the ways a phone may accept (preview model with JSON, plain, defaults; then the
  stable model), warms the model up once, and says "Gemini Nano is not ready on this phone yet" instead
  of a generic error. Processing failures are logged with stage and error type (never content).
- New copy in English, German and Hebrew (451 strings per language); 97 unit tests.

## 2026-11-25

- QR scanner no longer crashes the app when it closes: the camera frame copy checks its bounds and
  skips bad frames, and the frame reader closes on the camera thread (3 new unit tests).
- **Redesign** after a design review (docs/design/): three bottom tabs (Meetings, Receive, Settings);
  a recording setup screen and a full-screen recording view with real level bars; notes start by
  themselves after recording, with the real steps; distinct states (no speech, not created, needs
  attention, draft, reviewed, received); one main action per state with the rest in a menu;
  provenance per meeting instead of a global label; earlier notes kept and restorable after a cloud
  run; one "Share summary" entry; a full-page "Review what you send"; a Receive tab; Settings grouped
  with On-device AI, Get ready for offline notes and a readable privacy activity; the "Quiet Blue"
  colour scheme on every component, readable status bar, localized dates, Hebrew bidi isolation,
  content text direction. Meeting state logic in `MeetingState.kt` with 12 unit tests (90 in total).
- New and changed copy in English, German and Hebrew (429 strings per language).
- **Logo**: vector redraw and every asset generated from one script (docs/brand/): adaptive, round,
  themed and notification icons, in-app logo, PNGs, Play icon and feature graphic, Devpost thumbnail.
- Debug builds only: Settings → Advanced → "Add an example meeting" (synthetic text, no audio) to check
  the summary and review screens on an emulator without a microphone.
- Fixed while checking on the emulator: a just-received link bounced back to Receive; received notes
  said "Edited on this phone"; system back left the editor without asking (a cached function reference
  kept an old value); option labels were not tappable; "Nothing sent" was shown for requests that may
  have reached the server; English content was mirrored in the Hebrew UI.
- Judge guide, video script and other docs updated to the new screens; docs/DONE.md and docs/PENDING.md.

## 2026-11-24

- Firebase project `contextfriend-pro-hybrid` connected: Firestore pinned to eur3 in
  `firebase.json`, anonymous sign-in declared there too, TTL for expired links defined in
  `firestore.indexes.json` (deploys after the Blaze upgrade).
- Verified on the emulator against the live project: encrypted cloud link created and opened,
  Remote Config kill switch, privacy log (docs/TEST_REPORT.md).
- Fixes from that run: Remote Config is read only after its defaults are applied, and the kill
  switch stays closed until then; received meetings say where they came from and cannot be
  approved or re-shared; tapping a switch's label toggles it; the privacy panel says at once when
  the cloud is switched off.
- Blaze and AI Logic on; Firestore TTL for expired links deployed. AI Logic enforces App Check, and
  a cloud request refused by App Check now says that this copy of the app could not be verified
  instead of a generic failure (English, German, Hebrew).

## 2026-11-22

- Public repository, Apache-2.0 licence, disclosure of pre-existing code, hackathon
  decisions and agent rules.
- Firebase BoM 35.2.0, Firebase AI Logic 18.2.0 and the on-device SDK 16.0.0-beta08 added;
  Kotlin 2.1 to 2.4 (Firebase 35 ships Kotlin 2.4 metadata). Firebase options come from
  untracked `local.properties`, so no key is in the repository.
- Privacy core: deterministic local pseudonymiser (`Redaction.kt`), routing policy
  (`Policy.kt`), meeting templates and prompts (`Prompts.kt`). 55 unit tests with
  synthetic data, including a check that a cloud prompt contains none of the fixture's
  names or identifiers.
- Hybrid notes engine: Gemini Nano through Firebase AI Logic with `ONLY_ON_DEVICE`
  (Gemini Nano 4 preview option, JSON output, BUSY back-off, inference source checked on
  every answer), the prototype's Gemma 4 engine as the local alternative, chosen by policy.
  Map-reduce notes moved into a model-independent `Notes.kt`.
- Opt-in cloud notes: `CloudDraft` prepares the exact outgoing prompt on the device, the
  policy gate runs again right before sending, the answer is re-identified locally. Cloud
  backend: Vertex AI (Agent Platform) in an EU region, `ONLY_IN_CLOUD`.
- Firebase services: App Check (debug provider in debug builds, Play Integrity in release),
  anonymous Authentication, Remote Config (kill switch, cloud model, Nano option, chunk
  size, extra protected terms).
- Local privacy audit log (metadata only, encrypted in the vault, exportable as JSON).
- UI: AI & privacy screen (Gemini Nano status and download, engines, names to protect,
  privacy log), "where it ran" badge, meeting templates (parent–teacher, support plan,
  counselling, staff, medical, legal), privacy panel with the exact outgoing text, tap-to-
  redact name hints and consent. English, German and Hebrew strings.
- 71 unit tests, including the full notes pipeline with a fake model and proofs that the
  cloud model is never called without consent or with the kill switch on.
- CI on GitHub Actions (JVM unit tests). Opt-in "allow screen capture" setting (FLAG_SECURE
  stays the default). Default cloud location `eu`, the Vertex AI multi-region with EU data
  residency and in-EU ML processing.
- Encrypted cloud links ("hybrid if desired"): notes text only, XChaCha20-Poly1305 on the
  phone, Firestore stores ciphertext for at most 7 days; link or QR `CFS1:<id>:<key>`; the
  recipient decrypts locally. Firestore rules allow only that document shape and no listing.
  Remote Config template and `firebase.json` for deployment. 75 unit tests.
