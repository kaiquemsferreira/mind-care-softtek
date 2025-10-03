package com.softtek.mindcareapp.data.prefs

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.first
import java.util.UUID

private val Context.dataStore by preferencesDataStore(name = "anon_prefs")

@Singleton
class AnonIdStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        private val ANON_ID_KEY = stringPreferencesKey("anon_id")
    }

    suspend fun getOrCreate(): String {
        val prefs = context.dataStore.data.first()
        val existing = prefs[ANON_ID_KEY]
        if (existing != null) return existing

        val newId = UUID.randomUUID().toString()
        context.dataStore.edit { it[ANON_ID_KEY] = newId }
        return newId
    }
}

