package com.outhebuilder.talkativebible.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.outhebuilder.talkativebible.audio.BibleSpeaker
import com.outhebuilder.talkativebible.data.sampleDevotions
import com.outhebuilder.talkativebible.data.rosaryMysteries

private val Navy = Color(0xFF14243A)
private val Gold = Color(0xFFC9A45C)
private val Cream = Color(0xFFF7F3EA)

private val sections = listOf(
    "Daily Devotion", "Talking Bible", "Daily Gospel", "Bible Reading Plans",
    "Daily Rosary", "Angelo's Prayer", "3 O'clock Prayer", "Bible Trivia",
    "Bookmarks", "Community", "Reading History", "Settings"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TalkativeBibleApp() {
    var selected by remember { mutableStateOf("Home") }
    var language by remember { mutableStateOf("English") }
    var saved by remember { mutableStateOf(setOf<String>()) }
    val context = LocalContext.current
    val speaker = remember { BibleSpeaker(context) }

    Scaffold(
        containerColor = Cream,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Talkative Bible", fontWeight = FontWeight.Bold, color = Navy) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Cream),
                actions = { IconButton(onClick = { selected = "Settings" }) { Icon(Icons.Default.Settings, null, tint = Navy) } }
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                listOf("Home", "Bible", "Prayers", "Community").forEach { item ->
                    NavigationBarItem(
                        selected = selected == item, onClick = { selected = item },
                        icon = { Icon(when(item) {
                            "Bible" -> Icons.Default.MenuBook
                            "Prayers" -> Icons.Default.Favorite
                            "Community" -> Icons.Default.Groups
                            else -> Icons.Default.Home
                        }, null) }, label = { Text(item) }
                    )
                }
            }
        }
    ) { padding ->
        when(selected) {
            "Home" -> HomeScreen(padding, onOpen = { selected = it })
            "Bible" -> BibleScreen(padding, language, { language = it }, speaker)
            "Prayers" -> PrayerScreen(padding, speaker)
            "Daily Devotion" -> DevotionScreen(padding, saved, { saved = if(it in saved) saved - it else saved + it }, speaker)
            "Talking Bible" -> BibleScreen(padding, language, { language = it }, speaker)
            "Daily Gospel" -> ContentScreen(padding, "Daily Gospel", "Read and listen to the Gospel of the day, followed by a short Catholic reflection.", speaker)
            "Bible Reading Plans" -> SimpleScreen(padding, "Reading Plans", "Choose a guided reading plan and track your daily progress.")
            "Daily Rosary" -> RosaryScreen(padding, speaker)
            "Angelo's Prayer" -> ContentScreen(padding, "Angelo's Prayer", "A dedicated prayer page with spoken narration and configurable reminder settings.", speaker)
            "3 O'clock Prayer" -> ContentScreen(padding, "3 O'clock Prayer", "A dedicated prayer page with spoken narration and configurable reminder settings.", speaker)
            "Bible Trivia" -> TriviaScreen(padding)
            "Bookmarks" -> SimpleScreen(padding, "Bookmarks", if(saved.isEmpty()) "Your saved devotions will appear here." else saved.joinToString("\n"))
            "Community" -> SimpleScreen(padding, "Community", "Community features will be connected to moderated accounts and cloud storage.")
            "Reading History" -> SimpleScreen(padding, "Reading History", "Your reading history will be tracked on this device.")
            "Settings" -> SettingsScreen(padding, language, { language = it })
            else -> HomeScreen(padding, onOpen = { selected = it })
        }
    }
    DisposableEffect(Unit) { onDispose { speaker.close() } }
}

