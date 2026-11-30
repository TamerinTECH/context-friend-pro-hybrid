# Devpost submission: the texts as entered

> A copy of what is in the Devpost form for #BuildHybridAI 2026, kept here so the claims can be checked
> against the repository. **Submitted on 30 Nov 2026**:
> https://devpost.com/software/contextfriend-pro-private-ai-meeting-notes-for-teachers. Everything claimed
> here must match the running app and the video.

**Project name:** ContextFriend Pro: Classroom Memory in Your Pocket

**Elevator pitch:** Keep learning after the bell. Turn lessons and meetings into source-linked summaries,
with Gemini Nano on your phone and optional, teacher-approved cloud AI through Firebase AI Logic.

**Platform:** Android

**Video:** https://www.youtube.com/watch?v=Otd7ukxhbb8 (YouTube, public, 2:05, English narration with captions
in the picture; script in [VIDEO_SCRIPT.md](VIDEO_SCRIPT.md))

**"Try it out" links:**

- https://github.com/TamerinTECH/context-friend-pro-hybrid
- https://tamerintech.github.io/context-friend-pro-hybrid/
- https://github.com/TamerinTECH/context-friend-pro-hybrid/releases/latest

**Thumbnail** (3:2): [screenshots/devpost/thumbnail.png](screenshots/devpost/thumbnail.png)

**Image gallery** (3:2, 1500 × 1000, in [screenshots/devpost/](screenshots/devpost/), in this order):
`01-hero.png`, `02-after-the-bell.png`, `03-during-class.png`, `04-lesson-summary.png`, `05-teacher-review.png`,
`06-share-with-class.png`, `07-cloud-review.png`, `08-offline.png`, `09-privacy-log.png`, `10-architecture.png`.
Every phone screen is a real screenshot of the release build on the Pixel 11 Pro. The illustrations in
`02-after-the-bell.png` and the thumbnail ([screenshots/devpost/art/](screenshots/devpost/art/)) are the ones
of the video; they were generated with an image model, and the gallery image says so. The gallery uses the
video's fonts and colours.

| # | Caption on Devpost |
|---|---|
| 1 | Classroom memory in your pocket: a lesson summary with sources, written on the phone by Gemini Nano. |
| 2 | The idea: the phone records in class, Gemini Nano writes a summary the teacher checks, and pupils catch up at home. |
| 3 | During class: one question, a consent check, record. Simple mode shows only the recommended choices. |
| 4 | When the lesson ends: Gemini Nano writes the summary with ONLY_ON_DEVICE; every point links to the transcript. |
| 5 | Before sharing: the teacher opens the sources, edits the summary and marks it as reviewed. |
| 6 | After class: the reviewed summary goes out by messenger or e-mail, or as an end-to-end encrypted link. |
| 7 | Cloud only when asked: names are replaced on the phone and the exact outgoing text is shown first. |
| 8 | Airplane mode on, Wi-Fi off: Gemini Nano writes the notes again on the phone. |
| 9 | The privacy log shows where every AI step ran, never what was said. |
| 10 | Architecture: Firebase AI Logic hybrid inference as a privacy boundary. |

**Built with (Devpost tags, 23 of 25):** kotlin, jetpack-compose, android, firebase, firebase-ai-logic,
gemini-nano, gemini, vertex-ai, aicore, firebase-app-check, play-integrity-api, firebase-authentication,
cloud-firestore, firebase-remote-config, whisper.cpp, sherpa-onnx, llama.cpp, gemma, c++, cmake, libsodium,
github-actions, github

---

## Additional info (for judges and organisers)

**Submitter type:** Individual · **Country of residence:** Germany · **Organization name:** TamerinTECH GmbH

**What date did you start this project? (MM-DD-YY):** 10-27-26

**Is your project new, or did it exist before Nov 11, 2026:** Existing. This project did exist before Nov 11, 2026

**If it existed before, explain what already existed and what you built or changed during the submission period:**

<!-- begin:existing -->
The broader ContextFriend school product began in August 2026. This submission is a separate native phone implementation. No code from the earlier school product is included in this repository.

An unpublished native prototype was developed between October 27 and November 6, 2026. It provided encrypted local recording and storage, whisper.cpp transcription, sherpa-onnx speaker processing, Gemma notes through llama.cpp, transcript source references, review and approval, and direct phone-to-phone sharing. It had no Firebase integration, Gemini Nano or cloud inference.

That prototype is preserved as the disclosed repository baseline. Its scope and import exclusions are documented in docs/PRE_EXISTING.md.

