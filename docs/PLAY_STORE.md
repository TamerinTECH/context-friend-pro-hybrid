# Google Play release

Prepared for Ron on **Monday 30 November 2026**. Ron does every step in Play Console; this page has the
texts and the answers to paste. A new app's first review usually takes several days, so the APK on GitHub
stays the download for the judges. When the app is live on Google Play, add the link to the landing page
and the README.

Decision (Ron, 30 Nov): a **test track first, then Production**.

## What is ready

| What | Where |
|---|---|
| App bundle, version 1.0.0 (12), signed with the upload key, targetSdk 36, native libraries 16 KB aligned | `ContextFriendPro-1.0.0-build12.aab` in the local handover folder (`play\`) |
| App icon 512 × 512 | [brand/png/play-icon-512.png](brand/png/play-icon-512.png) |
| Feature graphic 1024 × 500 | [brand/png/play-feature-graphic-1024x500.png](brand/png/play-feature-graphic-1024x500.png) |
| Phone screenshots, 1080 × 1920 (Google Play refuses the Pixel's raw 1280 × 2856: longer side at most twice the shorter) | [screenshots/play/](screenshots/play/) |
| Privacy policy | https://tamerintech.github.io/context-friend-pro-hybrid/privacy.html |
| Website | https://tamerintech.github.io/context-friend-pro-hybrid/ |

The Play Console app **ContextFriend Pro** (`com.tamerintech.contextfriendpro`) already exists; it was
created for Play Integrity.

## Order of the steps

1. **Internal testing** (Test and release → Testing → Internal testing): create a release, upload the
   `.aab`, accept **Play App Signing** with a key that Google generates (the default), add yourself as a
   tester. Internal testing needs no review and is available within minutes.
2. **Right after the first upload:** Test and release → **App integrity** → App signing → copy the
   **SHA-256 of the app signing key certificate** → Firebase console → Project settings → Your apps →
   Android app → **Add fingerprint**. Without it, App Check refuses the copy from Google Play and cloud
   notes say "could not verify this copy of the app".
3. Install from the internal test link on the Pixel and check one cloud request (**Improve with Gemini**).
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
Private meeting notes for teachers, written on your phone. Works offline.
```

**Full description**

```
ContextFriend Pro turns a conversation into notes you can check, right on your phone. It is made for teachers and for everyone who talks about children and families, where the conversation must not end up in a cloud chatbot.

RECORD
Tell everyone that you are recording, tap New recording and put the phone on the table. Level bars and a "Sound heard" counter show that the phone is listening.

NOTES ON THE PHONE
Speech to text, speaker separation and the notes run on the phone, in the background, with a percentage. Gemini Nano writes the notes on phones that have it. On other phones the ContextFriend engine (Gemma) writes them after a one-time download. Every point links to the place in the transcript where it was said. All of this works without the internet, even in airplane mode.

THE CLOUD ONLY WHEN YOU ASK
If you want more polished notes, the phone first replaces names, e-mail addresses, phone numbers, dates and addresses with placeholders. You see the exact text that would be sent, and you decide. Gemini in the EU improves the notes, and the phone puts the real names back.

FOR LESSONS TOO
Record a lesson and send your pupils a summary: topics, key ideas, examples and homework. The summary is written for the class and names no pupil.

SHARE SAFELY
Mark the notes as reviewed, then share them as text, from phone to phone, or as an end-to-end encrypted link that expires after 7 days. The server only stores ciphertext.

PRIVATE BY DESIGN
• Recordings, transcripts and notes are stored encrypted on the phone
• No account, no ads, no tracking
• A privacy log shows where every AI step ran (this phone or the cloud), never what was said
• Simple mode with only the essentials, Advanced mode with every option
• English, German and Hebrew
• Open source (Apache-2.0)

GOOD TO KNOW
• Needs Android 12 or newer. The first setup downloads 120 MB of speech models on Wi-Fi.
• Gemini Nano writes English notes on phones that support it, for example recent Pixel phones. For German and Hebrew, and on phones without Gemini Nano, the ContextFriend engine is a 3.35 GB download and needs 6 GB of memory.
• AI can make mistakes. Check the notes against their sources before you rely on them.
• Tell everyone before you record, and follow the rules that apply to you.

Made by TamerinTECH GmbH, Germany.
```

**Release notes** ("What's new")

```
First release: record a conversation and get notes written on your phone, with sources. Simple and Advanced mode, a Lesson summary for pupils, improved notes through Gemini with names replaced first, encrypted links and a privacy log.
```

**Category:** Productivity. **Tags:** Productivity, Education. **Contact details:** the company e-mail
address you want to show in the store, and the website above.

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

**Content rating questionnaire:** category **Utility, Productivity, Communication or Other**. Violence,
sexual content, language, controlled substances, gambling: **No**. "Do users interact or exchange content?":
**Yes**, a user can send notes they wrote to a person they choose (QR code, Bluetooth or an encrypted
link); there is no public content, no chat and no user profiles. Shares location: **No**. Digital purchases:
**No**.

### Data safety

Google counts data as "collected" only when it leaves the phone. Recordings, transcripts, notes and voice
profiles stay on the phone, so they are not declared. End-to-end encrypted data that we cannot read (the
encrypted links) is not "collected" either.

| Question | Answer |
|---|---|
| Does the app collect or share any of the required user data types? | **Yes** |
| Is all of the user data encrypted in transit? | **Yes** |
| Do you provide a way for users to request that their data is deleted? | **No** (there is no account; the user deletes meetings in the app, and nothing readable is stored on our servers) |

Data types to declare:

| Data type | Collected | Shared | Processed ephemerally | Required or optional | Purpose |
|---|---|---|---|---|---|
| **App activity → Other user-generated content** (the text of a meeting, with names replaced, when the user taps "Improve with Gemini") | Yes | No (Google processes it for us as a service provider) | **Yes** | **Optional** | App functionality |
| **Device or other IDs** (Firebase installation ID, anonymous sign-in ID, App Check) | Yes | No | No | Required | App functionality; Fraud prevention, security and compliance |

Everything else: not collected. No location, no contacts, no advertising ID, no analytics, no crash logs.

### Foreground service declarations

Play Console asks for each foreground service type in the manifest, with a short video that shows the
function. Two cuts from the phone footage are in the local handover folder (`play\`): `fgs-microphone.mp4`
(start a recording, record, finish) and `fgs-processing.mp4` (the notes being made; the middle is sped up
seven times). Upload them to YouTube as **Unlisted** and paste the links, or use the public demo video.

| Type | What to choose and write |
|---|---|
| **Microphone** | Use case: audio recording. "The user taps New recording and Start recording to record a conversation. Recording continues while the screen is off or another app is open, so that a meeting of an hour is not cut off. A notification with Pause and Finish is visible the whole time." |
| **Media processing** (Android 15 and newer) | "After a recording, the app turns the recorded audio into text and separates the speakers on the device. This takes several minutes for a long meeting and continues when the user leaves the app. A notification shows the percentage. The user can cancel it." |
| **Data sync** (Android 12 to 14 only, where the media processing type does not exist) | Use case: other. The same text as for media processing, plus: "On Android 12 to 14 the same job runs with the data sync type because media processing is only available from Android 15." |

### Permissions the review may ask about

| Permission | Why |
|---|---|
| Microphone | Recording a conversation after the user taps record |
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
3. Keep the APK on GitHub until the judging ends on 16 December.
