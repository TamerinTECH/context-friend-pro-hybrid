# Demo video script (under 3:00, English)

How the video was made, so every claim in it can be checked.

- **The app on screen is the real app**: release build 1.0.0 (12) on a Pixel 11 Pro, filmed with Android's
  screen recorder. Nothing is mocked. Parts marked "Fast-forward" are sped up. The left part of the status
  bar (clock and notification icons of other apps) is covered.
- **The conversation the phone records is real human speech**: the talk
  ["UC Berkeley psychologist explains child and AI learning | 101 in 101"](https://www.youtube.com/watch?v=UWcahE02L9k)
  by UC Berkeley, with Alison Gopnik, licensed under Creative Commons Attribution (CC BY). It was played from a
  loudspeaker next to the phone and recorded in the **Lesson** style. The talk's audio is not part of the
  video; the transcript and the notes on screen were made from it by the app. The credit is on screen and in
  the video description.
- **The narration is a synthetic voice.** Its text is below; the same text is the English subtitle file.

| # | Picture | Narration |
|---|---|---|
| 1 | Three title cards | A teacher has a dozen conversations a week that really matter. Every one of them is about a child. Writing them up takes evenings. AI could help, but these conversations must never end up in a cloud chatbot. |
| 2 | The app starts: splash scene, then the list of conversations | ContextFriend Pro turns a conversation into notes, right on the phone: with Gemini Nano through Firebase AI Logic. The cloud is used only when you ask. |
| 3 | Simple mode: **New recording** → **Lesson** → consent → **Start recording** | Simple mode keeps it to the essentials. Tap New recording, choose what you're recording, confirm that everyone knows, and start. |
| 4 | Recording screen with level bars and "Sound heard" | Here, the phone records a real talk about how children learn, shared by UC Berkeley under a Creative Commons licence. It shows that it hears the room. Nothing leaves the device. |
| 5 | **Creating your notes** with the percentage (fast-forward) → notes with the label **Created on this phone · Gemini Nano** → a source opens the transcript | When the meeting ends, the notes start by themselves. Our own engines turn speech into text and tell the speakers apart. Then Gemini Nano writes the notes, with the inference mode set to only on device. Every point links back to what was actually said. |
| 6 | Airplane mode on, Wi-Fi off → **Create notes again** → new notes | No signal? It still works, even in airplane mode. |
| 7 | **Improve with Gemini** → **Review what you send** with `[PERSON_1]` → **Send once to Gemini** → label **Cloud-assisted** | Want more polished notes? Before anything leaves the phone, names, e-mails, dates and addresses are replaced. You see exactly what would be sent, and you decide. Gemini in the EU improves the notes, and the phone puts the real names back. |
| 8 | **Mark as reviewed** → **Share summary** → encrypted link with QR code | Mark the notes as reviewed, then send the summary to the class, or share it as an end-to-end encrypted link. The server only ever stores ciphertext. |
| 9 | **Settings → Privacy activity**; Advanced mode on and off | A privacy log shows where every request ran, never what was said. And when you need more control, Advanced mode shows every option. |
| 10 | Architecture card | Under the hood, Firebase AI Logic hybrid inference is the privacy boundary: an inference mode per task, App Check with Play Integrity, Remote Config, and Firestore that only stores ciphertext. All in the EU. |
| 11 | End card | ContextFriend Pro. AI for every teacher, without trading away a child's privacy. |

The name of the talk's speaker is on the phone's list of names to protect, as a teacher would list the
names of a class; that is why it appears as `[PERSON_1]` in scene 7.
