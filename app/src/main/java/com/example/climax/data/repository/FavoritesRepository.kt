package com.example.climax.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.climax.data.model.FavoriteCity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.favoritesDataStore by preferencesDataStore(name = "favorites_prefs")

class FavoritesRepository(private val context: Context) {

    private val FAVORITES_KEY = stringPreferencesKey("favorite_cities")

    private val ENTRY_DELIMITER = ";;"
    private val FIELD_DELIMITER = "::"

    val favorites: Flow<List<FavoriteCity>> = context.favoritesDataStore.data.map { prefs ->
        val raw = prefs[FAVORITES_KEY] ?: ""
        parseFavorites(raw)
    }

    suspend fun addFavorite(city: FavoriteCity) {
        context.favoritesDataStore.edit { prefs ->
            val current = prefs[FAVORITES_KEY] ?: ""
            val existing = parseFavorites(current).toMutableList()

            val alreadyExists = existing.any {
                it.name == city.name &&
                        it.latitude == city.latitude &&
                        it.longitude == city.longitude
            }

            if (!alreadyExists) {
                existing.add(city)
            }

            prefs[FAVORITES_KEY] = serializeFavorites(existing)
        }
    }

    suspend fun removeFavorite(city: FavoriteCity) {
        context.favoritesDataStore.edit { prefs ->
            val current = prefs[FAVORITES_KEY] ?: ""
            val existing = parseFavorites(current)

            val updated = existing.filterNot {
                it.name == city.name &&
                        it.latitude == city.latitude &&
                        it.longitude == city.longitude
            }

            prefs[FAVORITES_KEY] = serializeFavorites(updated)
        }
    }

    private fun serializeFavorites(cities: List<FavoriteCity>): String {
        return cities.joinToString(ENTRY_DELIMITER) { city ->
            listOf(
                city.name,
                city.country ?: "",
                city.latitude.toString(),
                city.longitude.toString()
            ).joinToString(FIELD_DELIMITER)
        }
    }

    private fun parseFavorites(raw: String): List<FavoriteCity> {
        if (raw.isBlank()) return emptyList()

        return raw.split(ENTRY_DELIMITER).mapNotNull { entry ->
            val parts = entry.split(FIELD_DELIMITER)
            if (parts.size != 4) return@mapNotNull null

            val lat = parts[2].toDoubleOrNull() ?: return@mapNotNull null
            val lon = parts[3].toDoubleOrNull() ?: return@mapNotNull null

            FavoriteCity(
                name = parts[0],
                country = parts[1].ifBlank { null },
                latitude = lat,
                longitude = lon
            )
        }
    }
}