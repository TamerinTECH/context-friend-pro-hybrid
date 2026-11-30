# Demo video script (2:05, English)

"ContextFriend Pro: Classroom Memory in Your Pocket". How the video was made, so every claim in it can be
checked. It replaces the first cut of 30 November, which told the story from the teacher's meetings.

- **The phone in the video is the real app**: release build 1.0.0 (12) on a Pixel 11 Pro, filmed with Android's
  screen recorder. Nothing is mocked. Parts marked "Fast-forward" are sped up. The left part of the status
  bar (clock and notification icons of other apps) is covered.
- **The lesson the phone records is real human speech**: the talk
  ["UC Berkeley psychologist explains child and AI learning | 101 in 101"](https://www.youtube.com/watch?v=UWcahE02L9k)
  by UC Berkeley, with Alison Gopnik, licensed under Creative Commons Attribution (CC BY). It was played from a
  loudspeaker next to the phone and recorded in the **Lesson** style. The talk's audio is not part of the
  video; the transcript and the notes on screen were made from it by the app and contain the app's own
  mistakes. The credit is on screen in scene 3 and in the video description.
- **The illustrations, the opening animation, the music and the narration voice were made with AI tools.**
  The illustrated classroom, teacher and pupils are invented; they show the idea, not a recording. The
  video description says so.
- The narration text is below; the captions in the picture and the subtitle file carry the same text.

| # | Start | Picture | Narration |
|---|---|---|---|
| 1 | 0:00 | Illustration: a lesson at the board, then the teacher wipes it. "What happens when the lesson ends?" | What happens when the lesson ends? The board is wiped. The class moves on. And the explanation that finally made sense is gone. The pupil who was ill today will only ever see a classmate's notes. |
| 2 | 0:14 | Illustration: the phone on the teacher's desk. On the phone: Simple mode's one question, **Lesson**, the consent check, **Start recording** | ContextFriend Pro is the classroom's memory, in the teacher's pocket. Put the phone on the desk, tap record, and simply teach. |
| 3 | 0:23 | Recording screen with level bars and "Sound heard"; the credit of the recorded talk | The phone listens, and shows that it hears the room. Here, it records a real talk about how children learn. The audio is stored encrypted, and nothing leaves the device. |
| 4 | 0:35 | **Creating your notes** (fast-forward) → summary with the label **Created on this phone · Gemini Nano** → a source opens the transcript → airplane mode, **Create notes again** | When the lesson ends, the notes start by themselves. Our own engines turn speech into text. Then Gemini Nano, through Firebase AI Logic, writes a summary for the class, right on the phone. Every point links back to the moment it was said. It even works in airplane mode. |
| 5 | 0:54 | Reviewed summary → **Share summary** → encrypted link with QR code. Illustration: a pupil at home | The teacher checks the summary, and shares it with the class: as a message, or as an encrypted link. The pupil who was ill can catch up. The one who didn't dare to ask can read it again. |
| 6 | 1:05 | **Improve with Gemini** → **Review what you send** with `[PERSON_1]` → **Send once to Gemini** → label **Cloud-assisted** | And when a teacher wants better notes, the cloud can help, but only when asked. Names are replaced on the phone first. The teacher sees exactly what would be sent, and decides. Gemini in the EU improves the notes, and the phone puts the real names back. |
| 7 | 1:22 | Illustration: a parent–teacher meeting. On the phone: the choice of what to record, then **Settings → Privacy activity** | The same phone remembers the conversations around the classroom, too: parent-teacher meetings and support plans. And a privacy log shows where every step ran, never what was said. |
| 8 | 1:34 | Diagram: on the phone (default), in the cloud (only when asked), consent in between; App Check, Remote Config, Firestore | Under the hood, Firebase AI Logic hybrid inference is the privacy boundary. Gemini Nano on the device. Gemini in the cloud, only with consent. App Check, Remote Config, and Firestore that stores only ciphertext. |
| 9 | 1:50 | Illustration: the class leaves, the teacher holds the phone. End card with the landing page address | The lesson ends. The learning continues. ContextFriend Pro. The classroom's memory, without trading away a child's privacy. |

The name of the talk's speaker is on the phone's list of names to protect, as a teacher would list the
names of a class; that is why it appears as `[PERSON_1]` in scene 6.

What the video does not show: receiving a shared summary on a second phone (not tested on a second phone,
see [TEST_REPORT.md](TEST_REPORT.md)), and German or Hebrew speech.
