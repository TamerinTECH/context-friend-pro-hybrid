# Devpost submission draft

> Draft for Ron to review and paste. Agents never submit. Everything claimed here must match the
> running app and the video; the story below is pasted into "About the project" as it is.

**Project name:** ContextFriend Pro Hybrid

**Tagline (≤ 200 chars):** Meeting notes for teachers where the conversation never has to leave
the phone: our own on-device speech engines plus Gemini Nano via Firebase AI Logic, and the cloud
only with names replaced.

**Platform:** Android

**Video:** VIDEO_URL_HERE (YouTube, public, 2:30, English subtitles)

**Image gallery** (3:2, 1500 × 1000, in [screenshots/devpost/](screenshots/devpost/), upload in this order):
`1-hero.png`, `2-simple-mode.png`, `3-notes-with-sources.png`, `4-review-what-you-send.png`, `5-offline.png`,
`6-privacy-log.png`, `7-architecture.png`. Thumbnail: [brand/png/devpost-thumbnail-1200x800.png](brand/png/devpost-thumbnail-1200x800.png).

**Built with (Devpost tags, 23 of 25):** Kotlin, Jetpack Compose, Android, Firebase, Firebase AI Logic, Gemini Nano, Gemini, Vertex AI, AICore, Firebase App Check, Play Integrity API, Firebase Authentication, Cloud Firestore, Firebase Remote Config, whisper.cpp, sherpa-onnx, llama.cpp, Gemma, C++, CMake, libsodium, GitHub Actions, GitHub Pages

---

## Submission form fields

**What date did you start this project? (MM-DD-YY):** 10-27-26

**Is your project new, or did it exist before Nov 11, 2026:** existed before

**If it existed before, explain what already existed and what you built or changed during the submission period:**

ContextFriend Pro started as an offline meeting recorder prototype written between 27 Oct and 6 Nov 2026: encrypted on-device recording, transcription with whisper.cpp, speaker separation with sherpa-onnx, notes from Gemma 4 through llama.cpp, review and approval, and phone-to-phone sharing. It had no Firebase, no Gemini Nano, no cloud and no Firebase AI Logic, and it was never public. It is imported unchanged as the first commit of the repository and disclosed in docs/PRE_EXISTING.md.

Built during the submission period (every later commit, listed by date in CHANGELOG.md): Firebase AI Logic hybrid inference (Gemini Nano 4 on the phone with ONLY_ON_DEVICE, Gemini on Vertex AI in the EU with ONLY_IN_CLOUD), the routing policy, the on-device pseudonymiser, "Review what you send" with consent and putting the names back, the "where it ran" badge from inferenceSource and the privacy log, App Check with Play Integrity, Authentication, Remote Config, end-to-end encrypted Firestore links, background processing with progress, school meeting and lesson summary styles, the redesigned interface in English, German and Hebrew with a Simple and an Advanced mode, the first-launch introduction and local AI guide, CI and 106 unit tests.

**Which platform(s):** Android

**Explain how your project meets the main technology requirement:**

ContextFriend Pro is an Android app whose generative AI runs on Firebase AI Logic, on the phone and in the cloud.

- On the phone: meeting and lesson notes are written by Gemini Nano 4 through Firebase AI Logic (firebase-ai with firebase-ai-ondevice), InferenceMode.ONLY_ON_DEVICE and OnDeviceModelOption.PREVIEW, verified on a Pixel 11 Pro. The app checks inferenceSource on every answer and rejects an on-device request that was answered in the cloud.
- In the cloud, only when the teacher asks: Gemini on the Vertex AI backend in the EU through Firebase AI Logic with InferenceMode.ONLY_IN_CLOUD, after names are replaced on the phone and the exact outgoing text is shown for consent.
- Firebase products: App Check (Play Integrity in release builds, debug provider in debug builds), anonymous Authentication, Remote Config (cloud model, Nano options, chunk size, local-only kill switch) and Firestore (ciphertext-only shared links that expire after 7 days).

Code: android/app/src/main/java/tech/tamerin/contextfriendpro/Hybrid.kt (the Firebase AI Logic calls), Policy.kt (routing), CloudDraft.kt and CloudShare.kt.

Gemini Nano on Android takes no audio, so speech to text and speaker separation run on local audio engines (whisper.cpp, sherpa-onnx) and hand the transcript to Gemini Nano. For phones without Gemini Nano, and for languages Nano is not validated for, an optional downloadable local engine (Gemma 4) keeps the notes on the phone.

**URL to a working demo, hosted application or test build:** https://tamerintech.github.io/context-friend-pro-hybrid/

**Testing instructions:**

No account or credentials needed; the app is free.

