package com.example.climax

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.climax.data.model.GeocodingResult
import com.example.climax.data.remote.GeocodingRetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class SearchState {
    object Idle : SearchState()
    object Loading : SearchState()
    data class Success(val results: List<GeocodingResult>) : SearchState()
    data class Error(val message: String) : SearchState()
}

class SearchViewModel : ViewModel() {

    private val _searchState = MutableStateFlow<SearchState>(SearchState.Idle)
    val searchState = _searchState.asStateFlow()

    fun searchCity(query: String) {
        if (query.isBlank()) {
            _searchState.value = SearchState.Idle
            return
        }

        viewModelScope.launch {
            _searchState.value = SearchState.Loading
            try {
                val response = GeocodingRetrofitInstance.api.searchCity(query)
                _searchState.value = SearchState.Success(response.results ?: emptyList())
            } catch (e: Exception) {
                _searchState.value = SearchState.Error(e.localizedMessage ?: "Search failed")
            }
        }
    }
}