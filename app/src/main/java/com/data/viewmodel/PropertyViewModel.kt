package com.data.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.data.PropertyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import model.Property

class PropertyViewModel(
    private val repository: PropertyRepository =
        PropertyRepository()
) : ViewModel() {

    private val _properties =
        MutableStateFlow<List<Property>>(emptyList())

    val properties: StateFlow<List<Property>> =
        _properties.asStateFlow()

    private val _isLoading =
        MutableStateFlow(false)

    val isLoading: StateFlow<Boolean> =
        _isLoading.asStateFlow()

    private val _error =
        MutableStateFlow<String?>(null)

    val error: StateFlow<String?> =
        _error.asStateFlow()

    fun loadProperties() {

        viewModelScope.launch {

            _isLoading.value = true
            _error.value = null

            repository
                .getProperties()
                .onSuccess { result ->
                    _properties.value = result
                }
                .onFailure { exception ->
                    _error.value =
                        exception.localizedMessage
                            ?: "Unable to load properties."
                }

            _isLoading.value = false
        }
    }
}