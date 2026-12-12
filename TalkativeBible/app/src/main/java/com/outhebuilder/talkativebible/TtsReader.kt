package com.example.talkativebible

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class TtsReader(
    context: Context,
    private val onSpeakingStateChanged: (Boolean) -> Unit = {}
) {
    private var isReady = false
    private var pendingText: String? = null

    private val tts: TextToSpeech = TextToSpeech(context.applicationContext) { status ->
        if (status == TextToSpeech.SUCCESS) {
            val result = tts.setLanguage(Locale.getDefault())
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                tts.language = Locale.US
            }
            isReady = true
            pendingText?.let { text ->
                pendingText = null
                speak(text)
            }
        }
    }

    fun speak(text: String) {
        val cleaned = text.trim()
        if (cleaned.isEmpty()) return

        if (!isReady) {
            pendingText = cleaned
            return
        }

        tts.stop()
        tts.speak(cleaned, TextToSpeech.QUEUE_FLUSH, null, "passage_utterance")
        onSpeakingStateChanged(true)
    }

    fun stop() {
        pendingText = null
        if (isReady) {
            tts.stop()
        }
        onSpeakingStateChanged(false)
    }

    fun release() {
        pendingText = null
        tts.stop()
        tts.shutdown()
        onSpeakingStateChanged(false)
    }
}
