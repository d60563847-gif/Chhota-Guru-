package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import java.util.Locale

class SpeechHelper(
    context: Context,
    private val onSpeakingChanged: (Boolean) -> Unit,
) {
    private var tts: TextToSpeech? = null
    private var ready = false

    init {
        runCatching {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    val indianEnglish = Locale("en", "IN")
                    val result = tts?.setLanguage(indianEnglish)
                    if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                        tts?.setLanguage(Locale.US)
                    }
                    tts?.setSpeechRate(0.88f)
                    tts?.setPitch(1.12f)
                    tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) = onSpeakingChanged(true)
                        override fun onDone(utteranceId: String?) = onSpeakingChanged(false)
                        @Deprecated("Deprecated in Java")
                        override fun onError(utteranceId: String?) = onSpeakingChanged(false)
                    })
                    ready = true
                }
            }
        }
    }

    fun speak(text: String) {
        if (!ready) return
        runCatching {
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "guru_${System.currentTimeMillis()}")
        }
    }

    fun stop() {
        runCatching { tts?.stop() }
        onSpeakingChanged(false)
    }

    fun shutdown() {
        runCatching {
            tts?.stop()
            tts?.shutdown()
        }
        tts = null
        ready = false
    }
}
