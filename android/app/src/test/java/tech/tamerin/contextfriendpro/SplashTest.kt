package tech.tamerin.contextfriendpro

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** The splash timeline (Splash.kt) is one function of time: check where it starts, the order of arrival and where it rests. */
class SplashTest {
    @Test fun startsAsTheLogoAlone() {
        val start = splashPose(0f)
        assertEquals(1f, start.logo, 0f)
        assertEquals(0f, start.roomAlpha, 0f)
        assertEquals(0f, start.phoneAlpha, 0f)
        assertEquals(0f, start.nameAlpha, 0f)
        assertEquals(0f, start.badge, 0f)
        assertTrue(start.notes.all { it == 0f })
    }

    @Test fun theLogoIsGoneBeforeTheBoardWrites() {
        val pose = splashPose(520f)
        assertEquals(0f, pose.logo, 0f)
        assertEquals(1f, pose.roomAlpha, 0f)
        assertEquals(0f, pose.chalk, 0f)
    }

    @Test fun thePupilsComeUpOneByOneAndThePhoneLast() {
        val pose = splashPose(700f)   // before the first pupil swings past its place (each overshoots a little, then settles)
        assertTrue("left ${pose.leftY} far ${pose.farY} right ${pose.rightY}", pose.leftY < pose.farY && pose.farY < pose.rightY)
        assertEquals(0f, pose.phoneAlpha, 0f)
        val later = splashPose(1100f)
        for (pupil in listOf(later.leftY, later.farY, later.rightY)) assertEquals(0f, pupil, 3f)
        assertEquals(1f, later.phoneAlpha, 0f)
        assertTrue("phone ${later.phoneY}", later.phoneY > 30f)
    }

    @Test fun theNotesAreTickedOffInOrderAndTheBadgeComesLast() {
        val pose = splashPose(2100f)
        assertEquals(1f, pose.notes[0], 0f)
        assertEquals(1f, pose.notes[1], 0f)
        assertTrue(pose.notes[2] > 0f && pose.notes[2] < 1f)
        assertEquals(0f, pose.notes[3], 0f)
        assertEquals(0f, pose.badge, 0f)
    }

    @Test fun everythingIsAtRestWhenTheSceneEnds() {
        for (t in listOf(SPLASH_MS, SPLASH_MS + 400f)) {
            val end = splashPose(t)
            assertEquals(0f, end.logo, 0f)
            assertEquals(1f, end.roomAlpha, 0f); assertEquals(1f, end.roomScale, 0.0001f)
            assertEquals(1f, end.boardAlpha, 0f); assertEquals(0f, end.boardY, 0.0001f); assertEquals(1f, end.chalk, 0f)
            assertEquals(1f, end.teacherAlpha, 0f); assertEquals(0f, end.teacherX, 0.0001f); assertEquals(0f, end.arm, 0.0001f)
            assertEquals(0f, end.leftY, 0.0001f); assertEquals(0f, end.farY, 0.0001f); assertEquals(0f, end.rightY, 0.0001f)
            assertEquals(1f, end.phoneAlpha, 0f); assertEquals(0f, end.phoneY, 0.0001f); assertEquals(0f, end.phoneTilt, 0.0001f)
            assertTrue(end.notes.all { it == 1f })
            assertEquals(1f, end.badge, 0.0001f)
            assertEquals(1f, end.nameAlpha, 0f); assertEquals(0f, end.nameY, 0.0001f)
        }
    }
}
