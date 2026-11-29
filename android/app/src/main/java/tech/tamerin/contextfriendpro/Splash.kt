package tech.tamerin.contextfriendpro

import android.content.Context
import android.provider.Settings
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.sin

/*
 * The splash scene: a lesson pops up like a pop-up book (board, teacher, pupils), the phone with ContextFriend jumps in,
 * listens to the teacher and ticks off the notes. Android's own splash shows the logo in the middle (themes.xml,
 * drawable/splash_icon.xml); this scene starts from that same logo, so there is no jump between the two.
 *
 * The design and its timing are in docs/design/splash/preview.html (concept B): open it in a browser to step through.
 * The numbers here are the same. Everything is one function of time, splashPose(t), so the timeline is tested without
 * a screen. Coordinates are in a 360-wide drawing; the picture is scaled to the screen and centred.
 */

/** Length of the scene in milliseconds. Then it rests for a moment and fades into the app. */
internal const val SPLASH_MS = 2600f
private const val REST_MS = 450f
private const val LEAVE_MS = 420f

private const val SPEAK_FROM = 1260f      // the teacher speaks
private const val SPEAK_TO = 2320f
private const val LISTEN_FROM = 1720f     // the first words reach the phone
private const val BLINK_AT = 1520f

private var played = false

/** True once per app process, and never when the user has turned animations off on the phone. */
fun splashIntroDue(context: Context): Boolean {
    if (played) return false
    played = true
    return Settings.Global.getFloat(context.contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1f) > 0f
}

/** Where everything is at one moment. Offsets are in drawing units, angles in degrees, the rest runs from 0 to 1. */
internal class SplashPose(
    val logo: Float,                                              // Android's splash logo, gone as the room arrives
    val roomAlpha: Float, val roomScale: Float,
    val boardAlpha: Float, val boardY: Float, val chalk: Float,   // the board drops in, then writes itself
    val teacherAlpha: Float, val teacherX: Float, val arm: Float,
    val leftY: Float, val farY: Float, val rightY: Float,         // the pupils come up from below
    val phoneAlpha: Float, val phoneY: Float, val phoneTilt: Float,
    val notes: FloatArray,                                        // the title and three points on the phone
    val badge: Float,
    val nameAlpha: Float, val nameY: Float,
)

internal fun splashPose(t: Float): SplashPose {
    val up = seg(t, 960f, 1460f)
    return SplashPose(
        logo = 1f - seg(t, 0f, 180f),
        roomAlpha = seg(t, 40f, 280f), roomScale = lerp(.86f, 1f, back(seg(t, 40f, 480f), 1.2f)),
        boardAlpha = seg(t, 160f, 340f), boardY = lerp(-70f, 0f, back(seg(t, 160f, 620f), 1.3f)), chalk = seg(t, 520f, 1240f),
        teacherAlpha = seg(t, 340f, 500f), teacherX = lerp(90f, 0f, easeOut(seg(t, 340f, 800f))),
        arm = lerp(38f, 0f, back(seg(t, 640f, 1000f), 1.8f)),
        leftY = lerp(130f, 0f, back(seg(t, 520f, 940f), 1.2f)),
        farY = lerp(140f, 0f, back(seg(t, 620f, 1040f), 1.2f)),
        rightY = lerp(130f, 0f, back(seg(t, 720f, 1140f), 1.2f)),
        phoneAlpha = seg(t, 960f, 1040f), phoneY = lerp(330f, 0f, back(up, 1.25f)), phoneTilt = lerp(-12f, 0f, easeOut(up)),
        notes = floatArrayOf(seg(t, 1700f, 1860f), seg(t, 1860f, 2020f), seg(t, 2010f, 2170f), seg(t, 2160f, 2320f)),
        badge = back(seg(t, 2320f, 2550f), 2.4f),
        nameAlpha = seg(t, 1880f, 2240f), nameY = lerp(10f, 0f, easeOut(seg(t, 1880f, 2280f))),
    )
}