1. On an Android 12+ phone, open https://tamerintech.github.io/context-friend-pro-hybrid/ and tap "Download for Android" (or get ContextFriendPro.apk from https://github.com/TamerinTECH/context-friend-pro-hybrid/releases/latest). Allow your browser to install apps; Play Protect may warn about an app from outside Google Play.
2. Go through the three welcome steps and tap "Get this phone ready" on Wi-Fi (120 MB for speech to text and speaker separation).
3. Gemini Nano: on a phone with Gemini Nano (AICore), Meetings says "Ready offline: notes are written on this phone by Gemini Nano." If not, open Settings → On-device AI → Local AI guide (update AICore, open it once, then Refresh). Phones without Gemini Nano can download the ContextFriend engine (3.35 GB) there instead.
4. "New recording" → tick "Everyone knows this conversation will be recorded" → "Start recording" → speak or play an English conversation for 2–3 minutes → "Finish recording". The notes start by themselves with a percentage; keep the app open for the Gemini Nano step. The label says "Created on this phone · Gemini Nano"; every point links to its sources in the transcript.
5. Optional cloud: Settings → Cloud assistance → Names to protect: add the names that were spoken. Open the meeting → "Improve with Gemini (optional)" → "Review what you send" (names appear as [PERSON_1]) → "Send once to Gemini". Cloud requests need a real phone: App Check uses Play Integrity, so emulators are refused. Everything on the phone works without it.
6. More (Lesson summary style, sharing, airplane mode, privacy activity): docs/TESTING.md in the repository.

**URL to your open-source license:** https://github.com/TamerinTECH/context-friend-pro-hybrid/blob/main/LICENSE

---

<!-- About the project: paste everything below this line -->

## Inspiration

A teacher in Germany has a dozen conversations a week that matter: parent–teacher conferences, support-plan meetings, a worried pupil after class. Writing them up takes evenings. AI could do it in seconds, but these conversations are about children, and pasting them into a cloud chatbot is exactly what school data-protection rules and the GDPR forbid. So teachers either don't use AI, or they break the rules quietly. And the lessons themselves are gone once the bell rings: a pupil who was ill, or one who needs to go over it again, has only a classmate's notes.

