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
import androidx.compose.runtime.*

class MainActivity : ComponentActivity() {

    private var openDailyRequest by mutableStateOf(false)

    private val notifPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppState.init(applicationContext)
        Notify.ensureChannel(this)
        if (AppState.notifyOn) Notify.schedule(this)
        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            notifPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
        openDailyRequest = intent?.getBooleanExtra(Notify.EXTRA_DAILY, false) == true

        setContent {
            val dark = AppState.dark
            LaunchedEffect(dark) {
                val transparent = android.graphics.Color.TRANSPARENT
                if (dark) {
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
            CrackedTheme(dark) {
                CrackedApp(openDailyRequest) { openDailyRequest = false }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        if (intent.getBooleanExtra(Notify.EXTRA_DAILY, false)) openDailyRequest = true
    }
}

sealed class Nav {
    data object Home : Nav()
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
    data object Certificates : Nav()
    data object Settings : Nav()
}

@Composable
fun CrackedApp(openDaily: Boolean, consumeDaily: () -> Unit) {
    val stack = remember { mutableStateListOf<Nav>(Nav.Home) }
    val go: (Nav) -> Unit = { stack.add(it) }
    val back: () -> Unit = { if (stack.size > 1) stack.removeAt(stack.lastIndex) }
    val hasProfile = AppState.hasProfile()

    BackHandler(enabled = hasProfile && stack.size > 1) { back() }

    LaunchedEffect(openDaily, hasProfile) {
        if (openDaily && hasProfile) {
            if (stack.last() != Nav.Daily) stack.add(Nav.Daily)
            consumeDaily()
        }
    }

    if (!hasProfile) {
        OnboardingScreen()
    } else {
        when (val s = stack.last()) {
            Nav.Home -> HomeScreen(go)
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
            Nav.Certificates -> CertificatesScreen(back)
            Nav.Settings -> SettingsScreen(back)
        }
    }
}