private fun seg(t: Float, from: Float, to: Float) = ((t - from) / (to - from)).coerceIn(0f, 1f)
private fun lerp(a: Float, b: Float, p: Float) = a + (b - a) * p
private fun easeOut(x: Float) = 1f - (1f - x).pow(3)
private fun easeInOut(x: Float) = if (x < .5f) 4f * x * x * x else 1f - (-2f * x + 2f).pow(3) / 2f
/** Ease out with a small overshoot: 0 at 0, 1 at 1. */
private fun back(x: Float, k: Float = 1.6f) = 1f + (k + 1f) * (x - 1f).pow(3) + k * (x - 1f).pow(2)

/**
 * Shown over the app on a cold start. [handedOver] turns true when Android's own splash is gone (the scene waits for it,
 * briefly); [onDone] is called when the scene has faded out. A tap skips to the fade.
 */
@Composable fun SplashIntro(handedOver: () -> Boolean, onDone: () -> Unit) {
    val art = remember { SplashArt() }
    val measurer = rememberTextMeasurer()
    val name = remember(measurer) { splashName(measurer) }
    var t by remember { mutableFloatStateOf(0f) }                    // milliseconds since the scene started
    var leavingAt by remember { mutableFloatStateOf(Float.NaN) }     // when the fade into the app started
    val done by rememberUpdatedState(onDone)
    LaunchedEffect(Unit) {
        withTimeoutOrNull(600) { snapshotFlow(handedOver).first { it } }
        val start = withFrameNanos { it }
        while (true) {
            t = (withFrameNanos { it } - start) / 1_000_000f
            if (leavingAt.isNaN() && t >= SPLASH_MS + REST_MS) leavingAt = t
            if (!leavingAt.isNaN() && t >= leavingAt + LEAVE_MS) break
        }
        done()
    }
    Canvas(Modifier.fillMaxSize()
        .graphicsLayer {
            val leave = if (leavingAt.isNaN()) 0f else easeInOut(seg(t, leavingAt, leavingAt + LEAVE_MS))
            alpha = 1f - leave; scaleX = 1f + .06f * leave; scaleY = 1f + .06f * leave
        }
        .pointerInput(Unit) { detectTapGestures { if (leavingAt.isNaN()) leavingAt = t } }
        .semantics { contentDescription = "ContextFriend Pro" }) { splashFrame(art, t, name) }
}

/** The app's name as it is drawn under the scene, measured in drawing units (the scene scales it with everything else). */
internal fun splashName(measurer: TextMeasurer): TextLayoutResult =
    measurer.measure(NAME, NAME_STYLE, softWrap = false, layoutDirection = LayoutDirection.Ltr, density = Density(1f))

/** One frame of the splash at [t] milliseconds, on the whole drawing area. */
internal fun DrawScope.splashFrame(art: SplashArt, t: Float, name: TextLayoutResult) {
    val pose = splashPose(t)
    drawRect(Color.White)
    // The drawing is 360 wide; its point (180, 372) sits in the middle of the screen, like Android's splash icon.
    val fit = min(size.width / 360f, size.height / 640f)
    withTransform({ translate(size.width / 2f, size.height / 2f); scale(fit, fit, Offset.Zero); translate(-180f, -372f) }) {
        scene(art, pose, t, name)
    }
    // Android's splash icon: the logo 131 dp wide (1.46 dp per unit of its 100-unit drawing), in the middle of the screen.
    val unit = 1.46f * density * lerp(.86f, 1f, pose.logo)
    withTransform({ translate(size.width / 2f, size.height / 2f); scale(unit, unit, Offset.Zero); translate(-50f, -49.5f) }) {
        group(pose.logo, LOGO_BOUNDS) { logo(art, 0f, 0f, 1f) }
    }
}

