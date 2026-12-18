package com.cracked.app

import android.graphics.RuntimeShader
import android.os.Build
import android.provider.Settings
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.isSpecified
import androidx.compose.ui.geometry.lerp as lerpOffset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.min

/*
 * Liquid Glass, version 2.
 *
 * The look and the model come from zerowing's open-source "liquid / glass" web component
 * (https://zerowing.in/glass/, MIT licence, see docs/THIRD_PARTY.md): every glass piece is a thick,
 * curved slab. Light refracts into it, bends at the rounded rim and lands on the backdrop behind, so
 * the backdrop magnifies in the middle and flips and smears along the edge, with a colour split,
 * a Fresnel reflection, a bright rim and a highlight that follows the finger.
 *
 * The web component runs a three-pass WebGL ray tracer. A phone has to draw dozens of these pieces
 * while a list scrolls, so this port keeps the same model but evaluates it in closed form: one
 * refraction through a curved height field instead of a ray march. It is an AGSL shader, which needs
 * Android 13 (API 33). On Android 10 to 12, or if the shader ever fails, the style falls back to the
 * earlier frosted-glass drawing in UiStyles.kt, so nothing breaks.
 *
 * Like the web component, the glass bends its scene's backdrop, not the other widgets. The scene
 * backdrop here is a soft colour aurora built from the theme's two accent colours. It is drawn once
 * behind the whole app by [GlassRoot], and every glass piece recomputes the same function at the
 * place its refracted ray lands, which keeps the two perfectly aligned.
 */

/** The scene the glass pieces on screen refract. Null means "no glass scene", which selects the fallback look. */
val LocalGlassScene = compositionLocalOf<GlassScene?> { null }

/** Shared state of one glass scene: its colours, its place on screen and the slow clock that drifts the aurora. */
@Stable
class GlassScene(
    val base: Color,
    val orbA: Color,
    val orbB: Color,
    val lightBase: Boolean
) {
    /** Where the backdrop sits in the root coordinate space of the window. */
    var origin by mutableStateOf(Offset.Zero)

    /** Size of the backdrop in pixels. Zero until the first layout. */
    var size by mutableStateOf(Size.Zero)

    /** Seconds of slow drift. */
    var time by mutableFloatStateOf(0f)

    /** Changes a few times a second so every glass piece re-reads its place on screen. */
    var tick by mutableIntStateOf(0)

    /** Set when the shader failed once; the app then drops back to the fallback look. */
    var failed by mutableStateOf(false)
}

// ---- the AGSL programs

/**
 * The scene backdrop as a function of a point: the theme's colour orbs (same positions and strengths
 * as the earlier look) plus faint flowing contour ribbons, so the glass always has edges to bend.
 * Shared by the full-screen backdrop and by every glass piece.
 */
private const val BACKDROP_FUNCTION = """
uniform float2 uScene;
uniform float uTime;
uniform float uDens;
uniform float3 uBase;
uniform float3 uOrbA;
uniform float3 uOrbB;
uniform float3 uOrbC;
uniform float uLightBase;

float3 backdropAt(float2 p, float lineAmt) {
  float reach = uScene.x * 0.85;
  float t = uTime * 0.12;
  float2 c1 = float2(0.05 + 0.05 * sin(t * 1.0), 0.10 + 0.04 * cos(t * 0.8)) * uScene;
  float2 c2 = float2(1.00 + 0.04 * cos(t * 0.9), 0.45 + 0.05 * sin(t * 1.1)) * uScene;
  float2 c3 = float2(0.20 + 0.05 * sin(t * 0.7 + 2.0), 0.95 + 0.03 * cos(t * 1.2)) * uScene;
  float3 col = uBase;
  col = mix(col, uOrbA, 0.60 * clamp(1.0 - length(p - c1) / reach, 0.0, 1.0));
  col = mix(col, uOrbB, 0.58 * clamp(1.0 - length(p - c2) / reach, 0.0, 1.0));
  col = mix(col, uOrbC, 0.50 * clamp(1.0 - length(p - c3) / reach, 0.0, 1.0));
  float k = 1.0 / (150.0 * uDens);
  float h = sin(p.x * k + sin(p.y * k * 0.8 + t * 2.0) * 1.7) + sin(p.y * k * 1.3 - p.x * k * 0.4 + t * 1.3);
  float ribbon = abs(fract(h * 0.9) - 0.5);
  float line = 1.0 - smoothstep(0.0, 0.09, ribbon);
  float3 lit = uLightBase > 0.5 ? col * 0.90 : col * 1.28 + 0.04;
  return mix(col, lit, line * 0.50 * lineAmt);
}
"""

