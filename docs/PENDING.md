# Pending

Status: **Monday 30 November 2026, 11:40 Berlin time. The entry is submitted on Devpost.** What is live and what
is left is in **[NEXT_STEPS.md](NEXT_STEPS.md)**. The submission can be edited until **Monday 30 November, 23:00 Berlin**.
Judging 10–16 December; the app and the Firebase project stay available until
16 December. What is finished is in [DONE.md](DONE.md).

## Ron (only you can do these)

0. **Google Play: send build 13**, not build 12 ([PLAY_STORE.md](PLAY_STORE.md) says how to replace it), and
   update the **Data safety** form for the usage statistics. After the first upload, add the Play app signing
   SHA-256 to the Firebase Android app.

1. ~~Connect the Pixel 11 Pro~~ done 25 Nov; Gemini Nano answers since AICore's own chat was opened (26 Nov).
2. ~~App Check debug tokens~~ registered for the emulator and the Pixel (delete them after testing).
3. **`gcloud auth login`** again: Google asks for reauthentication, so the agent cannot read back the
   Firestore TTL state.
4. **Confirm the €10 budget alert** exists on the billing account.
5. ~~Judge access~~ done 28 Nov: Play Integrity (Play Console linked, release SHA-256 registered, App Check
   accepts APKs from outside Play on real phones).
6. **Logo:** confirm the vector redraw in [brand/](brand/README.md), or send the original SVG or AI file
   and I swap it in.
7. **Review the redesign screenshots** (`D:\work\TamerinTECH\screenshots\contextfriend-pro-redesign-2026-11-25\`).
8. ~~Devpost~~ **submitted 30 Nov**, with the video (https://youtu.be/Otd7ukxhbb8), texts, links, thumbnail and
   gallery (see [DEVPOST.md](DEVPOST.md); [confirmation](devpost-submitted-2026-11-30.png)).
9. **Google Play:** a test track, then production ([PLAY_STORE.md](PLAY_STORE.md)). After the first upload, add
   the Play app signing SHA-256 to the Firebase Android app.
10. **Delete the App Check debug tokens** in the Firebase console.

## Agent, on the Pixel

- ~~Gemini Nano notes with the label "Created on this phone · Gemini Nano"~~ done 26 Nov (`nano-v4-full`).
- ~~A real speech recording end to end (record → automatic notes in the background)~~ done 26 Nov; review →
  share still to run on the Pixel.
- ~~Gemini Nano in airplane mode~~ done 29 and 30 Nov. AICore quota and BUSY behaviour on a 30-minute
  recording: still open.
- Easy setup: one-tap "Get this phone ready" on first run, an always-visible "Local AI · ready" line,
  Gemini Nano without developer settings (stable model), Gemma as automatic fallback.
- ~~Cloud notes through `eu`: placeholders out, names back, label "Cloud-assisted"~~ done 29 and 30 Nov with
  the release build through Play Integrity.
- QR scan and encrypted link between the Pixel and the emulator; phone-to-phone transfer.
- Screenshots on the Pixel in English, German and Hebrew.
- Record the results in [TEST_REPORT.md](TEST_REPORT.md) and remove the "(phone check pending)" markers.

## Agent, release and submission

- ~~Signed release APK as a GitHub Release with checksums~~ release 1.0.0 (build 12) published 30 Nov.
- ~~Landing page~~ live on GitHub Pages 28 Nov.
- Read back the Firestore TTL as ACTIVE; decide App Check enforcement for Firestore.
- ~~Final scan of the history for keys, tokens and real names~~ done 30 Nov: clean. Run it once more on the
  last commit before the deadline.
- ~~Video link on the landing page, in the README and in DEVPOST.md~~ done 30 Nov.
- Measure speech to text again without the screen recorder (30 Nov: about 1.4 times real time with it running;
  26 Nov: 3 to 4 times without).

## Redesign items cut for the deadline

From the design review ([design/README.md](design/README.md)), deliberately left for after the submission:

- Dark theme (the tokens exist; the app is light only for now).
- Preview received notes before they are saved (today they are saved, then shown).
- Edit or remove single sentences on "Review what you send" (today: tap a word to replace it).
- The recording timer counts paused time (existing behaviour from the prototype).
- Revoke an encrypted link from the app (the code exists, there is no button yet).
- The full error-state matrix: low storage during recording, audio route changes, process death.
- Checks at 200 % font size and 320 dp width, a TalkBack pass, reduced motion.
- The share preview repeats the title in the first line of the text.

## Version 1.0.1 (build 13), still open

- Run build 13 on the Pixel: a full recording with notes, so that the counters for minutes and notes are used
  on a real phone; the new texts in German and Hebrew.
- Look at one `installs` document in the Firebase console and compare it with the list in the privacy policy.
- Run `python tools/usage_report.py` once after `gcloud auth login`: it prints installations, active
  installations, recordings, minutes and notes from the `installs` collection. It was checked with a sample in
  the stored format, not yet against the live database.
- The pre-ticked box is Ron's decision of 30 Nov. Under EU rules a pre-ticked box does not count as consent;
  the privacy policy therefore names legitimate interest. An unticked box is one line in `Welcome.kt`.

## Known limits

- Speech to text is very slow on the emulator (its CPU), so timings must come from the Pixel.
- Gemini Nano can be refused although AICore reports it available, until AICore has its feature
  configuration (on the Pixel: after AICore's own chat was opened). The app says "not ready yet" and
  offers Retry.
- Gemini Nano works only while the app is on screen: in the background the notes wait for the next launch.
- Gemini Nano is used for English only (validated languages); German and Hebrew use the ContextFriend
  engine (3.3 GB download).
- A sideloaded APK fails App Check for the cloud unless Play Integrity is set up (item 5).