private val NAME: AnnotatedString = buildAnnotatedString { append("ContextFriend "); withStyle(SpanStyle(color = Brand.Primary)) { append("Pro") } }
private val NAME_STYLE = TextStyle(color = Brand.Navy, fontSize = 27.sp, fontWeight = FontWeight.SemiBold, letterSpacing = (-0.2).sp)

private val Wall = Color(0xFFE6EEFC)
private val WallLow = Color(0xFFD8E5F9)
private val Frame = Color(0xFFB7C7E2)
private val Tray = Color(0xFF9FB3D4)
private val Chalk = Color(0xFF8FA3C6)
private val Blazer = Color(0xFF1E3A6B)
private val Khaki = Color(0xFFCDB48C)
private val KhakiDark = Color(0xFFB0966C)
private val BookSpine = Color(0xFFDFA83A)
private val Skin = Color(0xFFEDBE96)
private val SkinShade = Color(0xFFE3B089)
private val Neck = Color(0xFFDDA77F)
private val NeckDark = Color(0xFFB97F55)
private val TeacherHair = Color(0xFF2A2530)
private val Mouth = Color(0xFF8C3B3B)
private val Coral = Color(0xFFE98A6C)
private val Curls = Color(0xFF22202B)
private val Desk = Color(0xFFF1E2C8)
private val DeskEdge = Color(0xFFE0CBA4)
private val Hoodie = Color(0xFF4F7FE0)
private val Hood = Color(0xFF3E6BCB)
private val DarkHair = Color(0xFF3A2A22)
private val DarkHairShine = Color(0xFF574233)
private val BrownHair = Color(0xFF6B4226)
private val BrownHairShine = Color(0xFF85573A)
private val WordBlue = Color(0xFF5B93FF)
private val NoteLine = Color(0xFFC9D6EA)

private val LAYER_BOUNDS = Rect(-400f, -400f, 760f, 1300f)
private val LOGO_BOUNDS = Rect(-20f, -20f, 120f, 120f)
private val CURLS = floatArrayOf(180f, 338f, 15f, 167f, 331f, 7f, 172f, 324f, 7f, 181f, 321f, 7.5f, 190f, 325f, 7f, 194f, 333f, 7f, 166f, 341f, 6.5f, 195f, 342f, 6.5f)
private val NOTE_WIDTHS = floatArrayOf(52f, 42f, 48f)

/** The shapes of the drawing, parsed once. The path data is the same as in docs/design/splash/preview.html. */
internal class SplashArt {
    private fun path(data: String): Path = PathParser().parsePathString(data).toPath()
    private val strokes = HashMap<Float, Stroke>()
    fun stroke(width: Float) = strokes.getOrPut(width) { Stroke(width, cap = StrokeCap.Round, join = StrokeJoin.Round) }
    val measure = PathMeasure()
    val part = Path()

    val room = Path().apply { addRoundRect(RoundRect(24f, 132f, 336f, 452f, CornerRadius(36f, 36f))) }
    val wedge = path("M82,200 L82,181 A19,19 0 0 1 101,200 Z")
    val pieLines = path("M82,181 L82,200 L101,200")
    val curve = path("M60,244 C70,230 82,230 92,244 S114,258 124,244 S146,230 156,244 S178,258 188,244")

    val trousers = path("M256,306 L300,306 L302,384 L254,384 Z")
    val blazer = path("M254,236 C254,224 262,218 271,217 L285,217 C294,218 302,224 302,236 L303.5,314 L252.5,314 Z")
    val shirt = path("M271.5,217 L278,234 L284.5,217 Z")
    val bookArm = path("M297,230 L307,255 L291,265")
    val boardArm = path("M259,230 L244,245 L231,225")
    val hair = path("M262,198 C260,184 268,177 278,177 C288,177 296,184 294,198 C292,191 288,187 281,187 C274,188 267,190 262,198 Z")
    val smile = path("M273.5,204.5 Q278,209 282.5,204.5")

