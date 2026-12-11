package com.outhebuilder.talkativebible

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.outhebuilder.talkativebible.ui.TalkativeBibleApp
import com.outhebuilder.talkativebible.ui.theme.TalkativeBibleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { TalkativeBibleTheme { TalkativeBibleApp() } }
    }
}
