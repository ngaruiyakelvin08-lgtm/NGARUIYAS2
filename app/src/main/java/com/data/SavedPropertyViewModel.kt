package com.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SavedPropertyViewModel(
    private val repository: SavedPropertyRepository =
        SavedPropertyRepository()
) : ViewModel() {

    private val _savedPropertyIds =
        MutableStateFlow<List<String>>(emptyList())

    val savedPropertyIds: StateFlow<List<String>> =
        _savedPropertyIds.asStateFlow()

    private val _isLoading =
        MutableStateFlow(false)

    val isLoading: StateFlow<Boolean> =
        _isLoading.asStateFlow()

    private val _error =
        MutableStateFlow<String?>(null)

    val error: StateFlow<String?> =
        _error.asStateFlow()

    // =====================================================
    // LOAD SAVED IDS
    // =====================================================

    fun loadSavedProperties() {

        viewModelScope.launch {

            _isLoading.value = true
            _error.value = null

            repository
                .getSavedPropertyIds()
                .onSuccess { ids ->
                    _savedPropertyIds.value = ids
                }
                .onFailure { exception ->
                    _error.value =
                        exception.localizedMessage
                            ?: "Unable to load saved properties."
                }

            _isLoading.value = false
        }
    }

    // =====================================================
    // SAVE
    // =====================================================

    fun saveProperty(
        propertyId: String,
        onComplete: (Result<Unit>) -> Unit = {}
    ) {

        viewModelScope.launch {

            val result =
                repository.saveProperty(propertyId)

            result
                .onSuccess {
                    loadSavedProperties()
                }
                .onFailure { exception ->
                    _error.value =
                        exception.localizedMessage
                            ?: "Unable to save property."
                }

            onComplete(result)
        }
    }

    // =====================================================
    // REMOVE
    // =====================================================

    fun removeProperty(
        propertyId: String,
        onComplete: (Result<Unit>) -> Unit = {}
    ) {

        viewModelScope.launch {

            val result =
                repository.removeProperty(propertyId)

            result
                .onSuccess {
                    loadSavedProperties()
                }
                .onFailure { exception ->
                    _error.value =
                        exception.localizedMessage
                            ?: "Unable to remove property."
                }

            onComplete(result)
        }
    }

    // =====================================================
    // CHECK ONE PROPERTY
    // =====================================================

    fun checkIfSaved(
        propertyId: String,
        onResult: (Boolean) -> Unit
    ) {

        viewModelScope.launch {

            repository
                .isPropertySaved(propertyId)
                .onSuccess { saved ->
                    onResult(saved)
                }
                .onFailure { exception ->
                    _error.value =
                        exception.localizedMessage
                            ?: "Unable to check saved property."
                }
        }
    }

    // =====================================================
    // CLEAR ERROR
    // =====================================================

    fun clearError() {
        _error.value = null
    }
}