    val farBack = path("M138,470 L138,404 C138,382 153,364 170,361 L190,361 C207,364 222,382 222,404 L222,470 Z")
    val leftBack = path("M20,470 L20,446 C20,426 38,412 60,411 L84,411 C106,412 124,426 124,446 L124,470 Z")
    val leftShine = path("M57,368 Q64,359 76,358")
    val rightBack = path("M236,470 L236,446 C236,426 254,412 276,411 L300,411 C322,412 340,426 340,446 L340,470 Z")
    val rightShine = path("M273,369 Q279,359 290,358")
    val ponytail = path("M280,394 C276,412 280,430 289,441 C298,430 301,412 296,394 Z")

    val shield = path("M0,-12.5 L10.5,-8.5 V-1 C10.5,6.5 5.5,11 0,13.5 C-5.5,11 -10.5,6.5 -10.5,-1 V-8.5 Z")
    val check = path("M-4.6,0.4 L-1.3,3.8 L5,-3.4")

    // The logo, in its own 100-unit drawing (docs/brand/make_brand.py): lid, three sound bars, box, eyes.
    val lid = path("M36,9 L64,9 Q70,9 71.4,15 L74.2,28 L25.8,28 L28.6,15 Q30,9 36,9 Z")
    val bars = listOf(
        path("M40.70,16.80 A2.3,2.3 0 0 1 45.30,16.80 V21.20 A2.3,2.3 0 0 1 40.70,21.20 Z"),
        path("M47.70,14.30 A2.3,2.3 0 0 1 52.30,14.30 V22.70 A2.3,2.3 0 0 1 47.70,22.70 Z"),
        path("M54.70,17.80 A2.3,2.3 0 0 1 59.30,17.80 V20.20 A2.3,2.3 0 0 1 54.70,20.20 Z"))
    val barPivots = listOf(Offset(43f, 19f), Offset(50f, 18.5f), Offset(57f, 19f))
    val box = path("M22,28 H78 A17,17 0 0 1 95,45 V73 A17,17 0 0 1 78,90 H22 A17,17 0 0 1 5,73 V45 A17,17 0 0 1 22,28 Z")
    val eyes = listOf(path("M22.52,53.70 A10,10 0 0 1 39.48,53.70"), path("M60.52,53.70 A10,10 0 0 1 77.48,53.70"))
}

/** Draws [block] as one layer with [alpha], so overlapping shapes fade together. */
private inline fun DrawScope.group(alpha: Float, bounds: Rect = LAYER_BOUNDS, block: DrawScope.() -> Unit) {
    if (alpha <= .003f) return
    if (alpha >= .997f) { block(); return }
    drawIntoCanvas { it.saveLayer(bounds, Paint().apply { this.alpha = alpha }) }
    block()
    drawIntoCanvas { it.restore() }
}

private fun DrawScope.box(color: Color, x: Float, y: Float, width: Float, height: Float, radius: Float = 0f, alpha: Float = 1f) =
    drawRoundRect(color, Offset(x, y), Size(width, height), CornerRadius(radius, radius), alpha = alpha)

private fun DrawScope.disc(color: Color, x: Float, y: Float, radius: Float, alpha: Float = 1f) = drawCircle(color, radius, Offset(x, y), alpha = alpha)

/** The first [part] of [path] as a round line: the board writes itself. */
private fun DrawScope.written(art: SplashArt, path: Path, part: Float, color: Color, width: Float) {
    if (part <= .002f) return
    art.measure.setPath(path, false)
    art.part.reset()
    art.measure.getSegment(0f, art.measure.length * part, art.part, true)
    drawPath(art.part, color, style = art.stroke(width))
}

private fun DrawScope.line(color: Color, x: Float, y: Float, length: Float, width: Float) =
    drawLine(color, Offset(x, y), Offset(x + length, y), width, StrokeCap.Round)

