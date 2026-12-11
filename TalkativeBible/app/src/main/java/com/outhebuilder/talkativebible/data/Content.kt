package com.outhebuilder.talkativebible.data

data class Devotion(val title: String, val verse: String, val reference: String, val reflection: String)

val sampleDevotions = listOf(
    Devotion("Be still and trust", "Be still, and know that I am God.", "Psalm 46:10",
        "Make room for silence today. Bring your worries to God and take the next faithful step."),
    Devotion("Walk in the light", "Your word is a lamp unto my feet.", "Psalm 119:105",
        "Let Scripture guide one practical decision you make today."),
    Devotion("Love in action", "Let all your things be done with charity.", "1 Corinthians 16:14",
        "Choose one concrete act of patience, kindness, or forgiveness.")
)

val rosaryMysteries = listOf(
    "Joyful Mysteries", "Luminous Mysteries", "Sorrowful Mysteries", "Glorious Mysteries"
)