TamerinTECH builds [ContextFriend](https://www.context-friend.com), an AI product for schools that runs locally. For #BuildHybridAI we asked: what if the phone in a teacher's pocket did the whole job, and the cloud were a door the teacher opens on purpose, not a fallback that happens silently?

## What it does

ContextFriend Pro records a meeting and turns it into notes the teacher can check, on the phone:

- **Speech to text and speaker separation** run on our own native engines (whisper.cpp, sherpa-onnx).
- **Gemini Nano writes the notes on the phone** through Firebase AI Logic with `InferenceMode.ONLY_ON_DEVICE`. Every point links to the transcript lines it came from. On phones without Gemini Nano, and for German and Hebrew, our Gemma 4 engine writes them, still on the phone.
- **The cloud only when the teacher asks.** Names, e-mail addresses, phone numbers, dates and school names are replaced on the phone with placeholders like `[PERSON_1]`. The teacher sees the exact text that would leave the phone, can tap anything that still looks like a name, and consents. Gemini in the cloud (Vertex AI in the EU) improves the notes, and the phone puts the real names back.
- **Lessons, too.** The teacher records a lesson (after telling the class) and later sends the pupils a summary: the topics, key ideas as explained, examples and homework. The lesson format writes for the pupils and never names a pupil. After the teacher has reviewed it, the summary goes out through any messenger or e-mail, or as an encrypted link.
- **It shows where every result ran**, from Firebase AI Logic's `inferenceSource`, and keeps a privacy log with metadata only, never content.
- Notes are made in the background with an honest percentage, and can be shared phone to phone or through an end-to-end encrypted link.
- **Simple by default.** Simple mode shows only the essentials: one question, "What are you recording?", a consent check and a large record button. Advanced mode brings back every option.

## How we built it

**Hybrid inference as a privacy boundary.** Most hybrid apps use the device to save cost or latency and fall back to the cloud. We turned that around: the device is the default, and the cloud is a deliberate, inspected, consented step.

- **One inference mode per task.** Meeting notes use `ONLY_ON_DEVICE` (Gemini Nano 4 via `OnDeviceModelOption.PREVIEW`); the opt-in cloud request uses `ONLY_IN_CLOUD`. We never use `PREFER_ON_DEVICE` for meeting content: it would send a meeting to the cloud without asking whenever the model is not downloaded.
- **Trust, but verify.** `inferenceSource` is checked on every answer. An on-device request answered `IN_CLOUD` is discarded and logged as a policy violation (unit-tested).
- **Our engines do what Nano can't.** Gemini Nano on Android takes no audio, so speech and speakers run on optimised native code. On a Pixel 11 Pro, speech to text runs about 3–4× faster than real time:

$$\text{RTF} = \frac{t_\text{processing}}{t_\text{audio}} \approx 0.25\text{–}0.33$$

- **Map-reduce within Nano's limits.** A Gemini Nano request holds about 4,000 tokens, a few minutes of conversation. A transcript of $T$ tokens is split into $k = \lceil T / C \rceil$ chunks, with a budget $C$ that leaves room for the prompt and the answer. Each chunk becomes partial notes that keep their source line ids, and the partial notes are merged the same way until one set remains. A 12-minute meeting took five on-device requests. Nothing is cut off silently.
- **A deterministic pseudonymiser** (no model, fully unit-tested) prepares the cloud prompt. The placeholder mapping lives in memory for one request only.
- **Firebase around it:** App Check with Play Integrity, anonymous Authentication, Remote Config (cloud model, Nano options, chunk size, and a kill switch for local-only mode; consent cannot be switched off remotely), and Firestore holding only ciphertext for shared links (XChaCha20-Poly1305, deleted after 7 days). Everything runs in the EU.
- **Honest progress.** The percentage comes from the real work, weighted by each stage's typical share:

$$p = 0.65\,p_\text{speech} + 0.25\,p_\text{speakers} + 0.10\,p_\text{notes}$$

  Speech and speakers run in a foreground service and continue with the screen off. A meeting cut off by a killed app continues from its saved progress.
- Kotlin and Jetpack Compose, an English, German and Hebrew (right-to-left) interface, and 106 unit tests on synthetic data that run in CI on every push.

## Challenges we ran into

- **"Available" is not "ready".** On our Pixel, Gemini Nano refused requests with error code 8 while `checkStatus()` reported AVAILABLE. It started answering only after AICore had been opened once. We added a chain of request variants (preview model with JSON output, plain text, defaults, then the stable model), one warm-up, a clear message ("Gemini Nano is not ready on this phone yet") and an in-app guide to turn it on. In automatic mode the app switches to our Gemma engine when it is installed.
- **Nano answers only while the app is on screen.** Long meetings are processed in the background, so the notes step waits for the screen and continues by itself when the teacher opens the app. Speech and speakers keep going in the meantime.
- **Quiet speech looked like silence.** Our level meter measured raw peaks, so a person speaking a metre away showed "no sound". We switched to 100 ms RMS in decibels with an adaptive noise floor $F$:

$$L = 20\log_{10}\sqrt{\frac{1}{N}\sum_{i=1}^{N} x_i^2}, \qquad \text{sound} \iff L > -42 \;\lor\; L > \max(F + 10,\,-60)$$

  $F$ follows the level down at once and rises by only 0.05 dB per block, so a steady hum becomes background while a voice stands out.
- **Language.** Gemini Nano's on-device validation covers English, but our first users speak German, so routing picks our own engine there instead of pretending.
- **Regulation.** The free Gemini Developer API tier cannot be used for apps offered in the EEA, so the cloud path runs on Vertex AI in the EU multi-region.
- **Judges install from outside Google Play.** App Check has to accept our APK on real phones and still refuse emulators and modified devices: Play Integrity with the Play Console linked, the release certificate registered, and app versions from outside Play allowed.
- **Back-to-back meetings.** A teacher can start the next recording while notes are being made. The running job pauses, keeps its finished parts, and continues afterwards.

## What we learned

- **The inference mode is a privacy decision**, not a performance setting. `ONLY_ON_DEVICE` versus `PREFER_ON_DEVICE` decides whether a child's name can leave the phone.
- **`inferenceSource` makes privacy provable.** We don't claim where the AI ran; the app shows what Firebase AI Logic reports for each answer.
- **On-device AI has states, and the interface must explain them:** not downloaded, downloading, available but not ready, busy. A guide and a fallback beat a generic error.
- **A small context window made the notes better.** Map-reduce with source ids means every point can be checked against the transcript, which is exactly what a teacher needs before notes go into a pupil's file or a summary goes to the class.
- **Gemini Nano 4 handles structured output.** On the Pixel it returned valid JSON notes with sources for a 12-minute meeting, on the phone.
- **Measure on the real phone.** Emulator timings misled us, and our debug builds compiled the native engines without optimisation; the optimised build on the Pixel was several times faster.

## What's next

German on-device notes with Gemini Nano once validated, the iOS edition with Apple Foundation Models through Firebase AI Logic, and pilots with our partner schools.

## Built during the hackathon

The offline recorder prototype (whisper.cpp transcription, sherpa-onnx speakers, Gemma notes, encrypted vault, phone-to-phone sharing) was written between 27 Oct and 6 Nov 2026 and is disclosed as the first commit of the repository. Everything else was built during the submission period: Firebase AI Logic hybrid inference (Gemini Nano on the phone, Gemini in the cloud), the routing policy, the pseudonymiser and "Review what you send", re-identification, the privacy log, App Check, Authentication, Remote Config, the encrypted Firestore links, background processing, the new interface and all tests. Details: `docs/PRE_EXISTING.md` and `CHANGELOG.md` in the repository.

## Try it

- Landing page with install steps: https://tamerintech.github.io/context-friend-pro-hybrid/
- APK (signed, Android 12+): https://github.com/TamerinTECH/context-friend-pro-hybrid/releases/latest

Free, no account needed.