private const val BACKDROP_AGSL = BACKDROP_FUNCTION + """
half4 main(float2 fragCoord) {
  return half4(half3(backdropAt(fragCoord, 1.0)), half(1.0));
}
"""

/**
 * One piece of glass: a rounded slab with a curved rim and a gently domed face, drawn over its own
 * rectangle. Coordinates are pane pixels with the origin at the top-left corner.
 */
private const val PANE_AGSL = BACKDROP_FUNCTION + """
uniform float2 uPane;
uniform float2 uOrigin;
uniform float4 uRadii;
uniform float uBevel;
uniform float uThick;
uniform float uGap;
uniform float uDome;
uniform float uIor;
uniform float uFrost;
uniform float uChroma;
uniform float4 uTint;
uniform float2 uLight;
uniform float4 uTouch;
uniform float uPress;

// Signed distance to a rounded box with a radius per corner (top-left, top-right, bottom-right,
// bottom-left), and the outward direction of that distance.
float3 boxField(float2 p, float2 b, float4 r) {
  float rr = p.x < 0.0 ? (p.y < 0.0 ? r.x : r.w) : (p.y < 0.0 ? r.y : r.z);
  rr = min(rr, min(b.x, b.y));
  float2 q = abs(p) - b + float2(rr);
  float2 s = float2(p.x < 0.0 ? -1.0 : 1.0, p.y < 0.0 ? -1.0 : 1.0);
  float d = min(max(q.x, q.y), 0.0) + length(max(q, float2(0.0))) - rr;
  float2 g = float2(0.0, s.y);
  if (q.x > 0.0 && q.y > 0.0) {
    g = normalize(q) * s;
  } else if (q.x > q.y) {
    g = float2(s.x, 0.0);
  }
  return float3(d, g);
}

half4 main(float2 frag) {
  float2 hs = uPane * 0.5;
  float2 p = frag - hs;
  float3 fld = boxField(p, hs, uRadii);
  float d = fld.x;
  float2 g = fld.yz;
  float cover = clamp(0.5 - d, 0.0, 1.0);
  if (cover <= 0.0) {
    return half4(0.0);
  }

  // The slab's surface: a circular bevel around the rim, a soft crown over the face, and a bump
  // under the finger. Everything below is the slope of that surface.
  float inside = max(-d, 0.0);
  float tt = clamp(inside / uBevel, 0.0, 1.0);
  float u = 1.0 - tt;
  float arc = sqrt(max(1.0 - u * u, 0.0004));
  float slope = min((uThick / uBevel) * u / arc, 7.0);

  float2 rad = max(hs, float2(20.0 * uDens));
  float2 dome = -3.0 * uDome * exp(-1.5 * dot(p / rad, p / rad)) * p / (rad * rad);

  float2 tp = frag - uTouch.xy;
  float tr = max(uTouch.z, 1.0);
  float bump = uTouch.w * uThick * 0.9 * exp(-dot(tp, tp) / (tr * tr));
  float2 bumpGrad = -2.0 * bump * tp / (tr * tr);

  float3 n = normalize(float3(slope * g - dome - bumpGrad, 1.0));

  // Refraction: into the glass, then out through its flat back, down to the backdrop.
  float3 v = float3(0.0, 0.0, -1.0);
  float3 rin = refract(v, n, 1.0 / uIor);
  float3 rout = refract(rin, float3(0.0, 0.0, 1.0), uIor);
  float trapped = 0.0;
  if (dot(rout, rout) < 0.01) {
    rout = normalize(float3(rin.xy, -0.35));
    trapped = 1.0;
  }
  float2 disp = rout.xy / max(-rout.z, 0.30) * (uGap + uThick * arc);
  float cap = 110.0 * uDens;
  float dl = length(disp);
  if (dl > cap) {
    disp = disp * (cap / dl);
  }

  // The backdrop where the bent ray lands, split a little per colour channel.
  float2 at = uOrigin + frag;
  float lineAmt = 1.0 - uFrost;
  float3 cr = backdropAt(at + disp * (1.0 - uChroma), lineAmt);
  float3 cg = backdropAt(at + disp, lineAmt);
  float3 cb = backdropAt(at + disp * (1.0 + uChroma), lineAmt);
  float3 trans = float3(cr.r, cg.g, cb.b);
  trans = mix(trans, uTint.rgb, uTint.a);

  // Reflection of the surroundings, stronger where the surface turns away from the viewer (Fresnel).
  float3 rf = reflect(v, n);
  float cosv = max(n.z, 0.0);
  float f0 = pow((uIor - 1.0) / (uIor + 1.0), 2.0);
  float fres = f0 + (1.0 - f0) * pow(1.0 - cosv, 5.0);
  float ax = (rf.x + 0.42) / 0.16;
  float ay = (rf.y + 0.58) / 0.28;
  float softbox = exp(-ax * ax - ay * ay * ay * ay);
  float bx = (rf.x - 0.70) / 0.10;
  float by = rf.y / 0.55;
  float fill = exp(-bx * bx - by * by * by * by);
  float3 env = backdropAt(at + rf.xy * 70.0 * uDens, 0.0) * 0.55 + float3(0.96, 0.98, 1.0) * (softbox * 1.1 + fill * 0.30);
  float refl = clamp(fres * 1.15 + trapped * 0.35, 0.0, 0.92);
  float3 col = mix(trans, env, refl);

  // The light follows the finger: a sharp highlight on the curved surface.
  float3 toL = normalize(float3(uLight - frag, 420.0 * uDens));
  float3 hv = normalize(toL + float3(0.0, 0.0, 1.0));
  float spec = pow(max(dot(n, hv), 0.0), 140.0);
  col += float3(0.98, 0.99, 1.0) * spec * (0.12 + 0.30 * uPress);

  // Bright edge light: a hairline right on the rim and a soft band just inside it, strongest on the
  // sides that face the light.
  float side = 0.5 + 0.5 * dot(g, normalize(float2(-0.55, -0.83)));
  float band = u * u * u;
  float hair = 1.0 - smoothstep(0.0, 1.6 * uDens, inside);
  float shine = band * (0.05 + 0.16 * side) + hair * (0.30 + 0.55 * side);
  col = mix(col, float3(1.0), clamp(shine, 0.0, 0.85) * (uLightBase > 0.5 ? 0.75 : 1.0));

  col = col * (1.0 + 0.05 * uPress);
  col = clamp(col, 0.0, 1.0);
  return half4(half3(col * cover), half(cover));
}
"""