During the hackathon submission period, we added:

- Firebase AI Logic integration for Gemini Nano on-device and Gemini in the cloud.
- Explicit local-only routing and a separately approved cloud path.
- Local replacement of configured names and recognized identifiers, “Review what you send,” per-request approval and local restoration of mapped names.
- Execution labels based on inferenceSource and a privacy activity log.
- Firebase App Check, anonymous Authentication and Remote Config.
- Client-encrypted Firestore sharing with access expiry.
- Background processing improvements, resumable jobs and progress reporting.
- A redesigned localized interface, first-launch onboarding, local AI setup guidance and school-focused summary templates.
- New automated privacy, routing and notes-pipeline tests, with continuous integration.

CHANGELOG.md and the commit history document the work completed during the submission period.
<!-- end:existing -->

**Which platform(s) did you use to build your project:** Android

**Explain how your project meets the main technology requirement:**

<!-- begin:requirement -->
ContextFriend Pro implements Android hybrid inference through Firebase AI Logic, using both on-device Gemini Nano and cloud Gemini in its notes workflow.

On-device path:
The Android app uses firebase-ai and firebase-ai-ondevice to generate notes with InferenceMode.ONLY_ON_DEVICE. The Gemini Nano 4 path uses OnDeviceModelOption.PREVIEW on supported devices and is documented in our Pixel 11 Pro test report. Hybrid.kt constructs the model and calls generateContent at runtime.

Cloud path:
A separate Firebase AI Logic model uses InferenceMode.ONLY_IN_CLOUD through the Vertex AI backend, configured for the EU location. Before this call, the application replaces configured names and recognized identifiers locally, displays the prepared outgoing request and requires the user’s approval for that request. Mapped names are restored locally in the result.

Execution visibility:
The application checks response.inferenceSource against the requested mode and uses the reported source in the result label and privacy activity log. Automatic routing does not send meeting content to the cloud.

Supporting Firebase products:
- App Check, with Play Integrity in release builds.
- Anonymous Authentication, without a user registration flow.
- Remote Config for model options and a cloud-disable control.
- Cloud Firestore for client-encrypted shared notes and access metadata, with expiry enforced by security rules.

Local whisper.cpp and sherpa-onnx engines prepare the transcript before generative inference. A separate optional Gemma engine provides an additional local compatibility path; it is clearly identified in the interface.

Implementation: android/app/src/main/java/tech/tamerin/contextfriendpro/Hybrid.kt, Policy.kt, CloudDraft.kt, Redaction.kt and CloudShare.kt.

Repository: https://github.com/TamerinTECH/context-friend-pro-hybrid
<!-- end:requirement -->

**URL to a working demo, hosted application or test build:** https://tamerintech.github.io/context-friend-pro-hybrid/

**Testing instructions:**

<!-- begin:testing -->
No registration or credentials are required. The test build is free. Please use fictional test speech, not a real school conversation.

Recommended setup:
Use a Gemini Nano 4-supported Android phone. Our documented device test used a Pixel 11 Pro. Android 12+ is the application’s installation requirement; Gemini Nano availability depends on the device and AICore configuration.

1. Install the app.
Open https://tamerintech.github.io/context-friend-pro-hybrid/ and select “Download for Android.” The signed APK is also available at https://github.com/TamerinTECH/context-friend-pro-hybrid/releases/latest.

2. Download the local audio models.
Complete the welcome screens and select “Get this phone ready” on Wi-Fi. Speech recognition and speaker separation require approximately 120 MB of model downloads.

3. Prepare Gemini Nano 4.
Update Android AICore. Enable Android Developer options, then open Settings → System → Developer options → AICore Settings → Enable AICore Developer Preview. Accept the preview terms and allow the model download to finish. Return to ContextFriend Pro → Settings → On-device AI and refresh its status.

If the notes step reports “Gemini Nano is not ready on this phone yet”, open AICore Settings once, wait about a minute, select Refresh under Settings → On-device AI, then select Retry processing on the meeting. The in-app Local AI guide lists the same steps.

Official setup guide:
https://developers.google.com/ml-kit/genai/aicore-dev-preview

4. Create local notes.
Select New recording. Under “What are you recording?”, choose Lesson (as in the demo video) or Parent–teacher. Tick “Everyone knows this conversation will be recorded” and select Start recording. Speak or play two to three minutes of English: a short explanation of a topic for Lesson, or a conversation for Parent–teacher. Select Finish recording. The notes start automatically; keep the app in the foreground for Gemini Nano generation.

