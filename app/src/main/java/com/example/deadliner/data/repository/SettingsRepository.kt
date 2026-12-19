package com.example.deadliner.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.map

class SettingsRepository(private val store: DataStore<Preferences>) {
    private val sortKey = booleanPreferencesKey("sort_alphabetically")
    val sortAlphabetically = store.data.map { it[sortKey] ?: false }

    suspend fun setSortAlphabetically(enabled: Boolean) {
        store.edit { it[sortKey] = enabled }
    }
}
