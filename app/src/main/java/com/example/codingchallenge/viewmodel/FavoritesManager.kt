package com.example.codingchallenge.viewmodel

import android.content.Context
import androidx.core.content.edit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object FavoritesManager {
    private const val PREFS_NAME = "favorites"

    private val _favorites = MutableStateFlow<Set<String>>(emptySet())
    val favorites: StateFlow<Set<String>> = _favorites

    fun loadFavorites(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        _favorites.value = prefs.all.keys
    }

    fun isFavorite(id: String): Boolean {
        return _favorites.value.contains(id)
    }

    fun addFavorite(context: Context, id: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit { putBoolean(id, true) }
        _favorites.value = _favorites.value + id
    }

    fun removeFavorite(context: Context, id: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit { remove(id) }
        _favorites.value = _favorites.value - id
    }
}
