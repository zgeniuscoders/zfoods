package cd.zgeniuscoders.zfoods.core.data.services

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import cd.zgeniuscoders.zfoods.core.domain.services.StorageService
import cd.zgeniuscoders.zfoods.core.utils.preferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DatastoreService(
    private val context: Context
) : StorageService {
    override suspend fun add(data: String, key: String) {
        val key = stringPreferencesKey(key)
        context.preferences.edit { settings ->
            settings[key] = data
        }
    }

    override suspend fun add(data: Boolean, key: String) {
        val key = booleanPreferencesKey(key)
        context.preferences.edit { settings ->
            settings[key] = data
        }
    }

    override suspend fun add(data: Int, key: String) {
        val key = intPreferencesKey(key)
        context.preferences.edit { settings ->
            settings[key] = data
        }
    }

    override suspend fun getString(key: String): Flow<String> {
        val key = stringPreferencesKey(key)
        val prefs: Flow<String> = context.preferences.data.map { prefs ->
            prefs[key] ?: ""
        }
        return prefs
    }

    override suspend fun getInt(key: String): Flow<Int> {
        val key = intPreferencesKey(key)
        val prefs: Flow<Int> = context.preferences.data.map { prefs ->
            prefs[key] ?: 0
        }
        return prefs
    }

    override suspend fun getBoolean(key: String): Flow<Boolean> {
        val key = booleanPreferencesKey(key)
        val prefs: Flow<Boolean> = context.preferences.data.map { prefs ->
            prefs[key] ?: false
        }
        return prefs
    }

    override suspend fun set(key: String, data: String) {
        val key = stringPreferencesKey(key)
        context.preferences.edit { settings ->
            settings[key] = data
        }
    }

    override suspend fun set(key: String, data: Boolean) {
        val key = booleanPreferencesKey(key)
        context.preferences.edit { settings ->
            settings[key] = data
        }
    }

    override suspend fun set(key: String, data: Int) {
        val key = intPreferencesKey(key)
        context.preferences.edit { settings ->
            settings[key] = data
        }
    }

    override suspend fun clear(key: String) {
        val key = booleanPreferencesKey(key)
        context.preferences.edit { settings ->
            settings[key] = false
        }
    }

}