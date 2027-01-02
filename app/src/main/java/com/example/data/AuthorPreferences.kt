package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.authorDataStore by preferencesDataStore(name = "waveweaver_author")

data class AuthorProfile(
    val signedIn: Boolean = false,
    val displayName: String = "",
    val email: String = ""
)

class AuthorPreferences(private val context: Context) {

    private val keySignedIn = booleanPreferencesKey("signed_in")
    private val keyDisplayName = stringPreferencesKey("display_name")
    private val keyEmail = stringPreferencesKey("email")

    val profile: Flow<AuthorProfile> = context.authorDataStore.data.map { prefs ->
        AuthorProfile(
            signedIn = prefs[keySignedIn] ?: false,
            displayName = prefs[keyDisplayName] ?: "",
            email = prefs[keyEmail] ?: ""
        )
    }

    suspend fun signIn(displayName: String, email: String) {
        context.authorDataStore.edit { prefs ->
            prefs[keySignedIn] = true
            prefs[keyDisplayName] = displayName.trim().ifBlank { "WaveWeaver author" }
            prefs[keyEmail] = email.trim()
        }
    }

    suspend fun signOut() {
        context.authorDataStore.edit { prefs ->
            prefs[keySignedIn] = false
        }
    }
}
