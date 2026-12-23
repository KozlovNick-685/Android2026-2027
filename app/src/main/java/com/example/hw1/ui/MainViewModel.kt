package com.example.hw1.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.hw1.data.Item
import com.example.hw1.data.ItemsRepository
import com.example.hw1.data.UserPreferences
import com.example.hw1.domain.SortItemsUseCase
import com.example.hw1.domain.SortType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MainUiState(
    val onboardingDone: Boolean? = null,
    val sortType: SortType = SortType.ALPHABET,
    val items: List<Item> = emptyList()
)

class MainViewModel(
    private val prefs: UserPreferences,
    private val repo: ItemsRepository = ItemsRepository(),
    private val sortUseCase: SortItemsUseCase = SortItemsUseCase()
) : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            prefs.onboardingDone.collect { done ->
                _uiState.value = _uiState.value.copy(onboardingDone = done)
            }
        }
        viewModelScope.launch {
            prefs.sortType.collect { type ->
                val sort = SortType.fromString(type)
                _uiState.value = _uiState.value.copy(
                    sortType = sort,
                    items = sortUseCase(repo.getItems(), sort)
                )
            }
        }
    }

    fun completeOnboarding() {
        viewModelScope.launch { prefs.setOnboardingDone(true) }
    }

    fun changeSortType(type: SortType) {
        viewModelScope.launch { prefs.setSortType(type.name) }
    }
}