The app opens in Simple mode and treats the app language (English by default) as the spoken language. Advanced mode in Settings adds further summary styles and a spoken-language option.

Fictional scripts to read aloud:
Lesson: https://github.com/TamerinTECH/context-friend-pro-hybrid/blob/main/docs/demo/lesson-water-cycle.md
Parent–teacher meeting:
https://github.com/TamerinTECH/context-friend-pro-hybrid/blob/main/docs/demo/parent-teacher-conference.md

5. Inspect the result.
Check the “Created on this phone · Gemini Nano” label. Open a generated point’s source reference and compare it with the transcript. Review or edit the notes.

6. Test the optional cloud path.
Restore internet access if necessary. Under Settings → Cloud assistance → Names to protect, add the names used in your fictional recording.

Open the meeting and select “Improve with Gemini (optional).” Inspect “Review what you send,” check the replacements and protect additional words if needed. Select “Send once to Gemini.”

Check the returned notes, restored names and cloud-assisted label. The previous notes remain available. Release-build cloud requests require a device accepted by Play Integrity; emulator or modified-device access is not guaranteed.

7. Verify offline behavior.
After model setup, enable airplane mode, open the meeting and select ⋮ → Create notes again. Keep the app open for the Nano stage. Review the execution label and Privacy activity.

Compatibility option:
Phones without supported Gemini Nano can use the optional local ContextFriend engine when sufficient memory is available. This requires an additional download of approximately 3.35 GB. Its output is labeled separately from Gemini Nano.

Further instructions and current test status:
https://github.com/TamerinTECH/context-friend-pro-hybrid/blob/main/docs/TESTING.md
<!-- end:testing -->

**URL to your open-source license:** https://github.com/TamerinTECH/context-friend-pro-hybrid/blob/main/LICENSE

---

## About the project (the story on the public page)

<!-- begin:story -->
## Inspiration

The lesson ends. The board is erased. Everyone goes home.

Later, a student opens their homework and cannot remember how the teacher explained the difficult part. Another student was absent. Someone else understood the example in class but needs to go through it again.

The worksheet is still there. Much of the spoken explanation is harder to recover.

That is why we started ContextFriend: to preserve useful knowledge from what actually happened in a classroom, including the teacher’s explanations, examples and the ideas discussed.

For #BuildHybridAI, we brought this idea to a native phone application. We extended an unpublished local prototype into ContextFriend Pro, using Firebase AI Logic to combine on-device Gemini Nano with optional cloud Gemini.

Our goal is simple: **help a lesson remain useful after the bell, with teachers in control of what is kept, checked and shared.**

The same approach also helps with school meetings, parent-teacher conversations and other discussions where an accurate record matters.

## What it does

### During class: capture the spoken lesson

The teacher selects the Lesson format and starts a recording. The app stores it in an encrypted local vault and processes speech on the phone.

Local speech recognition produces the transcript, and speaker processing separates speaking turns. On supported devices, Gemini Nano generates the summary through Firebase AI Logic.

The mobile workflow does not require a dedicated classroom box or school AI server.

### When the lesson ends: turn the conversation into a useful learning record

The Lesson template asks the AI to organize:

- The topics covered.
- Key ideas and definitions as the teacher explained them.
- Examples worked through during the lesson.
- Homework and other tasks.
- Deadlines, when they were actually stated.

The summary is written for pupils, including those who missed the lesson. It is a draft for teacher review, with references back to the transcript.

### Before sharing: let the teacher check it

The teacher can open a generated point’s source reference, inspect the relevant transcript, edit the summary and mark it as reviewed.

This matters because a fluent summary can still lose a qualification or misunderstand an explanation. Source references make checking easier.

The lesson template asks the model to omit pupil names. The teacher reviews the result before sharing it with the class.

### After class: make the summary available to students

The teacher can share the reviewed summary through the phone’s sharing tools, such as an existing messenger or email application.

An encrypted sharing option is also implemented. The summary is encrypted on the phone before upload, and the recipient opens the share code in the receiving app.

Students can use the shared summary to catch up on a missed lesson, revisit an example or check the homework instructions. The teacher can also keep the lesson record for later reference.

### Beyond lessons: keep track of important school conversations

The app also supports meeting formats, including parent-teacher conversations and staff discussions.

Here the output focuses on what was discussed, what was agreed and which follow-up actions were stated. The same local processing, source references and review workflow apply.

### Optional cloud assistance: a visible choice

A teacher can ask cloud Gemini for a second pass on the notes.

