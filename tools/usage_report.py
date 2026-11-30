"""Usage statistics report: reads the "installs" collection (Telemetry.kt) and prints the totals.

    gcloud auth login                       # once, with an account that may read the Firebase project
    python tools/usage_report.py            # totals, active installations, numbers per month
    python tools/usage_report.py --file export.json   # the same from a saved API answer (used by the self-test)

Apps cannot read this collection (firebase/firestore.rules); this script uses your own Google login.
It prints numbers only. There is nothing else in the collection.
"""
import collections, datetime, json, subprocess, sys, urllib.request

PROJECT = "contextfriend-pro-hybrid"
URL = f"https://firestore.googleapis.com/v1/projects/{PROJECT}/databases/(default)/documents/installs"


def value(v):
    """A Firestore REST value as a plain Python value."""
    if "integerValue" in v: return int(v["integerValue"])
    if "doubleValue" in v: return float(v["doubleValue"])
    if "stringValue" in v: return v["stringValue"]
    if "booleanValue" in v: return v["booleanValue"]
    if "timestampValue" in v: return datetime.datetime.fromisoformat(v["timestampValue"].replace("Z", "+00:00"))
    if "mapValue" in v: return {k: value(x) for k, x in v["mapValue"].get("fields", {}).items()}
    return None


def fetch():
    token = subprocess.run("gcloud auth print-access-token", shell=True, capture_output=True, text=True).stdout.strip()
    if not token:
        sys.exit("No Google login: run 'gcloud auth login' first.")
    docs, page = [], ""
    while True:
        req = urllib.request.Request(URL + "?pageSize=300" + (f"&pageToken={page}" if page else ""),
                                     headers={"Authorization": "Bearer " + token})
        with urllib.request.urlopen(req, timeout=60) as r:
            data = json.load(r)
        docs += data.get("documents", [])
        page = data.get("nextPageToken", "")
        if not page:
            return docs


def report(docs, now=None):
    now = now or datetime.datetime.now(datetime.timezone.utc)
    installs = [{k: value(v) for k, v in d.get("fields", {}).items()} for d in docs]
    total, months = collections.Counter(), collections.defaultdict(collections.Counter)
    devices, versions, active = collections.Counter(), collections.Counter(), collections.Counter()
    for i in installs:
        total.update(i.get("total") or {})
        for month, counters in (i.get("months") or {}).items():
            months[month].update(counters)
            months[month]["installations"] += 1
        devices[i.get("device", "?")] += 1
        versions[f"{i.get('appName', '?')} ({i.get('app', '?')})"] += 1
        seen = i.get("lastSeen")
        for days in (1, 7, 30):
            if seen and (now - seen).days < days:
                active[days] += 1
    lines = [f"Installations that share statistics: {len(installs)}",
             f"Active in the last day / 7 days / 30 days: {active[1]} / {active[7]} / {active[30]}",
             f"Recordings: {total['meetings']}   recorded: {total['recordedSec'] / 60:.0f} min   transcribed: {total['transcribedSec'] / 60:.0f} min",
             f"Notes by Gemini Nano / ContextFriend engine / cloud: {total['notesNano']} / {total['notesGemma']} / {total['notesCloud']}   failed: {total['notesFailed']}",
             f"Links created / opened: {total['linksCreated']} / {total['linksOpened']}   shared through another app: {total['sharedApp']}",
             f"App opened: {total['opens']} times on {total['days']} days in total",
             "Kinds of recording: " + ", ".join(f"{k[5:]} {v}" for k, v in sorted(total.items()) if k.startswith("kind_")),
             "Language spoken: " + ", ".join(f"{k[7:]} {v}" for k, v in sorted(total.items()) if k.startswith("speech_")),
             "", "Per month (installations with activity, recordings, recorded minutes, notes):"]
    for month in sorted(months):
        m = months[month]
        lines.append(f"  {month}: {m['installations']:4d} {m['meetings']:6d} {m['recordedSec'] / 60:8.0f} {m['notesNano'] + m['notesGemma'] + m['notesCloud']:6d}")
    lines += ["", "App versions: " + ", ".join(f"{k}: {v}" for k, v in versions.most_common()),
              "Phones: " + ", ".join(f"{k}: {v}" for k, v in devices.most_common(15))]
    return "\n".join(lines)


if __name__ == "__main__":
    sys.stdout.reconfigure(encoding="utf-8")
    if "--file" in sys.argv:
        print(report(json.load(open(sys.argv[sys.argv.index("--file") + 1], encoding="utf-8")).get("documents", [])))
    else:
        print(report(fetch()))
