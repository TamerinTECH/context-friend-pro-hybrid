package tech.tamerin.contextfriendpro

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeoutOrNull
import java.time.Instant
import java.time.ZoneOffset

const val PRIVACY_POLICY_URL = "https://tamerintech.github.io/context-friend-pro-hybrid/privacy.html"

/**
 * Optional usage statistics, so that we can see how the app is used: how many installations, recordings, minutes and
 * which functions. The user chooses on the first-launch screen (ticked by default) and can change it under
 * Settings -> Privacy at any time.
 *
 * What is sent: counters and durations, the app version, the Android version, the phone model, the app language,
 * Simple or Advanced mode and the Gemini Nano state. **Never** audio, transcript, notes, titles, names or anything
 * a user typed or said: every counter name comes from the fixed list below, and every value is a number.
 *
 * Where it goes: one document per installation in Firestore (EU), collection "installs", keyed by the random id of
 * the anonymous Firebase sign-in. Clients cannot read the collection. Turning the statistics off deletes the
 * document of this installation and everything not yet sent.
 */
object Telemetry {
    const val COLLECTION = "installs"
    const val VERSION = 1
    /** Statistics of an installation that is no longer used are deleted after about two years. */
    const val KEEP_DAYS = 730L

    /** Every counter the app can send. Anything else is dropped before it is stored. */
    val COUNTERS = setOf(
        "opens", "days",                                         // the app came to the screen; days with at least one use
        "meetings", "recordedSec", "transcribedSec",             // recordings, their length, speech turned into text
        "notesNano", "notesGemma", "notesCloud",                 // who wrote the notes
        "notesFailed", "cloudFailed",
        "linksCreated", "linksOpened", "sharedApp",              // sharing
        "kind_lesson", "kind_parent_teacher", "kind_support_plan", "kind_counselling", "kind_staff", "kind_general", "kind_other",
        "speech_en", "speech_de", "speech_he", "speech_other")

    /** The counter for a summary style. Unknown styles count as "other", so a style name can never carry free text. */
    fun kindCounter(template: String): String = "kind_" + template.replace('-', '_').let { if ("kind_$it" in COUNTERS) it else "other" }

    fun speechCounter(language: String): String = if ("speech_$language" in COUNTERS) "speech_$language" else "speech_other"

    /** Calendar month in UTC, for example "2026-11". */
    fun month(at: Long): String = Instant.ofEpochMilli(at).atZone(ZoneOffset.UTC).let { "%04d-%02d".format(it.year, it.monthValue) }

    fun day(at: Long): String = Instant.ofEpochMilli(at).atZone(ZoneOffset.UTC).toLocalDate().toString()

    /** Adds to the pending counters. Keys are "month|counter". Unknown counters and values below 1 are ignored. */
    fun add(pending: Map<String, Long>, at: Long, counts: Map<String, Long>): Map<String, Long> {
        val out = pending.toMutableMap()
        counts.forEach { (name, by) -> if (name in COUNTERS && by > 0) out["${month(at)}|$name"] = (out["${month(at)}|$name"] ?: 0) + by }
        return out
    }

    /** What is left to send after [sent] was accepted by the server. */
    fun subtract(pending: Map<String, Long>, sent: Map<String, Long>): Map<String, Long> =
        pending.mapValues { (key, value) -> value - (sent[key] ?: 0) }.filterValues { it > 0 }

    /** The increments of one upload: totals and the same numbers per month. Pure, so the shape is unit-tested. */
    fun increments(pending: Map<String, Long>): Pair<Map<String, Long>, Map<String, Map<String, Long>>> {
        val total = mutableMapOf<String, Long>()
        val months = mutableMapOf<String, MutableMap<String, Long>>()
        pending.forEach { (key, value) ->
            val (month, name) = key.split('|').let { it[0] to it.getOrElse(1) { "" } }
            if (name in COUNTERS && value > 0 && month.matches(Regex("\\d{4}-\\d{2}"))) {
                total[name] = (total[name] ?: 0) + value
                months.getOrPut(month) { mutableMapOf() }[name] = value
            }
        }
        return total to months
    }

    // ---------------------------------------------------------------- state on the phone (numbers only)

    private const val FILE = "usage-stats"
    private val lock = Mutex()
    @Volatile private var lastFlush = 0L

    private fun prefs(context: Context) = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    /** null until the user has seen the choice on the first-launch screen. */
    fun choice(context: Context): Boolean? = prefs(context).let { if (it.contains("enabled")) it.getBoolean("enabled", false) else null }

    fun enabled(context: Context): Boolean = choice(context) == true

    @Synchronized private fun pending(context: Context): Map<String, Long> =
        prefs(context).all.filterKeys { it.startsWith("p:") }.mapNotNull { (k, v) -> (v as? Long)?.let { k.removePrefix("p:") to it } }.toMap()

    @Synchronized private fun store(context: Context, pending: Map<String, Long>) {
        val p = prefs(context)
        p.edit().apply {
            p.all.keys.filter { it.startsWith("p:") }.forEach { remove(it) }
            pending.forEach { (k, v) -> putLong("p:$k", v) }
        }.apply()
    }

    /** Counts something. Does nothing unless the user agreed. Safe from any thread. */
    @Synchronized fun count(context: Context, counts: Map<String, Long>) {
        if (!enabled(context)) return
        store(context, add(pending(context), System.currentTimeMillis(), counts))
    }

    fun count(context: Context, name: String, by: Long = 1) = count(context, mapOf(name to by))

