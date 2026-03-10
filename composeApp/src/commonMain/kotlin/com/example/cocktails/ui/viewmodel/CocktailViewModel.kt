package com.example.cocktails.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cocktails.data.model.Cocktail
import com.example.cocktails.data.repository.CocktailRepository
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class CocktailUiState(
    val cocktails: List<Cocktail> = emptyList(),
    val filteredCocktails: List<Cocktail> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

@OptIn(FlowPreview::class)
class CocktailViewModel(
    private val repository: CocktailRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CocktailUiState())
    val uiState: StateFlow<CocktailUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")

    init {
        loadCocktails("margarita")

        viewModelScope.launch {
            _searchQuery
                .debounce(300)
                .collectLatest { query ->
                    filterCocktails(query)
                }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun loadCocktails(apiQuery: String = "margarita") {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            repository.searchCocktails(apiQuery)
                .onSuccess { cocktails ->
                    _uiState.update {
                        it.copy(
                            cocktails = cocktails,
                            filteredCocktails = cocktails,
                            isLoading = false,
                        )
                    }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Unknown error",
                        )
                    }
                }
        }
    }

    //filters list by name
    private fun filterCocktails(query: String) {
        _uiState.update { state ->
            val filtered = if (query.isBlank()) {
                state.cocktails
            } else {
                state.cocktails.filter {
                    it.name.contains(query, ignoreCase = true)
                }
            }
            state.copy(filteredCocktails = filtered)
        }
    }
}