/** The two compiled programs. Compiled once, on first use, and only ever touched on Android 13 and newer. */
@RequiresApi(Build.VERSION_CODES.TIRAMISU)
private object AgslPrograms {
    val backdrop: RuntimeShader = RuntimeShader(BACKDROP_AGSL)
    val pane: RuntimeShader = RuntimeShader(PANE_AGSL)
}

/** Whether the real glass can be drawn on this phone. Decided once; a shader failure turns it off for good. */
object LiquidGlassSupport {
    private var state: Boolean? = null

    fun available(): Boolean {
        state?.let { return it }
        val ok = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            try {
                AgslPrograms.backdrop
                AgslPrograms.pane
                true
            } catch (t: Throwable) {
                Log.w("LiquidGlass", "The glass shader could not be compiled; using the frosted fallback.", t)
                false
            }
        state = ok
        return ok
    }

    fun fail(t: Throwable) {
        Log.w("LiquidGlass", "The glass shader failed while drawing; using the frosted fallback.", t)
        state = false
    }
}

// ---- the scene

/** Creates the scene for a palette and runs its slow clock. [animate] false freezes it (style previews). */
@Composable
fun rememberGlassScene(p: Palette, animate: Boolean): GlassScene {
    val ctx = LocalContext.current
    val windowInfo = LocalWindowInfo.current
    val scene = remember(p) { GlassScene(p.bg, p.accent, p.accent2, p.bg.luminance() > 0.5f) }
    // A phone with animations switched off keeps the backdrop still.
    val still = remember {
        try {
            Settings.Global.getFloat(ctx.contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1f) == 0f
        } catch (e: Exception) {
            false
        }
    }
    LaunchedEffect(scene, animate) {
        if (!animate) return@LaunchedEffect
        val stepMs = if (still) 500L else 150L
        while (true) {
            // Waiting for a frame first means the loop sleeps while the app is not on screen.
            withFrameNanos { }
            delay(stepMs)
            if (!windowInfo.isWindowFocused) continue
            if (!still) scene.time += stepMs / 1000f
            scene.tick += 1
        }
    }
    return scene
}

