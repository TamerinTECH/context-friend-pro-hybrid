# Submission checklist — #BuildHybridAI 2026

Deadline: **Mon 30 Nov 2026, 14:00 PT = 23:00 Berlin.** Internal target: submitted by 18:00 Berlin.
Judging 10–16 Dec; the app and the Firebase project stay free and available until 16 Dec.

## Ron (external actions; agents never do these)

- [x] Register for the hackathon on Devpost (entry on behalf of TamerinTECH GmbH, Ron as Representative).
- [x] `npx firebase-tools login` with the TamerinTECH Google account (24 Nov).
- [x] `gcloud auth login` (24 Nov; the login works, only gcloud's legacy ADC copy could not be written).
- [x] Firebase console: Blaze and AI Logic (Agent Platform) are on: billing enabled, `aiplatform` and
      `firebasevertexai` APIs enabled (read back 24 Nov). See FIREBASE_SETUP.md.
- [ ] Confirm the €10 budget alert exists (the agent cannot read budgets without enabling the Budget API).
- [x] Pixel 11 Pro connected; Gemini Nano answers (26 Nov).
- [x] App Check debug tokens registered for the emulator and the Pixel (delete after testing).
- [x] Judge access: Play Integrity. Play Console linked to the Cloud project (28 Nov, "Protected with
      Play → Play Integrity API"); release SHA-256 on the Firebase app; App Check accepts APKs from
      outside Play on devices that meet device integrity (FIREBASE_SETUP.md §4).
- [x] Demo video cut by the agent on 30 Nov, 2:05 (VIDEO_SCRIPT.md): the phone records a CC BY talk; the
      illustrations, the opening animation, the music and the narration voice were made with AI tools.
- [x] Video on YouTube, public, not made for kids (30 Nov): https://youtu.be/Otd7ukxhbb8. The captions are in
      the picture; no separate subtitle track was uploaded.
- [x] Devpost draft (30 Nov): story, tags, repository, landing page and APK links, platform Android, the
      answers for the judges, the thumbnail and ten gallery images from docs/screenshots/devpost/. DEVPOST.md
      is a copy of the form.
- [x] Video URL in the Devpost draft (30 Nov); four of five steps complete.
- [ ] Google Play: test track, then production (PLAY_STORE.md). Not needed for the submission.
- [ ] Delete the App Check debug tokens.
- [x] Submitted on 30 Nov; Devpost shows "Submitted", five of five steps
      ([confirmation](devpost-submitted-2026-11-30.png)).

## Agent (in the repo)

- [x] Public repo, Apache-2.0 detected, disclosure of pre-existing code, CHANGELOG.
- [x] Firebase AI Logic imported and called at runtime (`Hybrid.kt`), per-task inference modes.
- [x] Privacy core, policy, notes pipeline, cloud draft, encrypted links: 90 unit tests, CI green.
- [x] Redesign after the design review (25 Nov), checked on the emulator in English, German and Hebrew
      (docs/design/, TEST_REPORT.md). Status lists: docs/DONE.md and docs/PENDING.md.
- [x] Logo assets: app icons, notification icon, Play icon and feature graphic, Devpost thumbnail (docs/brand/).
- [x] Firebase project `contextfriend-pro-hybrid` (24 Nov): Android app, local.properties, Firestore
      in eur3 + rules, Remote Config template, anonymous Auth.
- [x] After Blaze: Firestore TTL deployed (24 Nov, `expiresAt`; Firestore needs up to a day to activate it).
- [ ] Read back the TTL state as ACTIVE (`gcloud firestore fields ttls list`; needs `gcloud auth login` again).
- [ ] Decide on App Check enforcement for Firestore (AI Logic is already enforced).
- [x] Phone checks on the Pixel (docs/TEST_REPORT.md, 26, 29 and 30 Nov):
  - [x] Gemini Nano 4 status, notes, label "Created on this phone · Gemini Nano".
  - [x] Offline (airplane mode): Gemini Nano writes notes without network and App Check (29 and 30 Nov).
  - [ ] AICore quota/BUSY behaviour on a 30-minute recording.
  - [x] Cloud notes via `eu` with the release build through Play Integrity: placeholders out, names back,
        "Cloud-assisted", privacy log entry (29 and 30 Nov).
  - [x] Remote Config kill switch → local-only mode (emulator, 24 Nov).
  - [~] Encrypted link: created and opened on the emulator (24 Nov; again through the new Share and Receive
        screens 25 Nov); phone ↔ emulator still to do.
- [x] Release APK signed, published as a GitHub Release with checksums (1.0.0, build 12, 30 Nov).
- [x] Landing page on GitHub Pages (28 Nov): https://tamerintech.github.io/context-friend-pro-hybrid/
- [x] README and TESTING.md: "(phone check pending)" markers replaced by the phone results (30 Nov).
- [x] Final scan: `git log -p` for keys, tokens, real names (30 Nov, clean). Once more on the last commit.
- [x] Privacy policy page on the landing site; Google Play guide (PLAY_STORE.md).

## Judge access (open decision)

Judges install an APK. App Check must accept it for the cloud features:

1. **Play Integrity, recommended:** link the Firebase/Cloud project to the existing Play Console app
   `com.tamerintech.contextfriendpro`, register the release signing certificate SHA-256 in App Check,
   and allow apps not installed from Play (device integrity only). On-device features never need it.
2. **Fallback:** if Play Integrity cannot be set up in time, the on-device features still work for
   judges; the video shows the cloud path. The rules accept debug tokens, but a token inside a public
   APK would let anyone call our AI Logic quota, so we don't ship one.