@Composable
private fun HomeScreen(padding: PaddingValues, onOpen: (String)->Unit) {
    LazyColumn(Modifier.padding(padding).fillMaxSize().padding(horizontal=18.dp), verticalArrangement=Arrangement.spacedBy(12.dp)) {
        item {
            Column(Modifier.fillMaxWidth().background(Navy, RoundedCornerShape(24.dp)).padding(22.dp)) {
                Text("GROW CLOSER TO GOD", color=Gold, style=MaterialTheme.typography.labelMedium, fontWeight=FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("A daily journey through Scripture and prayer.", color=Color.White, style=MaterialTheme.typography.headlineSmall, fontWeight=FontWeight.Bold)
                Spacer(Modifier.height(14.dp))
                Button(onClick={onOpen("Daily Devotion")}, colors=ButtonDefaults.buttonColors(containerColor=Gold, contentColor=Navy)) {
                    Text("Read today's devotion")
                }
            }
        }
        item { Text("Explore", style=MaterialTheme.typography.titleLarge, color=Navy, fontWeight=FontWeight.Bold) }
        items(sections) { section ->
            Card(Modifier.fillMaxWidth().clickable { onOpen(section) }, shape=RoundedCornerShape(16.dp), colors=CardDefaults.cardColors(containerColor=Color.White)) {
                Row(Modifier.padding(16.dp), verticalAlignment=Alignment.CenterVertically) {
                    Icon(Icons.Default.AutoStories, null, tint=Gold)
                    Spacer(Modifier.width(14.dp))
                    Text(section, Modifier.weight(1f), color=Navy, fontWeight=FontWeight.SemiBold)
                    Icon(Icons.Default.ChevronRight, null, tint=Navy)
                }
            }
        }
    }
}

@Composable
private fun DevotionScreen(padding: PaddingValues, saved:Set<String>, onSave:(String)->Unit, speaker:BibleSpeaker) {
    LazyColumn(Modifier.padding(padding).fillMaxSize().padding(18.dp), verticalArrangement=Arrangement.spacedBy(14.dp)) {
        item { Text("Daily Devotions", style=MaterialTheme.typography.headlineSmall, color=Navy, fontWeight=FontWeight.Bold) }
        items(sampleDevotions) { d ->
            Card(colors=CardDefaults.cardColors(containerColor=Color.White), shape=RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(18.dp)) {
                    Text(d.title, style=MaterialTheme.typography.titleLarge, color=Navy, fontWeight=FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("“${d.verse}”", style=MaterialTheme.typography.bodyLarge, color=Navy)
                    Text(d.reference, color=Gold, fontWeight=FontWeight.Bold)
                    Spacer(Modifier.height(10.dp))
                    Text(d.reflection, color=Color.DarkGray)
                    Row(verticalAlignment=Alignment.CenterVertically) {
                        TextButton(onClick={speaker.speak("${d.title}. ${d.verse}. ${d.reflection}")}) { Icon(Icons.Default.VolumeUp,null); Text(" Listen") }
                        TextButton(onClick={onSave(d.title)}) { Icon(if(d.title in saved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,null); Text(if(d.title in saved) " Saved" else " Save") }
                    }
                }
            }
        }
    }
}

@Composable
private fun BibleScreen(padding:PaddingValues, language:String, onLanguage:(String)->Unit, speaker:BibleSpeaker) {
    Column(Modifier.padding(padding).fillMaxSize().padding(18.dp), verticalArrangement=Arrangement.spacedBy(14.dp)) {
        Text("Talking Bible", style=MaterialTheme.typography.headlineSmall, color=Navy, fontWeight=FontWeight.Bold)
        Text("Choose a reading language", color=Color.DarkGray)
        var expanded by remember { mutableStateOf(false) }
        Box {
            OutlinedButton(onClick={expanded=true}) { Text(language); Icon(Icons.Default.ArrowDropDown,null) }
            DropdownMenu(expanded, onDismissRequest={expanded=false}) {
                listOf("English","Latin","Tagalog","Cebuano").forEach { lang -> DropdownMenuItem(text={Text(lang)}, onClick={ onLanguage(lang); expanded=false }) }
            }
        }
        Card(colors=CardDefaults.cardColors(containerColor=Color.White)) {
            Column(Modifier.padding(18.dp)) {
                Text("Sample Scripture", color=Gold, fontWeight=FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("“The Lord is my shepherd; I shall not want.”", style=MaterialTheme.typography.titleLarge, color=Navy)
                Text("Psalm 23:1", color=Color.Gray)
                Spacer(Modifier.height(12.dp))
                Button(onClick={speaker.speak("The Lord is my shepherd; I shall not want.", when(language) {
                    "Latin" -> "la"; "Tagalog" -> "tl"; "Cebuano" -> "ceb"; else -> "en"
                })}, colors=ButtonDefaults.buttonColors(containerColor=Navy)) {
                    Icon(Icons.Default.PlayArrow,null); Text("  Play narration")
                }
            }
        }
        Text("The full Douay-Rheims text and properly licensed additional translations will be integrated in the content phase.", color=Color.Gray)
    }
}

@Composable
private fun PrayerScreen(padding:PaddingValues, speaker:BibleSpeaker) {
    val prayers = listOf("Daily Rosary","Angelo's Prayer","3 O'clock Prayer")
    LazyColumn(Modifier.padding(padding).fillMaxSize().padding(18.dp), verticalArrangement=Arrangement.spacedBy(12.dp)) {
        item { Text("Prayer Center", style=MaterialTheme.typography.headlineSmall, color=Navy, fontWeight=FontWeight.Bold) }
        items(prayers) { p ->
            Card(colors=CardDefaults.cardColors(containerColor=Color.White)) {
                Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment=Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) { Text(p, color=Navy, fontWeight=FontWeight.Bold); Text("Listen and pray at your own pace.", color=Color.Gray) }
                    IconButton(onClick={speaker.speak("$p. Let us pray.")}) { Icon(Icons.Default.PlayCircle, null, tint=Gold) }
                }
            }
        }
    }
}

@Composable
private fun RosaryScreen(padding:PaddingValues, speaker:BibleSpeaker) {
    var mystery by remember { mutableStateOf(rosaryMysteries.first()) }
    Column(Modifier.padding(padding).fillMaxSize().padding(18.dp), verticalArrangement=Arrangement.spacedBy(12.dp)) {
        Text("Daily Rosary", style=MaterialTheme.typography.headlineSmall, color=Navy, fontWeight=FontWeight.Bold)
        rosaryMysteries.forEach { item ->
            FilterChip(selected=mystery==item, onClick={mystery=item}, label={Text(item)})
        }
        Text("Selected: $mystery", color=Navy, fontWeight=FontWeight.Bold)
        Text("Rosary guide with opening prayers, five decades, mysteries and closing prayers.")
        Button(onClick={speaker.speak("In the name of the Father, and of the Son, and of the Holy Spirit. Amen.")}) { Icon(Icons.Default.PlayArrow,null); Text("  Play opening prayer") }
    }
}

@Composable
private fun ContentScreen(padding:PaddingValues, title:String, description:String, speaker:BibleSpeaker) {
    Column(Modifier.padding(padding).fillMaxSize().padding(20.dp), verticalArrangement=Arrangement.spacedBy(14.dp)) {
        Text(title, style=MaterialTheme.typography.headlineSmall, color=Navy, fontWeight=FontWeight.Bold)
        Text(description, color=Color.DarkGray)
        Button(onClick={speaker.speak("$title. $description")}) { Icon(Icons.Default.VolumeUp,null); Text("  Listen") }
        Text("Reminder scheduling and full approved prayer text are part of the next implementation phase.", color=Color.Gray)
    }
}

@Composable
private fun TriviaScreen(padding:PaddingValues) {
    var answer by remember { mutableStateOf<String?>(null) }
    Column(Modifier.padding(padding).fillMaxSize().padding(20.dp), verticalArrangement=Arrangement.spacedBy(12.dp)) {
        Text("Bible Trivia", style=MaterialTheme.typography.headlineSmall, color=Navy, fontWeight=FontWeight.Bold)
        Text("Who built the ark?")
        listOf("Moses","Noah","Abraham","David").forEach { option ->
            OutlinedButton(onClick={answer=option}, modifier=Modifier.fillMaxWidth()) { Text(option) }
        }
        answer?.let { Text(if(it=="Noah") "Correct!" else "Try again. The answer is Noah.", color=if(it=="Noah") Color(0xFF287A4B) else Color.Red) }
    }
}

@Composable
private fun SettingsScreen(padding:PaddingValues, language:String, onLanguage:(String)->Unit) {
    Column(Modifier.padding(padding).fillMaxSize().padding(20.dp), verticalArrangement=Arrangement.spacedBy(12.dp)) {
        Text("Settings", style=MaterialTheme.typography.headlineSmall, color=Navy, fontWeight=FontWeight.Bold)
        Text("Default display language")
        listOf("English","Latin","Tagalog","Cebuano").forEach { lang ->
            Row(verticalAlignment=Alignment.CenterVertically) {
                RadioButton(selected=language==lang, onClick={onLanguage(lang)})
                Text(lang)
            }
        }
        Text("Voice, notification schedules, offline downloads, account and accessibility settings will be expanded in later phases.", color=Color.Gray)
    }
}

@Composable
private fun SimpleScreen(padding:PaddingValues, title:String, description:String) {
    Column(Modifier.padding(padding).fillMaxSize().padding(20.dp), verticalArrangement=Arrangement.spacedBy(12.dp)) {
        Text(title, style=MaterialTheme.typography.headlineSmall, color=Navy, fontWeight=FontWeight.Bold)
        Text(description, color=Color.DarkGray)
    }
}
