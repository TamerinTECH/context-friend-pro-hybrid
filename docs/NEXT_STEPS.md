# Next steps to the submission

Status: **Monday 30 November 2026, 10:20 Berlin time.** Deadline: **today, 23:00 Berlin** (14:00 PT).
Our target: submitted by **18:00**. Only the first three minutes of the video are judged, and commits pushed
after 23:00 are not judged.

Live now:

- Landing page: **https://tamerintech.github.io/context-friend-pro-hybrid/**
- APK: **https://github.com/TamerinTECH/context-friend-pro-hybrid/releases/latest** (release 1.0.0, build 12,
  signed with the upload key; App Check accepts it on real phones through Play Integrity)
- Privacy policy: https://tamerintech.github.io/context-friend-pro-hybrid/privacy.html
- Repository: https://github.com/TamerinTECH/context-friend-pro-hybrid

## Done today

- Release 1.0.0 published; phone run on a fresh install of that build ([TEST_REPORT.md](TEST_REPORT.md)).
- Demo video cut (2:05, "Classroom Memory in Your Pocket") with captions in the picture, a subtitle file and
  the YouTube title and description ([VIDEO_SCRIPT.md](VIDEO_SCRIPT.md) says how it was made).
- Devpost gallery images, Google Play screenshots, Pixel screenshots on the landing page and in the README.
- Privacy policy page; Google Play guide ([PLAY_STORE.md](PLAY_STORE.md)).
- History scanned for keys, tokens and machine paths: clean.
- **Devpost draft filled in** under the name "ContextFriend Pro: Classroom Memory in Your Pocket": story,
  tags, the three "Try it out" links, platform Android, the answers for the judges with the testing
  instructions, the thumbnail and ten gallery images with captions. [DEVPOST.md](DEVPOST.md) is a copy of
  what is in the form. Missing there: the video link, the terms checkbox and Submit.
- README, landing page and gallery follow the same line: classroom memory, lessons first, meetings too.
  A fictional lesson to read aloud is in [demo/lesson-water-cycle.md](demo/lesson-water-cycle.md).

## Left to do

| Who | What |
|---|---|
| **Ron** | Watch the video. Changes go back to the agent; the cut is rebuilt in about two minutes |
| **Ron** | Upload the video to **YouTube** as **Public**, not made for kids, with the `.srt` as English subtitles; send the link |
| Agent | Put the link on the landing page (`VIDEO_URL` in `site/index.html`), in the README and in [DEVPOST.md](DEVPOST.md); push |
| **Ron** | **Devpost** (by 18:00): the draft is complete except for the video. Add the YouTube link under Project details, read the preview once, tick the terms checkbox, **Submit**, and save a screenshot of the confirmation in `docs/` |
| **Ron** | **Google Play**, any time: the steps and texts are in [PLAY_STORE.md](PLAY_STORE.md). A first review takes days, so the APK stays the judges' download |
| **Ron** | Confirm that the €10 budget alert exists on the billing account |
| **Ron** | Delete the App Check **debug tokens** (Firebase console → App Check → Apps → Manage debug tokens). The release build does not use them |
| Agent | After the submission: remove the demo recording and the names to protect from the Pixel |

Keep everything online until the judging ends on **16 December**: the release, the landing page and the
Firebase project with billing.

## If a judge reports a problem

| Symptom | What to do |
|---|---|
| Notes: "Gemini Nano is not ready on this phone yet" | The in-app **Local AI guide**: update AICore, open AICore Settings once, wait a minute, **Refresh**, then **Retry** |
| Cloud: "could not verify this copy of the app" | Play Integrity refused that phone (an emulator or a modified phone always is). Everything on the phone works without it |
| "No sound yet" while people speak | Move the phone closer; check that no other app uses the microphone |
| The app was closed while notes were made | Open it again: the notes continue from where they stopped |
