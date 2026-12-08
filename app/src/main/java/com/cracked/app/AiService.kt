package com.cracked.app

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

/** One AI company (or a custom server) the app can talk to. */
class AiProvider(
    val id: String,
    val label: String,
    val defaultModel: String,
    val modelHints: List<String>,
    val keyPage: String,
    val keyNote: String
)

object AiProviders {
    val all = listOf(
        AiProvider(
            "anthropic", "Anthropic (Claude)", "claude-sonnet-5-5",
            listOf("claude-sonnet-5-5", "claude-haiku-5-5", "claude-opus-5-5"),
            "https://console.anthropic.com/settings/keys",
            "Paid. Add a few dollars of credit in the console first."
        ),
        AiProvider(
            "openai", "OpenAI (ChatGPT)", "gpt-4o",
            listOf("gpt-4o", "gpt-4o-mini", "gpt-4.1"),
            "https://platform.openai.com/api-keys",
            "Paid. A ChatGPT subscription does not include API credit."
        ),
        AiProvider(
            "gemini", "Google Gemini", "gemini-2.5-flash",
            listOf("gemini-2.5-flash", "gemini-2.5-pro", "gemini-2.0-flash"),
            "https://aistudio.google.com/apikey",
            "Has a free tier, so it is the easiest way to start."
        ),
        AiProvider(
            "custom", "Other (OpenAI-compatible)", "",
            emptyList(),
            "",
            "Works with OpenRouter, Groq, DeepSeek, Mistral, Ollama and similar. Enter its address and model name."
        )
    )

    fun byId(id: String): AiProvider = all.firstOrNull { it.id == id } ?: all[0]
}

@Composable
fun AiServiceScreen(back: () -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()

    var providerId by remember { mutableStateOf(AppState.aiProvider) }
    val provider = AiProviders.byId(providerId)

    var key by remember(providerId) { mutableStateOf(AppState.aiKeys[providerId] ?: "") }
    var model by remember(providerId) {
        mutableStateOf(AppState.aiModels[providerId] ?: provider.defaultModel)
    }
    var baseUrl by remember { mutableStateOf(AppState.aiBaseUrl) }
    var status by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }

    fun commit() {
        AppState.aiProvider = providerId
        AppState.aiKeys[providerId] = key.trim()
        AppState.aiModels[providerId] = model.trim().ifEmpty { provider.defaultModel }
        AppState.aiBaseUrl = baseUrl.trim()
        AppState.saveSettings()
    }

    ScreenFrame("AI SERVICE", back) {
        BText(
            "AI unlocks the handwriting solver and the certificate line. " +
                "Pick a provider, set its model and paste your key. The key stays on this phone " +
                "and is sent only to the provider you choose.",
            13.sp, FontWeight.Normal
        )

        SectionLabel("1  provider")
        Row(
            Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AiProviders.all.forEach { pr ->
                Chip(pr.label, pr.id == providerId) {
                    providerId = pr.id
                    status = ""
                }
            }
        }
        BText(provider.keyNote, 12.sp, FontWeight.Normal)

        if (providerId == "custom") {
            SectionLabel("2  server address")
            BrutalField(
                baseUrl, { baseUrl = it }, label = "base url",
                hint = "e.g. https://openrouter.ai/api/v1", singleLine = true
            )
        }

        SectionLabel(if (providerId == "custom") "3  model" else "2  model")
        BrutalField(model, { model = it }, label = "model name", singleLine = true)
        if (provider.modelHints.isNotEmpty()) {
            Row(
                Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                provider.modelHints.forEach { m -> Chip(m, m == model.trim()) { model = m } }
            }
        }

        SectionLabel(if (providerId == "custom") "4  api key" else "3  api key")
        BrutalField(key, { key = it }, label = "${provider.label} api key", singleLine = true, password = true)
        if (provider.keyPage.isNotEmpty()) {
            BrutalButton("GET A KEY", filled = false) {
                try {
                    ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(provider.keyPage)))
                } catch (e: Exception) {
                    status = "No browser found."
                }
            }
        }

        BrutalButton("SAVE AND USE THIS SERVICE") {
            commit()
            status = if (AppState.aiReady) "Saved. ${provider.label} is now active." else "Saved, but the key or address is still empty."
        }
        BrutalButton(if (busy) "TESTING..." else "TEST CONNECTION", filled = false, enabled = !busy) {
            commit()
            scope.launch {
                busy = true
                status = "Contacting ${provider.label}..."
                status = try {
                    val reply = Ai.test()
                    "Connected. Reply: ${reply.take(40)}"
                } catch (e: Exception) {
                    "Failed: ${e.message}"
                }
                busy = false
            }
        }

        if (status.isNotEmpty()) BText(status, 13.sp, FontWeight.Black)
        BText(
            "Active now: " + (if (AppState.aiReady) AiProviders.byId(AppState.aiProvider).label else "none"),
            12.sp, FontWeight.Bold
        )
    }
}