Before the request, the app replaces configured names and recognized identifiers locally. “Review what you send” shows the prepared outgoing text and lets the teacher protect additional words.

The cloud request runs only after approval for that individual request. Mapped names are restored on the phone when the result returns, and the previous notes remain available.

The application does not automatically send a lesson to the cloud because a local model is unavailable.

## How we built it

ContextFriend Pro is built with Kotlin and Jetpack Compose, with English, German and Hebrew interfaces.

**Firebase AI Logic provides both Gemini inference paths:**

- `ONLY_ON_DEVICE` for local Gemini Nano generation.
- `ONLY_IN_CLOUD` for the separately approved cloud request.

The application checks the response’s `inferenceSource` and shows where the result was generated. A privacy activity log records processing metadata without including the lesson transcript in that log.

Local whisper.cpp and sherpa-onnx engines handle speech recognition and speaker processing before generative inference. An optional downloadable Gemma engine provides another local path on devices with sufficient memory, including a preferred alternative for German and Hebrew when available.

Long transcripts are divided into manageable batches. Partial notes retain their source identifiers and are merged in further rounds, so the teacher can still trace generated points back to the original conversation.

Supporting Firebase services include App Check, anonymous Authentication, Remote Config and Firestore for encrypted shared-note content and access metadata.

## Challenges we ran into

**Preserving the useful detail.** A lesson summary needs to retain the explanation and worked example that help a pupil understand. We added a dedicated lesson template instead of relying on a general meeting format.

**Handling model readiness.** AICore could report a model as available while requests still failed. We added clearer status messages, setup guidance and local fallback handling.

**Working around foreground restrictions.** Speech and speaker processing can continue while the screen is off. Gemini Nano generation waits when the app is in the background and resumes when the teacher returns.

**Keeping references through longer conversations.** Splitting and merging notes requires preserving the connection to the original transcript.

**Making privacy controls understandable.** Automatic replacement can miss an identifying detail. Showing the outgoing text and asking for approval are therefore part of the main workflow.

## Accomplishments we are proud of

We built a native lesson and meeting workflow that combines local audio processing, Firebase AI Logic, transcript references, teacher review and sharing.

Our documented Pixel 11 Pro test produced structured notes with source references using Gemini Nano 4. Automated tests cover routing, the cloud approval gate, identifier replacement and restoration, source handling and other application behavior.

The implementation and test records are public, with completed device checks distinguished from remaining validation work.

## What we learned

The value of classroom AI depends on preserving context: the explanation, example or connection that made the topic understandable.

A useful summary must be easy for the teacher to inspect and useful for the student to read afterwards.

We also learned that hybrid inference needs a clear interaction design. People should understand what their phone can do locally, when setup is needed, and what they are approving when they request cloud assistance.

## What’s next

We want to evaluate lesson summaries with teachers and students, especially for German and Hebrew and in realistic classroom audio conditions.

The next questions are practical: does the summary preserve the useful explanation, can an absent pupil follow it, and how much correction does the teacher need to make?

Our wider ContextFriend direction includes persistent classroom knowledge and questions grounded in earlier lessons. This mobile edition currently focuses on capturing, summarizing, reviewing and sharing individual lessons and conversations.

We also plan to bring the hybrid workflow to iOS through Firebase AI Logic and Apple Foundation Models.

## Built during the hackathon

The original ContextFriend school project provided the product vision and domain knowledge.

An unpublished native prototype provided local recording, speech processing, Gemma notes, encrypted storage, review and direct device sharing.

During the submission period, we added Firebase AI Logic integration, explicit local/cloud routing, reviewed cloud requests, local identifier replacement and restoration, execution labels, privacy activity, supporting Firebase services, encrypted Firestore sharing, background processing improvements, redesigned screens and onboarding, school-focused summary formats, and new automated privacy and policy tests.

The baseline and subsequent work are documented in [PRE_EXISTING.md](https://github.com/TamerinTECH/context-friend-pro-hybrid/blob/main/docs/PRE_EXISTING.md) and [CHANGELOG.md](https://github.com/TamerinTECH/context-friend-pro-hybrid/blob/main/CHANGELOG.md).

## Try it

- [Install guide](https://tamerintech.github.io/context-friend-pro-hybrid/)
- [Android APK](https://github.com/TamerinTECH/context-friend-pro-hybrid/releases/latest)
- [Source code and test records](https://github.com/TamerinTECH/context-friend-pro-hybrid)

Free to test. No registration required. Please use fictional demonstration content.
<!-- end:story -->
