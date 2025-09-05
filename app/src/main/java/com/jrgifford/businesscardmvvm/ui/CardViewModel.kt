package com.jrgifford.businesscardmvvm.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jrgifford.businesscardmvvm.data.BusinessCardRepository
import com.jrgifford.businesscardmvvm.model.BusinessCard
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class UiState(
    val card: BusinessCard? = null,
    val loading: Boolean = true,
    val error: String? = null
)

sealed interface UiEffect {
    data class Share(val text: String) : UiEffect
}


@HiltViewModel
class CardViewModel @Inject constructor(
    private val repo: BusinessCardRepository
) : ViewModel() {


    private val _state = MutableStateFlow(UiState())
    val state: StateFlow<UiState> = _state.asStateFlow()


    private val _effects = Channel<UiEffect>(capacity = Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()


    init {
        observeCard()
    }


    private fun observeCard() = viewModelScope.launch {
        repo.card.collect { card ->
            _state.update { UiState(card = card, loading = false) }
        }
    }


    fun onShareClicked() {
        val c = state.value.card ?: return
        val text = buildString {
            appendLine("${c.name} - ${c.title}")
            appendLine("Email: ${c.email}")
            appendLine("Phone: ${c.phone}")
            appendLine("Website: ${c.website}")
            appendLine("Location: ${c.location}")
        }
        viewModelScope.launch { _effects.send(UiEffect.Share(text)) }
    }
}