# Google Play release

For Ron, **Monday 30 November 2026**, for app version **1.0.1 (build 13)**. Ron does every step in Play Console;
this page has the texts and the answers to paste. A new app's first review usually takes several days. When
the app is live on Google Play, add the link to the landing page and the README.

Decision (Ron, 30 Nov): a **test track first, then Production**.

## What changed against build 12

Build 12 had no privacy policy inside the app, which Google Play asks for. **Send build 13 instead.**

| | Build 12 | Build 13 |
|---|---|---|
| Privacy policy inside the app | none | **Settings → Privacy → Privacy policy**, and a link on the last getting-started step |
| Anonymous usage statistics | none | **new**: a "Help us improve" box on the last getting-started step (ticked), a switch under Settings → Privacy |
| Data safety form | text for an optional cloud request, device IDs | **must be updated** (below): app interactions and analytics are added |
| Store texts | "meeting notes", "no tracking" | classroom memory; "no tracking" is gone |

## What is ready

| What | Where |
|---|---|
| App bundle **1.0.1 (13)**, signed with the upload key, targetSdk 36, native libraries 16 KB aligned | `ContextFriendPro-1.0.1-build13.aab` in the local handover folder (`play\`), checksum in `SHA256SUMS-build13.txt` |
| App icon 512 × 512 | [brand/png/play-icon-512.png](brand/png/play-icon-512.png) |
| Feature graphic 1024 × 500 | [brand/png/play-feature-graphic-1024x500.png](brand/png/play-feature-graphic-1024x500.png) |
| Seven phone screenshots, 1080 × 1920 (Google Play refuses the Pixel's raw 1280 × 2856: longer side at most twice the shorter) | [screenshots/play/](screenshots/play/) |
| Privacy policy (describes the usage statistics) | https://tamerintech.github.io/context-friend-pro-hybrid/privacy.html |
| Website | https://tamerintech.github.io/context-friend-pro-hybrid/ |

The Play Console app **ContextFriend Pro** (`com.tamerintech.contextfriendpro`) already exists; it was
created for Play Integrity.

## Sending build 13

Which of the three applies depends on what happened to build 12.

**A. Build 12 was never uploaded.** Follow "Order of the steps" below with the build 13 bundle.

**B. Build 12 is in a draft release** (uploaded, not yet rolled out or sent):

1. Test and release → the track (Internal testing, Closed testing or Production) → **Edit release**.
2. Under App bundles, remove build 12 (the ⋮ menu or the bin next to "12 (1.0.0)") and **upload**
   `ContextFriendPro-1.0.1-build13.aab`.
3. Release name "1.0.1 (13)", release notes from below → **Next** → **Save**.

**C. Build 12 was rolled out to a test track or sent for review:**

1. The same track → **Create new release** → upload `ContextFriendPro-1.0.1-build13.aab`. Play Console shows
   build 12 under "Not included" (it is replaced); that is what we want.
2. Release name "1.0.1 (13)", release notes from below → **Next** → **Save**.
3. Policy → **App content** → Data safety → update the form (below) → **Save**.
4. Store listing: paste the new texts and replace the screenshots (below) → **Save**.
5. **Publishing overview** → **Send changes for review**. A build 12 submission that is still in review is
   replaced by the new one; if Play Console offers "Remove changes" for the old submission, use it first.

In all three cases: a version code can be used once, so build 13 can be uploaded once. If an upload has to be
repeated with a changed app, the agent makes build 14.

## Order of the steps (first release)

1. **Internal testing** (Test and release → Testing → Internal testing): create a release, upload the
   `.aab`, accept **Play App Signing** with a key that Google generates (the default), add yourself as a
   tester. Internal testing needs no review and is available within minutes.
2. **Right after the first upload:** Test and release → **App integrity** → App signing → copy the
   **SHA-256 of the app signing key certificate** → Firebase console → Project settings → Your apps →
   Android app → **Add fingerprint**. Without it, App Check refuses the copy from Google Play and cloud
   notes say "could not verify this copy of the app".
3. Install from the internal test link on the Pixel and check: the getting-started screens end with the
   "Help us improve" box and the privacy policy link; **Settings → Privacy → Privacy policy** opens the page;
   one cloud request (**Improve with Gemini**) works.
   The copy from Google Play has another signature than the APK from GitHub, so Android does not update one
   with the other: uninstall the GitHub copy first (this deletes its meetings and models on that phone).
4. Fill in **Store listing** and **App content** (texts and answers below).
5. **Production** → create a release from the same bundle → countries → send for review.
   If Play Console shows "You need to run a closed test first", the account is a personal account created
   after November 2023: run a **closed test with 12 testers for 14 days**, then apply for production.
   A company account goes to production directly.

## Store listing

**App name** (17 of 30 characters)

```
ContextFriend Pro
```

**Short description** (73 of 80 characters)

```
Classroom memory in your pocket: lesson summaries, written on your phone.
```

**Full description**

```
Keep learning after the bell. ContextFriend Pro turns a lesson or a school meeting into a summary you can check, right on your phone. It is made for teachers, where a conversation about children must not end up in a cloud chatbot.

RECORD THE LESSON
Tell the class that you are recording, tap New recording, choose Lesson and put the phone on the desk. Level bars and a "Sound heard" counter show that the phone is listening.

A SUMMARY ON THE PHONE
Speech to text, speaker separation and the summary run on the phone, in the background, with a percentage. Gemini Nano writes the summary on phones that have it. On other phones the ContextFriend engine (Gemma) writes it after a one-time download. Every point links to the place in the transcript where it was said. All of this works without the internet, even in airplane mode.

FOR THE CLASS
The lesson summary has the topics, the key ideas as explained, the examples and the homework. It is written for the pupils and names no pupil. Check it, then send it to your class: the pupil who was ill can catch up, and the one who did not dare to ask can read it again.

MEETINGS, TOO
Parent–teacher meetings, support plans and other conversations get notes with concerns, agreements and who does what.

THE CLOUD ONLY WHEN YOU ASK
If you want more polished notes, the phone first replaces names, e-mail addresses, phone numbers, dates and addresses with placeholders. You see the exact text that would be sent, and you decide. Gemini in the EU improves the notes, and the phone puts the real names back.

SHARE SAFELY
Mark the summary as reviewed, then share it as text, from phone to phone, or as an end-to-end encrypted link that expires after 7 days. The server only stores ciphertext.

PRIVATE BY DESIGN
• Recordings, transcripts and notes are stored encrypted on the phone
• No account and no ads
• A privacy log shows where every AI step ran (this phone or the cloud), never what was said
• Anonymous usage statistics (numbers only, never content) can be switched off at any time
• Simple mode with only the essentials, Advanced mode with every option
• English, German and Hebrew
• Open source (Apache-2.0)

GOOD TO KNOW
• Needs Android 12 or newer. The first setup downloads 120 MB of speech models on Wi-Fi.
• Gemini Nano writes English summaries on phones that support it, for example recent Pixel phones. For German and Hebrew, and on phones without Gemini Nano, the ContextFriend engine is a 3.35 GB download and needs 6 GB of memory.
• AI can make mistakes. Check a summary against its sources before you rely on it.
• Tell everyone before you record, and follow the rules that apply to you.

Made by TamerinTECH GmbH, Germany.
```

**Release notes** ("What's new")

```
First release: record a lesson or a school meeting and get a summary written on your phone, with sources. Simple and Advanced mode, improved notes through Gemini with names replaced first, encrypted links, a privacy log, and the privacy policy under Settings.
```

**Screenshots:** the seven files in [screenshots/play/](screenshots/play/), in the order of their numbers.

**Category:** Education. **Tags:** Education, Productivity. **Contact details:** the company e-mail address
you want to show in the store, and the website above.

## App content (Policy → App content)

| Question | Answer |
|---|---|
| Privacy policy | https://tamerintech.github.io/context-friend-pro-hybrid/privacy.html |
| Ads | No ads |
| App access | All functionality is available without special access (no login) |
| Target audience and content | **18 and over** only. The app is not designed for children and does not appeal to them |
| News app | No |
| Government app | No |
| Financial features | None |
| Health | No health features |
| Account creation | The app has no user accounts (an anonymous technical identifier only), so no account deletion link is needed |

**Where the privacy policy is inside the app** (if the review asks): Settings → Privacy → **Privacy policy**,
and the link "Privacy policy" on the last getting-started step, next to the usage statistics box.

**Content rating questionnaire:** category **Utility, Productivity, Communication or Other**. Violence,
sexual content, language, controlled substances, gambling: **No**. "Do users interact or exchange content?":
**Yes**, a user can send notes they wrote to a person they choose (QR code, Bluetooth or an encrypted
link); there is no public content, no chat and no user profiles. Shares location: **No**. Digital purchases:
**No**.

### Data safety

Google counts data as "collected" only when it leaves the phone. Recordings, transcripts, notes and voice
profiles stay on the phone, so they are not declared. End-to-end encrypted data that we cannot read (the
encrypted links) is not "collected" either. **The usage statistics of build 13 are collected data.**

| Question | Answer |
|---|---|
| Does the app collect or share any of the required user data types? | **Yes** |
| Is all of the user data encrypted in transit? | **Yes** |
| Do you provide a way for users to request that their data is deleted? | **Yes**: switching the usage statistics off in the app (Settings → Privacy) deletes the statistics of that installation. There is no account; meetings are deleted in the app and never reach our servers |

Data types to declare:

| Data type | Collected | Shared | Processed ephemerally | Required or optional | Purpose |
|---|---|---|---|---|---|
| **App activity → App interactions** (how often the app is opened, numbers of recordings, minutes and functions used) | Yes | No | No | **Optional** (the user can switch it off) | **Analytics** |
| **App activity → Other user-generated content** (the text of a meeting, with names replaced, when the user taps "Improve with Gemini") | Yes | No (Google processes it for us as a service provider) | **Yes** | **Optional** | App functionality |
| **App info and performance → Diagnostics** (how many attempts to write notes failed) | Yes | No | No | **Optional** | Analytics |
| **Device or other IDs** (Firebase installation ID, anonymous sign-in ID, App Check; the sign-in ID is also the key of the usage statistics) | Yes | No | No | Required | App functionality; Fraud prevention, security and compliance; **Analytics** |

Everything else: not collected. No location, no contacts, no advertising ID, no crash logs, no audio, no
messages, no files. The phone model and the Android and app versions that go with the statistics are not a
data type of the form.

### Foreground service declarations

Play Console asks for each foreground service type in the manifest, with a short video that shows the
function. Two cuts from the phone footage are in the local handover folder (`play\`): `fgs-microphone.mp4`
(start a recording, record, finish) and `fgs-processing.mp4` (the notes being made; the middle is sped up
seven times). Upload them to YouTube as **Unlisted** and paste the links, or use the public demo video.

| Type | What to choose and write |
|---|---|
| **Microphone** | Use case: audio recording. "The user taps New recording and Start recording to record a lesson or a meeting. Recording continues while the screen is off or another app is open, so that a lesson of an hour is not cut off. A notification with Pause and Finish is visible the whole time." |
| **Media processing** (Android 15 and newer) | "After a recording, the app turns the recorded audio into text and separates the speakers on the device. This takes several minutes for a long recording and continues when the user leaves the app. A notification shows the percentage. The user can cancel it." |
| **Data sync** (Android 12 to 14 only, where the media processing type does not exist) | Use case: other. The same text as for media processing, plus: "On Android 12 to 14 the same job runs with the data sync type because media processing is only available from Android 15." |

### Permissions the review may ask about

| Permission | Why |
|---|---|
| Microphone | Recording a lesson or a meeting after the user taps record |
| Camera | Scanning a QR code to receive notes from another phone |
| Nearby devices (Bluetooth) | Sending notes directly to a phone next to the user; declared with `neverForLocation` |
| Notifications | The recording notification and the progress of the notes |

None of them needs a permissions declaration form (no SMS, call log, background location or file access).

**Generative AI:** the app summarises the user's own recordings; it is not a chatbot and has no public
AI-generated content. If the review asks how to report a bad result: the user edits or deletes the notes
in the app, and the contact is the developer e-mail address in the store listing.

## After the app is live

1. Check the store page on the Pixel and install from it.
2. Tell the agent the link: it goes on the landing page next to the APK download and into the README.
3. The APK on GitHub stays release 1.0.0 (build 12) until the hackathon judging ends on 16 December: it is
   what was submitted and tested. After that the GitHub release follows the Play version.