/** The logo in its 100-unit drawing. [level] moves the three sound bars, [blink] closes the eyes. */
private fun DrawScope.logo(art: SplashArt, time: Float, level: Float, eyes: Float) {
    drawPath(art.lid, Brand.Accent)
    art.bars.forEachIndexed { i, bar -> scale(1f, 1f + level * .8f * sin(time / 110f + i * 2.1f), art.barPivots[i]) { drawPath(bar, Brand.Primary) } }
    drawPath(art.box, Brand.Primary)
    scale(1f, eyes, Offset(50f, 51.3f)) { art.eyes.forEach { drawPath(it, Color.White, style = art.stroke(4.6f)) } }
}

private fun DrawScope.scene(art: SplashArt, p: SplashPose, t: Float, name: TextLayoutResult) {
    val talk = seg(t, SPEAK_FROM, SPEAK_FROM + 140f) * (1f - seg(t, SPEAK_TO, SPEAK_TO + 180f))
    val level = seg(t, LISTEN_FROM, LISTEN_FROM + 220f) * (1f - seg(t, SPEAK_TO + 520f, SPEAK_TO + 800f))

    // The classroom
    group(p.roomAlpha) {
        scale(p.roomScale, p.roomScale, Offset(180f, 330f)) {
            box(Wall, 24f, 132f, 312f, 320f, 36f)
            clipPath(art.room) {
                box(WallLow, 24f, 304f, 312f, 150f)
                clock(art, t)
                group(p.boardAlpha) { translate(0f, p.boardY) { board(art, p.chalk) } }
                group(p.teacherAlpha) { translate(p.teacherX, 0f) { teacher(art, p.arm, talk, t) } }
                translate(0f, p.farY) {
                    drawPath(art.farBack, Coral)
                    box(NeckDark, 175f, 348f, 10f, 15f, 3f)
                    for (i in CURLS.indices step 3) disc(Curls, CURLS[i], CURLS[i + 1], CURLS[i + 2])
                }
                box(Desk, 24f, 426f, 312f, 40f)
                box(DeskEdge, 24f, 426f, 312f, 3f)
                translate(0f, p.leftY) {
                    drawPath(art.leftBack, Hoodie)
                    drawOval(Hood, Offset(47f, 404f), Size(50f, 19f))
                    box(Neck, 65f, 394f, 14f, 16f, 4f)
                    disc(SkinShade, 49.5f, 381f, 4.2f); disc(SkinShade, 94.5f, 381f, 4.2f)
                    disc(DarkHair, 72f, 378f, 23f)
                    drawPath(art.leftShine, DarkHairShine, style = art.stroke(3f))
                }
                translate(0f, p.rightY) {
                    drawPath(art.rightBack, Brand.Accent)
                    box(SkinShade, 281f, 394f, 14f, 19f, 4f)
                    disc(Skin, 266f, 381f, 4.2f); disc(Skin, 310f, 381f, 4.2f)
                    disc(BrownHair, 288f, 378f, 22.5f)
                    drawPath(art.rightShine, BrownHairShine, style = art.stroke(3f))
                    drawPath(art.ponytail, BrownHair)
                    box(Brand.Primary, 280f, 391f, 16f, 6f, 3f)
                }
            }
        }
    }

    // The teacher's words: arcs at the mouth, dots on their way to the phone
    for (i in 0..2) {
        val phase = ((t - SPEAK_FROM) / 560f - i * .2f) % 1f
        if (phase <= 0f) continue
        val radius = 13f + i * 7f
        drawArc(Brand.WaveBlue, 122f, 62f, false, Offset(268f - radius, 207f - radius), Size(radius * 2f, radius * 2f),
            alpha = (talk * sin(PI.toFloat() * phase) * (1f - i * .18f)).coerceIn(0f, 1f), style = art.stroke(2.4f))
    }
    for (i in 0..7) {
        val since = t - SPEAK_FROM - i * 110f
        if (since < 0f || SPEAK_FROM + i * 110f + floor(since / 880f) * 880f > SPEAK_TO) continue
        val u = (since % 880f) / 880f
        val v = easeInOut(u) * .35f + u * .65f
        val x = (1 - v) * (1 - v) * 262f + 2 * (1 - v) * v * 226f + v * v * 197f
        val y = (1 - v) * (1 - v) * 213f + 2 * (1 - v) * v * 252f + v * v * 380f
        disc(if (i % 3 == 1) Brand.Accent else WordBlue, x, y, 2.6f + 1.7f * sin(PI.toFloat() * u), min(seg(u, 0f, .14f), 1f - seg(u, .86f, 1f)))
    }

    // The phone with ContextFriend
    group(p.phoneAlpha) {
        withTransform({ translate(0f, p.phoneY); rotate(p.phoneTilt, Offset(180f, 472f)) }) {
            box(Brand.Navy, 137f, 390f, 96f, 184f, 20f, alpha = .13f)
            box(Brand.Navy, 132f, 380f, 96f, 184f, 20f)
            box(Color.White, 137f, 385f, 86f, 174f, 15.5f)
            disc(Brand.Navy, 180f, 394f, 2.6f)
            box(Brand.Divider, 166f, 549f, 28f, 3f, 1.5f)
            val blink = seg(t, BLINK_AT, BLINK_AT + 230f)
            withTransform({ translate(152f, 402.28f); scale(.56f, .56f, Offset.Zero) }) {
                logo(art, t, level, if (blink > 0f && blink < 1f) 1f - .86f * sin(PI.toFloat() * blink) else 1f)
            }
            for (i in 0..6) {   // the level meter under the logo
                val height = 4f + level * (4f + 9f * abs(sin(t / 150f + i * 1.7f)) * (.55f + .45f * sin(t / 330f + i * .9f)))
                box(if (i % 3 == 1) Brand.Accent else Brand.WaveBlue, 178f + (i - 3) * 8.2f, 468f - height / 2f, 4f, height, 2f)
            }
            for (i in 0..3) {   // the notes: a title, then three points with a green dot
                val q = p.notes[i]
                if (q <= 0f) continue
                val alpha = (q * 3f).coerceAtMost(1f)
                scale(lerp(.25f, 1f, easeOut(q)), 1f, Offset(149f, 0f)) {
                    if (i == 0) box(Brand.Navy, 149f, 487f, 40f, 5f, 2.5f, alpha)
                    else {
                        disc(Brand.Success, 151.5f, 491f + i * 11f, 2.6f, alpha)
                        box(NoteLine, 158f, 489f + i * 11f, NOTE_WIDTHS[i - 1], 4f, 2f, alpha)
                    }
                }
            }
            if (p.badge > 0f) withTransform({ translate(224f, 388f); scale(p.badge, p.badge, Offset.Zero) }) {   // safe and done
                drawPath(art.shield, Brand.Success)
                drawPath(art.shield, Color.White, style = art.stroke(2.6f))
                drawPath(art.check, Color.White, style = art.stroke(2.5f))
            }
        }
    }

    // The name (as one layer: the blue "Pro" has its own colour and would not fade with the rest otherwise)
    group(p.nameAlpha) { drawText(name, topLeft = Offset(180f - name.size.width / 2f, 621f + p.nameY - name.firstBaseline)) }
}