/**
 * Wraps the whole app. With Liquid Glass chosen (and a phone that can draw it) it paints the glass
 * backdrop once behind everything and tells every glass piece about it. Otherwise it changes nothing.
 * The tree is the same either way, so switching styles never resets the screen the user is on.
 */
@Composable
fun GlassRoot(content: @Composable () -> Unit) {
    val st = LocalStyle.current
    val p = LocalPalette.current
    // The slow clock only runs while Liquid Glass is the chosen style, so other styles pay nothing for it.
    val scene = rememberGlassScene(p, animate = st.id == "liquid")
    val on = st.id == "liquid" && !scene.failed && LiquidGlassSupport.available()
    CompositionLocalProvider(LocalGlassScene provides (if (on) scene else null)) {
        Box(Modifier.fillMaxSize().then(if (on) Modifier.glassBackdrop(scene) else Modifier)) {
            content()
        }
    }
}

/** Draws the scene backdrop behind this element and records where the element is, so panes can line up with it. */
fun Modifier.glassBackdrop(scene: GlassScene): Modifier = this
    .onGloballyPositioned { c ->
        scene.origin = c.positionInRoot()
        scene.size = Size(c.size.width.toFloat(), c.size.height.toFloat())
    }
    .drawBehind { drawBackdrop(scene) }

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
private fun applySceneUniforms(shader: RuntimeShader, scene: GlassScene, dens: Float) {
    shader.setFloatUniform("uScene", scene.size.width, scene.size.height)
    shader.setFloatUniform("uTime", scene.time)
    shader.setFloatUniform("uDens", dens)
    shader.setFloatUniform("uBase", scene.base.red, scene.base.green, scene.base.blue)
    shader.setFloatUniform("uOrbA", scene.orbA.red, scene.orbA.green, scene.orbA.blue)
    shader.setFloatUniform("uOrbB", scene.orbB.red, scene.orbB.green, scene.orbB.blue)
    val mid = lerp(scene.orbA, scene.orbB, 0.5f)
    shader.setFloatUniform("uOrbC", mid.red, mid.green, mid.blue)
    shader.setFloatUniform("uLightBase", if (scene.lightBase) 1f else 0f)
}

private fun DrawScope.drawBackdrop(scene: GlassScene) {
    if (scene.tick < 0) return // reading it makes this redraw with the clock
    if (scene.size.width < 1f || scene.size.height < 1f) {
        drawRect(scene.base)
        return
    }
    try {
        val shader = AgslPrograms.backdrop
        applySceneUniforms(shader, scene, density)
        drawRect(ShaderBrush(shader), size = size)
    } catch (t: Throwable) {
        LiquidGlassSupport.fail(t)
        scene.failed = true
        drawRect(scene.base)
    }
}

// ---- the glass pieces

