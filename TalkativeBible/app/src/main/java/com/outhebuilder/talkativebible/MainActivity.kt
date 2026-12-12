package com.example.talkativebible

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TalkativeBibleScreen()
                }
            }
        }
    }
}

@Composable
private fun TalkativeBibleScreen() {
    val context = LocalContext.current
    var isSpeaking by remember { mutableStateOf(false) }

    val passageTitle = remember { "Genesis 1:1–3" }
    val passageText = remember {
        "God began creating the heavens and the earth, calling light into being across the darkness."
    }

    val bookmarkStore = remember(context) { BookmarkStore(context) }
    var isBookmarked by remember(passageTitle) {
        mutableStateOf(bookmarkStore.isBookmarked(passageTitle))
    }

    val ttsReader = remember(context) {
        TtsReader(context) { speaking ->
            isSpeaking = speaking
        }
    }

    DisposableEffect(ttsReader) {
        onDispose {
            ttsReader.release()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "TalkativeBible",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = passageTitle,
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            text = passageText,
            style = MaterialTheme.typography.bodyLarge
        )
        if (isBookmarked) {
            Text(
                text = "Saved in bookmarks",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = { ttsReader.speak("$passageTitle. $passageText") },
                modifier = Modifier.weight(1f)
            ) {
                Text(if (isSpeaking) "Reading..." else "Read Aloud")
            }
            OutlinedButton(
                onClick = { ttsReader.stop() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Stop")
            }
        }
        OutlinedButton(
            onClick = { isBookmarked = bookmarkStore.toggleBookmark(passageTitle) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isBookmarked) "Bookmarked" else "Bookmark Passage")
        }
    }
}