    /** The app came to the screen: one open, and one active day when it is the first of that day. */
    fun opened(app: ProApp) {
        if (choice(app) == false && prefs(app).getBoolean("deleteLater", false)) { setEnabled(app, false); return }
        if (!enabled(app)) return
        val today = day(System.currentTimeMillis())
        val p = prefs(app)
        val counts = mutableMapOf("opens" to 1L)
        if (p.getString("lastDay", null) != today) { counts["days"] = 1L; p.edit().putString("lastDay", today).apply() }
        count(app, counts)
        flushSoon(app)
    }

    /** Saves the user's choice. Off deletes this installation's statistics on the server and on the phone. */
    fun setEnabled(app: ProApp, on: Boolean) {
        val before = choice(app)
        prefs(app).edit().putBoolean("enabled", on).apply()
        if (on) { if (before != true) { opened(app); flushSoon(app, force = true) } }
        // Declined at the first start: there is nothing on the server, so nothing is contacted.
        else if (before == null) prefs(app).edit().putBoolean("deleteLater", false).apply()
        else app.scope.launch(Dispatchers.IO) {
            lock.withLock {
                store(app, emptyMap())
                prefs(app).edit().remove("created").remove("lastDay").apply()
                runCatching {
                    val firebase = Hybrid.firebaseApp() ?: return@runCatching
                    val uid = FirebaseAuth.getInstance(firebase).currentUser?.uid ?: return@runCatching
                    // A transaction, like the upload: it reaches the server now or fails, and is not queued for later.
                    val db = FirebaseFirestore.getInstance(firebase)
                    val deleted = online(app) && withTimeoutOrNull(15_000) {
                        db.runTransaction<Boolean> { tx -> tx.delete(db.collection(COLLECTION).document(uid)); true }.await() } == true
                    android.util.Log.i("Telemetry", if (deleted) "usage statistics deleted" else "usage statistics not deleted (offline)")
                    prefs(app).edit().putBoolean("deleteLater", !deleted).apply()
                }
            }
        }
    }

    private fun online(context: Context): Boolean = runCatching {
        val cm = context.getSystemService(ConnectivityManager::class.java)
        cm.getNetworkCapabilities(cm.activeNetwork)?.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED) == true
    }.getOrDefault(false)

    /** Uploads in the background; at most every ten minutes unless [force]. */
    fun flushSoon(app: ProApp, force: Boolean = false) {
        if (!enabled(app)) return
        if (!force && System.currentTimeMillis() - lastFlush < 600_000) return
        app.scope.launch(Dispatchers.IO) { runCatching { flush(app) } }
    }

    /**
     * Sends the pending counters in a transaction: it either reaches the server or fails, and is never queued for
     * later by the Firestore cache. That way a number is counted once, and nothing is sent after the user turned it off.
     */
    suspend fun flush(app: ProApp): Boolean = lock.withLock {
        // The remote switch for local-only mode stops the statistics too.
        if (!enabled(app) || !online(app) || !Hybrid.config.cloudEnabled) return false
        val firebase = Hybrid.firebaseApp() ?: return false
        val uid = Hybrid.signIn() ?: return false
        val sending = pending(app)
        val (total, months) = increments(sending)
        val pref = runCatching { app.vault.preferences() }.getOrNull()
        val db = FirebaseFirestore.getInstance(firebase)
        val doc = db.collection(COLLECTION).document(uid)
        fun data(create: Boolean): Map<String, Any> = buildMap {
            put("v", VERSION)
            if (create) put("firstSeen", FieldValue.serverTimestamp())
            put("lastSeen", FieldValue.serverTimestamp())
            // Firestore deletes the document by itself when the installation was not used for this long (TTL on "expiresAt").
            put("expiresAt", com.google.firebase.Timestamp(java.util.Date(System.currentTimeMillis() + KEEP_DAYS * 86_400_000L)))
            put("app", BuildConfig.VERSION_CODE)
            put("appName", BuildConfig.VERSION_NAME)
            put("os", Build.VERSION.SDK_INT)
            put("device", "${Build.MANUFACTURER} ${Build.MODEL}".take(80))
            put("lang", pref?.language ?: "en")
            put("mode", if (pref?.advanced == true) "advanced" else "simple")
            put("nano", app.nano.value.name)
            // Only when there is something to add: with merge, an empty map would replace the stored numbers.
            if (total.isNotEmpty()) {
                put("total", total.mapValues { FieldValue.increment(it.value) })
                put("months", months.mapValues { (_, counters) -> counters.mapValues { FieldValue.increment(it.value) } })
            }
        }
        suspend fun write(create: Boolean) =
            withTimeoutOrNull(20_000) { db.runTransaction<Boolean> { tx -> tx.set(doc, data(create), SetOptions.merge()); true }.await() } == true
        val created = prefs(app).getBoolean("created", false)
        // The rules accept "firstSeen" only on the first write. If our note about that is wrong, try the other way once.
        val ok = runCatching { write(!created) }.getOrDefault(false) || runCatching { write(created) }.getOrDefault(false)
        if (ok) {
            synchronized(this) { store(app, subtract(pending(app), sending)) }
            prefs(app).edit().putBoolean("created", true).apply()
            lastFlush = System.currentTimeMillis()
        }
        // Result only: never a counter value, never an id.
        android.util.Log.i("Telemetry", if (ok) "usage statistics sent" else "usage statistics not sent")
        ok
    }
}