/** Holds what one piece of glass needs to be drawn: its look, plus the touch state that moves its highlight. */
@Composable
private fun glassPane(
    scene: GlassScene,
    shape: Shape,
    tint: Color,
    tintAlpha: Float,
    frost: Float,
    shadowColor: Color,
    shadowBlurDp: Float,
    shadowDyDp: Float,
    shadowFill: Color,
    source: MutableInteractionSource?
): Modifier {
    var at by remember { mutableStateOf(Offset.Zero) }
    val press = remember { Animatable(0f) }
    var touch by remember { mutableStateOf(Offset.Unspecified) }
    if (source != null) {
        LaunchedEffect(source) {
            source.interactions.collect { interaction ->
                when (interaction) {
                    is PressInteraction.Press -> {
                        touch = interaction.pressPosition
                        launch { press.animateTo(1f, spring(dampingRatio = 0.55f, stiffness = Spring.StiffnessMedium)) }
                    }
                    is PressInteraction.Release, is PressInteraction.Cancel ->
                        launch { press.animateTo(0f, spring(dampingRatio = 0.5f, stiffness = Spring.StiffnessMediumLow)) }
                }
            }
        }
    }
    return Modifier
        .softShadow(shape, shadowColor, shadowBlurDp.dp, 0.dp, shadowDyDp.dp, shadowFill)
        .onGloballyPositioned { at = it.positionInRoot() }
        .drawBehind {
            if (scene.tick < 0) return@drawBehind // reading it makes this redraw with the clock
            val w = size.width
            val h = size.height
            if (w < 1f || h < 1f) return@drawBehind
            if (scene.size.width < 1f) {
                drawRect(tint.copy(alpha = 0.6f)) // first frame, before the scene knows its size
                return@drawBehind
            }
            try {
                val outline = shape.createOutline(size, layoutDirection, this)
                val radii = if (outline is Outline.Rounded) {
                    val r = outline.roundRect
                    floatArrayOf(r.topLeftCornerRadius.x, r.topRightCornerRadius.x, r.bottomRightCornerRadius.x, r.bottomLeftCornerRadius.x)
                } else {
                    floatArrayOf(0f, 0f, 0f, 0f)
                }
                val dens = density
                val minHalfDp = min(w, h) / 2f / dens
                val bevelDp = (minHalfDp * 0.55f).coerceIn(5f, 18f)
                val pressed = press.value
                val finger = if (touch.isSpecified) touch else Offset(w * 0.5f, h * 0.5f)
                val resting = Offset(w * 0.18f, -h * 0.25f)
                val lit = lerpOffset(resting, finger + Offset(-40f * dens, -70f * dens), pressed)
                val origin = at - scene.origin

                val shader = AgslPrograms.pane
                applySceneUniforms(shader, scene, dens)
                run {
                    shader.setFloatUniform("uPane", w, h)
                    shader.setFloatUniform("uOrigin", origin.x, origin.y)
                    shader.setFloatUniform("uRadii", radii[0], radii[1], radii[2], radii[3])
                    shader.setFloatUniform("uBevel", bevelDp * dens)
                    shader.setFloatUniform("uThick", bevelDp * 0.95f * dens)
                    shader.setFloatUniform("uGap", 20f * dens)
                    shader.setFloatUniform("uDome", (minHalfDp * 0.22f).coerceIn(1.5f, 7f) * dens)
                    shader.setFloatUniform("uIor", 1.42f)
                    shader.setFloatUniform("uFrost", frost)
                    shader.setFloatUniform("uChroma", 0.03f)
                    shader.setFloatUniform("uTint", tint.red, tint.green, tint.blue, tintAlpha)
                    shader.setFloatUniform("uLight", lit.x, lit.y)
                    shader.setFloatUniform("uTouch", finger.x, finger.y, min(w, h) * 0.45f + 12f * dens, pressed)
                    shader.setFloatUniform("uPress", pressed)
                }
                drawRect(ShaderBrush(shader), size = size)
            } catch (t: Throwable) {
                LiquidGlassSupport.fail(t)
                scene.failed = true
            }
        }
}

/** The Liquid Glass look of a card, button, chip or field. Falls back to the frosted drawing when there is no glass scene. */
fun Modifier.liquidGlassSurface(
    p: Palette,
    face: Color,
    shape: Shape,
    plain: Boolean,
    k: Float,
    source: MutableInteractionSource?
): Modifier = composed {
    val scene = LocalGlassScene.current
    if (scene == null || scene.failed) {
        Modifier.legacyLiquidSurface(p, face, shape, plain, k)
    } else {
        val lightBg = p.bg.luminance() > 0.5f
        glassPane(
            scene = scene,
            shape = shape,
            tint = if (plain) lerp(face, p.accent, 0.12f) else face,
            tintAlpha = if (plain) 0.30f else 0.72f,
            // Plain surfaces carry text, so they are frosted a little to keep it readable.
            frost = if (plain) 0.35f else 0.12f,
            shadowColor = Color.Black.copy(alpha = if (lightBg) 0.20f else 0.50f),
            shadowBlurDp = 26f * k,
            shadowDyDp = 10f * k,
            shadowFill = (if (plain) lerp(face, p.accent, 0.12f) else face).copy(alpha = if (plain) 0.30f else 0.72f),
            source = source
        )
    }
}

/** The Liquid Glass look of the top bar and the dock. */
fun Modifier.liquidGlassBar(p: Palette, shape: Shape, dyDp: Float): Modifier = composed {
    val scene = LocalGlassScene.current
    if (scene == null || scene.failed) {
        Modifier.legacyLiquidBar(p, shape, dyDp.dp)
    } else {
        glassPane(
            scene = scene,
            shape = shape,
            tint = p.surface,
            tintAlpha = 0.30f,
            frost = 0.30f,
            shadowColor = Color.Black.copy(alpha = 0.22f),
            shadowBlurDp = 22f,
            shadowDyDp = dyDp,
            shadowFill = p.surface.copy(alpha = 0.30f),
            source = null
        )
    }
}
