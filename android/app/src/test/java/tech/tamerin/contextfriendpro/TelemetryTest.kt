package tech.tamerin.contextfriendpro

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** The usage statistics may carry numbers from a fixed list, and nothing else. */
class TelemetryTest {
    private val nov = 1796025600000L   // 30 November 2026, UTC
    private val dec = 1796112000000L   // 1 December 2026, UTC

    @Test fun monthAndDayAreUtc() {
        assertEquals("2026-11", Telemetry.month(nov))
        assertEquals("2026-12", Telemetry.month(dec))
        assertEquals("2026-11-30", Telemetry.day(nov))
    }

    @Test fun countsAddUpPerMonth() {
        var pending = Telemetry.add(emptyMap(), nov, mapOf("meetings" to 1L, "recordedSec" to 134L))
        pending = Telemetry.add(pending, nov, mapOf("meetings" to 1L, "recordedSec" to 60L))
        pending = Telemetry.add(pending, dec, mapOf("meetings" to 1L))
        assertEquals(mapOf("2026-11|meetings" to 2L, "2026-11|recordedSec" to 194L, "2026-12|meetings" to 1L), pending)
        val (total, months) = Telemetry.increments(pending)
        assertEquals(mapOf("meetings" to 3L, "recordedSec" to 194L), total)
        assertEquals(mapOf("2026-11" to mapOf("meetings" to 2L, "recordedSec" to 194L), "2026-12" to mapOf("meetings" to 1L)), months)
    }

    @Test fun unknownCountersAndFreeTextAreDropped() {
        val pending = Telemetry.add(emptyMap(), nov, mapOf("title: Mila Sonnenberg" to 1L, "meetings" to 0L, "opens" to -3L, "days" to 1L))
        assertEquals(mapOf("2026-11|days" to 1L), pending)
        // a stored key that was tampered with never reaches the upload
        val (total, months) = Telemetry.increments(mapOf("2026-11|Mila" to 5L, "not a month|opens" to 2L, "2026-11|opens" to 4L))
        assertEquals(mapOf("opens" to 4L), total)
        assertEquals(mapOf("2026-11" to mapOf("opens" to 4L)), months)
    }

    @Test fun onlySentNumbersAreRemoved() {
        val sent = mapOf("2026-11|meetings" to 2L, "2026-11|opens" to 5L)
        // one more meeting was counted while the upload was running
        val now = mapOf("2026-11|meetings" to 3L, "2026-11|opens" to 5L)
        assertEquals(mapOf("2026-11|meetings" to 1L), Telemetry.subtract(now, sent))
    }

    @Test fun summaryStylesAndLanguagesMapToFixedCounters() {
        assertEquals("kind_lesson", Telemetry.kindCounter("lesson"))
        assertEquals("kind_parent_teacher", Telemetry.kindCounter("parent-teacher"))
        assertEquals("kind_other", Telemetry.kindCounter("medical"))
        assertEquals("kind_other", Telemetry.kindCounter("Mila's conference"))
        assertEquals("speech_de", Telemetry.speechCounter("de"))
        assertEquals("speech_other", Telemetry.speechCounter("fr"))
        assertTrue(Telemetry.COUNTERS.all { it.matches(Regex("[A-Za-z_]+")) })
        assertFalse(Telemetry.COUNTERS.any { it.contains("title") || it.contains("name") || it.contains("text") })
    }
}
