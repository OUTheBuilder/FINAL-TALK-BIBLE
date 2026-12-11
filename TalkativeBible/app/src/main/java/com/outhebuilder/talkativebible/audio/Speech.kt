package com.outhebuilder.talkativebible.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class BibleSpeaker(context: Context) : TextToSpeech.OnInitListener {
    private var engine: TextToSpeech? = TextToSpeech(context.applicationContext, this)
    private var ready = false
    override fun onInit(status: Int) { ready = status == TextToSpeech.SUCCESS }
    fun speak(text: String, language: String = "en") {
        if (!ready) return
        val locale = when(language) {
            "la" -> Locale("la")
            "tl" -> Locale("fil")
            "ceb" -> Locale("ceb")
            else -> Locale.US
        }
        engine?.language = locale
        engine?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "talkative-${System.currentTimeMillis()}")
    }
    fun stop() { engine?.stop() }
    fun close() { engine?.stop(); engine?.shutdown(); engine = null }
}
