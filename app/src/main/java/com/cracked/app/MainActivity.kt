package com.cracked.app

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.luminance

class MainActivity : ComponentActivity() {

    private var openDailyRequest by mutableStateOf(false)

    private val notifPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Accounts.init(applicationContext)
        Fonts.init(applicationContext)
        Feedback.init(applicationContext)
        Notify.ensureChannel(this)
        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            notifPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
        openDailyRequest = intent?.getBooleanExtra(Notify.EXTRA_DAILY, false) == true

        setContent {
            // Before anyone signs in, the picker follows the phone's light/dark setting.
            val signedInNow = Accounts.activeId.value != null
            val systemDark = androidx.compose.foundation.isSystemInDarkTheme()
            val chosenLogin = Accounts.loginTheme.value
            val themeId = if (signedInNow) AppState.themeId
            else if (chosenLogin.isNotEmpty()) chosenLogin
            else if (systemDark) "noir" else "paper"
            val styleId = styleById(if (signedInNow) AppState.uiStyle else Accounts.loginStyle.value).id
            val darkBackground = styleId == "cyber" || themeById(themeId).bg.luminance() < 0.5f
            LaunchedEffect(themeId, styleId) {
                val transparent = android.graphics.Color.TRANSPARENT
                if (darkBackground) {
                    this@MainActivity.enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.dark(transparent),
                        navigationBarStyle = SystemBarStyle.dark(transparent)
                    )
                } else {
                    this@MainActivity.enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.light(transparent, transparent),
                        navigationBarStyle = SystemBarStyle.light(transparent, transparent)
                    )
                }
            }
            CrackedTheme(themeId, styleId) {
                GlassRoot {
                    CrackedApp(openDailyRequest) { openDailyRequest = false }
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        if (intent.getBooleanExtra(Notify.EXTRA_DAILY, false)) openDailyRequest = true
    }
}

sealed class Nav {
    /** The three dock tabs live here: CODE, STUDENT, SETTINGS. */
    data object Root : Nav()
    data object LearnMenu : Nav()
    data class CourseHub(val id: String) : Nav()
    data class Lessons(val id: String) : Nav()
    data class LessonView(val id: String, val li: Int) : Nav()
    data class Problems(val id: String) : Nav()
    data class Practice(val id: String, val li: Int) : Nav()
    data class Exam(val id: String) : Nav()
    data object Daily : Nav()
    data object Compiler : Nav()
    data object Handwriting : Nav()
    data object CoverPage : Nav()
    data object Certificates : Nav()
    data object Settings : Nav()
    data object AiService : Nav()
    data object Syllabus : Nav()
    data object Profile : Nav()
    data object SyllabusNew : Nav()
    data object LayoutEditor : Nav()
    data object UiStyle : Nav()
}

private data class View(val nav: Nav, val tab: Int)