private fun DrawScope.clock(art: SplashArt, t: Float) {
    disc(Color.White, 311f, 161f, 10f)
    drawCircle(Frame, 10f, Offset(311f, 161f), style = art.stroke(2.5f))
    drawLine(Brand.Navy, Offset(311f, 161f), Offset(311f, 155f), 1.8f, StrokeCap.Round)
    rotate(t * .02f, Offset(311f, 161f)) { drawLine(Brand.Navy, Offset(311f, 161f), Offset(315.5f, 163.5f), 1.8f, StrokeCap.Round) }
}

/** The whiteboard. [chalk] runs from 0 to 1 while the pie, the three lines and the curve are written. */
private fun DrawScope.board(art: SplashArt, chalk: Float) {
    box(Color.White, 42f, 156f, 184f, 114f, 7f)
    drawRoundRect(Frame, Offset(42f, 156f), Size(184f, 114f), CornerRadius(7f, 7f), style = art.stroke(3f))
    box(Tray, 58f, 270.5f, 152f, 5f, 2.5f)
    box(Brand.Accent, 148f, 266.5f, 14f, 4f, 2f)
    box(Brand.Primary, 168f, 266.5f, 16f, 4f, 2f)
    drawPath(art.wedge, Brand.Accent, alpha = seg(chalk, .36f, .5f))
    val pie = seg(chalk, 0f, .3f)
    if (pie > .002f) drawArc(Brand.Primary, -90f, 360f * pie, false, Offset(63f, 181f), Size(38f, 38f), style = art.stroke(2.6f))
    written(art, art.pieLines, seg(chalk, .26f, .4f), Brand.Primary, 2.6f)
    val first = seg(chalk, .38f, .55f); if (first > .002f) line(Blazer, 116f, 186f, 82f * first, 3.4f)
    val second = seg(chalk, .5f, .65f); if (second > .002f) line(Chalk, 116f, 198f, 68f * second, 3.4f)
    val third = seg(chalk, .6f, .73f); if (third > .002f) line(Chalk, 116f, 210f, 50f * third, 3.4f)
    written(art, art.curve, seg(chalk, .66f, .97f), Brand.Primary, 2.6f)
    val dot = back(seg(chalk, .93f, 1f), 2.6f)
    if (dot > 0f) disc(Brand.Accent, 188f, 244f, 3.8f * dot)
}

