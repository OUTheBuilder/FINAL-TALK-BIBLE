package com.example.talkativebible

import android.content.Context
import android.content.SharedPreferences

class BookmarkStore(context: Context) {
    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences("talkative_bible_bookmarks", Context.MODE_PRIVATE)

    fun isBookmarked(key: String): Boolean {
        return getSavedKeys().contains(key)
    }

    fun toggleBookmark(key: String): Boolean {
        val current = getSavedKeys().toMutableSet()
        val nowBookmarked = if (current.contains(key)) {
            current.remove(key)
            false
        } else {
            current.add(key)
            true
        }
        prefs.edit().putStringSet(KEY_BOOKMARKS, current).apply()
        return nowBookmarked
    }

    private fun getSavedKeys(): Set<String> {
        return prefs.getStringSet(KEY_BOOKMARKS, emptySet())?.toSet() ?: emptySet()
    }

    companion object {
        private const val KEY_BOOKMARKS = "saved_passages"
    }
}