@Composable
fun CrackedApp(openDaily: Boolean, consumeDaily: () -> Unit) {
    val stack = remember { mutableStateListOf<Nav>(Nav.Root) }
    var tab by remember { mutableIntStateOf(0) }
    val go: (Nav) -> Unit = { stack.add(it) }
    val back: () -> Unit = { if (stack.size > 1) stack.removeAt(stack.lastIndex) }
    val signedIn = Accounts.activeId.value != null
    val hasProfile = signedIn && AppState.hasProfile()
    val appCtx = androidx.compose.ui.platform.LocalContext.current
    LaunchedEffect(signedIn) {
        stack.clear()
        stack.add(Nav.Root)
        tab = 0
        if (signedIn) {
            if (AppState.notifyOn) Notify.schedule(appCtx) else Notify.cancel(appCtx)
        }
    }
    val p = LocalPalette.current

    BackHandler(enabled = hasProfile && (stack.size > 1 || tab != 0)) {
        if (stack.size > 1) back() else tab = 0
    }

    LaunchedEffect(openDaily, hasProfile) {
        if (openDaily && hasProfile) {
            if (stack.last() != Nav.Daily) stack.add(Nav.Daily)
            consumeDaily()
        }
    }

    // Fluid hand-over between the picker and the app (login, profile switch, sign-out).
    androidx.compose.animation.AnimatedContent(
        targetState = hasProfile,
        transitionSpec = {
            (androidx.compose.animation.fadeIn(tween(520, delayMillis = 140)) +
                androidx.compose.animation.scaleIn(
                    initialScale = 0.93f,
                    animationSpec = tween(620, easing = androidx.compose.animation.core.FastOutSlowInEasing)
                )) togetherWith
                (androidx.compose.animation.fadeOut(tween(240)) +
                    androidx.compose.animation.scaleOut(targetScale = 1.05f, animationSpec = tween(260)))
        },
        label = "entrance"
    ) { inApp ->
    if (!inApp) {
        ProfilePickerScreen()
    } else {
        // A short settle-in on every entry, including a normal app start where nothing is swapped.
        val enter = remember { androidx.compose.animation.core.Animatable(0f) }
        LaunchedEffect(Unit) {
            enter.animateTo(1f, tween(750, easing = androidx.compose.animation.core.FastOutSlowInEasing))
        }
        val density = androidx.compose.ui.platform.LocalDensity.current
        Column(
            Modifier
                .fillMaxSize()
                .then(if (LocalGlassScene.current != null) Modifier else Modifier.background(p.bg))
                .systemBarsPadding()
                .imePadding()
        ) {
            Box(
                Modifier
                    .weight(1f)
                    .graphicsLayer {
                        alpha = 0.2f + 0.8f * enter.value
                        translationY = (1f - enter.value) * 28f * density.density
                    }
            ) {
                val current = stack.last()
                val view = View(current, if (current == Nav.Root) tab else -1)
                AnimatedContent(
                    targetState = view,
                    transitionSpec = {
                        (fadeIn(tween(240)) + slideInVertically(tween(240)) { it / 14 }) togetherWith
                            fadeOut(tween(120))
                    },
                    label = "screens"
                ) { v ->
                    // Tapping the picture or name opens the profile, but only on the three main tabs.
                    val openProfile: (() -> Unit)? = if (v.nav == Nav.Root) ({ go(Nav.Profile) }) else null
                    CompositionLocalProvider(LocalOpenProfile provides openProfile) {
                    when (val s = v.nav) {
                        Nav.Root -> when (v.tab) {
                            0 -> CodeHome(go)
                            1 -> StudentHome(go)
                            else -> SettingsScreen(null, { go(Nav.AiService) }, { go(Nav.LayoutEditor) }, { go(Nav.UiStyle) })
                        }
                        Nav.LearnMenu -> LearnMenuScreen(go, back)
                        is Nav.CourseHub -> CourseHubScreen(s.id, go, back)
                        is Nav.Lessons -> LessonsScreen(s.id, go, back)
                        is Nav.LessonView -> LessonViewScreen(s.id, s.li, go, back)
                        is Nav.Problems -> ProblemsScreen(s.id, go, back)
                        is Nav.Practice -> PracticeScreen(s.id, s.li, back)
                        is Nav.Exam -> ExamScreen(s.id, go, back)
                        Nav.Daily -> DailyScreen(back)
                        Nav.Compiler -> CompilerScreen(back)
                        Nav.Handwriting -> HandwritingScreen(go, back)
                        Nav.CoverPage -> CoverPageScreen(back)
                        Nav.Certificates -> CertificatesScreen(back)
                        Nav.Settings -> SettingsScreen(back, { go(Nav.AiService) }, { go(Nav.LayoutEditor) }, { go(Nav.UiStyle) })
                        Nav.AiService -> AiServiceScreen(back)
                        Nav.Syllabus -> SyllabusScreen(go, back)
                        Nav.Profile -> ProfileScreen(back)
                        Nav.SyllabusNew -> SyllabusBuilderScreen(go, back)
                        Nav.LayoutEditor -> LayoutEditorScreen(back)
                        Nav.UiStyle -> UiStyleScreen(back)
                    }
                    }
                }
            }
            if (stack.size == 1) {
                Box(
                    Modifier.graphicsLayer {
                        alpha = enter.value
                        translationY = (1f - enter.value) * 70f * density.density
                    }
                ) { Dock(tab) { tab = it } }
            }
        }
    }
    }
}