/** The teacher. [arm] turns the pointing arm (degrees, 0 = at the board); [talk] opens the mouth and moves the arm a little. */
private fun DrawScope.teacher(art: SplashArt, arm: Float, talk: Float, t: Float) {
    drawPath(art.trousers, Khaki)
    drawLine(KhakiDark, Offset(278f, 326f), Offset(278f, 384f), 1.8f, StrokeCap.Round)
    drawPath(art.blazer, Blazer)
    drawLine(Brand.Navy, Offset(278f, 234f), Offset(278f, 314f), 1.4f)
    drawPath(art.shirt, Color.White)
    box(Neck, 273.5f, 206f, 9f, 13f, 3f)
    rotate(-10f, Offset(281f, 262f)) {
        box(Brand.Accent, 271f, 249f, 21f, 27f, 2.5f)
        box(BookSpine, 271f, 249f, 4.5f, 27f, 2f)
    }
    drawPath(art.bookArm, Blazer, style = art.stroke(11f))
    disc(Skin, 289f, 265.5f, 5f)
    rotate(arm + talk * 2.6f * sin(t / 210f), Offset(259f, 230f)) {
        drawLine(Brand.Navy, Offset(229f, 221f), Offset(215f, 204f), 2.4f, StrokeCap.Round)
        drawPath(art.boardArm, Blazer, style = art.stroke(11f))
        disc(Skin, 229.5f, 222f, 5f)
    }
    disc(SkinShade, 262.5f, 198f, 3f); disc(SkinShade, 293.5f, 198f, 3f)
    disc(Skin, 278f, 196f, 16f)
    drawPath(art.hair, TeacherHair)
    disc(Brand.Navy, 272f, 199f, 1.7f); disc(Brand.Navy, 284f, 199f, 1.7f)
    if (talk > .02f) {
        val open = .9f + 1.7f * abs(sin(t / 95f))
        drawOval(Mouth, Offset(275f, 206f - open), Size(6f, open * 2f))
    } else drawPath(art.smile, Brand.Navy, style = art.stroke(1.6f))
}
