# Devpost submission draft

> Draft for Ron to review and paste. Agents never submit. Everything claimed here must match the
> running app and the video; the story below is pasted into "About the project" as it is.

**Project name:** ContextFriend Pro Hybrid

**Tagline (≤ 200 chars):** Meeting notes for teachers where the conversation never has to leave
the phone: our own on-device speech engines plus Gemini Nano via Firebase AI Logic, and the cloud
only with names replaced.

**Platform:** Android

**Built with (Devpost tags, 23 of 25):** Kotlin, Jetpack Compose, Android, Firebase, Firebase AI Logic, Gemini Nano, Gemini, Vertex AI, AICore, Firebase App Check, Play Integrity API, Firebase Authentication, Cloud Firestore, Firebase Remote Config, whisper.cpp, sherpa-onnx, llama.cpp, Gemma, C++, CMake, libsodium, GitHub Actions, GitHub Pages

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
- Kotlin and Jetpack Compose, an English, German and Hebrew (right-to-left) interface, and 98 unit tests on synthetic data that run in CI on every push.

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
