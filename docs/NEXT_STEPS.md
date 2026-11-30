# After the submission

Status: **Monday 30 November 2026, 11:40 Berlin time. The entry is submitted.** Devpost shows
"ContextFriend Pro: Classroom Memory in Your Pocket" as *Submitted*, five of five steps
([confirmation](devpost-submitted-2026-11-30.png)). The submission can still be edited until the deadline,
**today, 23:00 Berlin** (14:00 PT); commits pushed after that are not judged. Judging runs from 10 to
16 December.

Live:

- Devpost: https://devpost.com/software/contextfriend-pro-private-ai-meeting-notes-for-teachers
- Demo video: **https://youtu.be/Otd7ukxhbb8** (public, on the TamerinTECH GmbH channel)
- Landing page: **https://tamerintech.github.io/context-friend-pro-hybrid/**
- APK: **https://github.com/TamerinTECH/context-friend-pro-hybrid/releases/latest** (release 1.0.0, build 12,
  signed with the upload key; App Check accepts it on real phones through Play Integrity)
- Privacy policy: https://tamerintech.github.io/context-friend-pro-hybrid/privacy.html
- Repository: https://github.com/TamerinTECH/context-friend-pro-hybrid

## Done on submission day

- Release 1.0.0 published; phone run on a fresh install of that build ([TEST_REPORT.md](TEST_REPORT.md)).
- Demo video (2:05, "Classroom Memory in Your Pocket") on YouTube ([VIDEO_SCRIPT.md](VIDEO_SCRIPT.md) says how
  it was made); its link is on the landing page, in the README and on Devpost.
- Devpost: story, tags, three "Try it out" links, platform Android, the answers for the judges with the
  testing instructions, thumbnail, ten gallery images with captions, video. [DEVPOST.md](DEVPOST.md) is a copy
  of what was entered.
- README, landing page and gallery follow the same line: classroom memory, lessons first, meetings too.
  A fictional lesson to read aloud is in [demo/lesson-water-cycle.md](demo/lesson-water-cycle.md).
- Privacy policy page; Google Play guide ([PLAY_STORE.md](PLAY_STORE.md)); Play screenshots.
- History scanned for keys, tokens and machine paths on the last commit: clean.

## Left to do

| Who | What |
|---|---|
| **Ron** | **Google Play**, any time: the steps and texts are in [PLAY_STORE.md](PLAY_STORE.md). A first review takes days, so the APK stays the judges' download |
| **Ron** | Confirm that the €10 budget alert exists on the billing account |
| **Ron** | Delete the App Check **debug tokens** (Firebase console → App Check → Apps → Manage debug tokens). The release build does not use them |
| Agent or Ron | Remove the demo recording and the names to protect from the Pixel (the phone was not connected when the entry was submitted) |

Keep everything online until the judging ends on **16 December**: the release, the landing page, the video
and the Firebase project with billing.

## If a judge reports a problem

| Symptom | What to do |
|---|---|
| Notes: "Gemini Nano is not ready on this phone yet" | The in-app **Local AI guide**: update AICore, open AICore Settings once, wait a minute, **Refresh**, then **Retry** |
| Cloud: "could not verify this copy of the app" | Play Integrity refused that phone (an emulator or a modified phone always is). Everything on the phone works without it |
| "No sound yet" while people speak | Move the phone closer; check that no other app uses the microphone |
| The app was closed while notes were made | Open it again: the notes continue from where they stopped |

## After the submission: Google Play with version 1.0.1 (build 13)

Google Play asks for the privacy policy inside the app, which build 12 did not have. **Build 13** has it, and
adds optional anonymous usage statistics (a ticked box on the last getting-started step, a switch under
Settings → Privacy). It was checked on the emulator, not yet on the Pixel.

| Who | What |
|---|---|
| **Ron** | Play Console: replace build 12 with `ContextFriendPro-1.0.1-build13.aab` (handover folder, `play\`), update the Data safety form, paste the new listing texts and the seven screenshots: [PLAY_STORE.md](PLAY_STORE.md) |
| **Ron** | After the first upload: the Play app signing SHA-256 into the Firebase Android app |
| **Ron** | Read the privacy policy page once: it now has section 3.5 about the usage statistics |
| **Ron** | To see the numbers: `gcloud auth login` once, then `python tools/usage_report.py` (or the Firebase console → Firestore → `installs`) |
| Agent | Build 13 on the Pixel when it is on USB: one full recording with notes |
| Agent | When the app is live on Google Play: the link on the landing page and in the README |

The submitted state of the repository is the tag `buildhybridai-2026-submission`; the GitHub release stays
1.0.0 (build 12) until the judging ends on 16 December.
