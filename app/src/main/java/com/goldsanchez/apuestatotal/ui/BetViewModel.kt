package com.goldsanchez.apuestatotal.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goldsanchez.apuestatotal.domain.model.Bet
import com.goldsanchez.apuestatotal.domain.model.BetEvent
import com.goldsanchez.apuestatotal.domain.model.BetStatus
import com.goldsanchez.apuestatotal.domain.usecase.DeleteAllBetsUseCase
import com.goldsanchez.apuestatotal.domain.usecase.GetBetsUseCase
import com.goldsanchez.apuestatotal.domain.usecase.GetEventsUseCase
import com.goldsanchez.apuestatotal.domain.usecase.PlaceBetUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class BetUiEvent {
    data class ShowSnackbar(val event: BetEvent, val selection: String) : BetUiEvent()
    object AllBetsCleared : BetUiEvent()
}

@HiltViewModel
class BetViewModel @Inject constructor(
    private val getEventsUseCase: GetEventsUseCase,
    private val getBetsUseCase: GetBetsUseCase,
    private val placeBetUseCase: PlaceBetUseCase,
    private val deleteAllBetsUseCase: DeleteAllBetsUseCase
) : ViewModel() {

    private val _events = MutableStateFlow<List<BetEvent>>(emptyList())
    val events: StateFlow<List<BetEvent>> = _events.asStateFlow()

    private val _bets = MutableStateFlow<List<Bet>>(emptyList())
    val bets: StateFlow<List<Bet>> = _bets.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _uiEvent = MutableSharedFlow<BetUiEvent>()
    val uiEvent: SharedFlow<BetUiEvent> = _uiEvent.asSharedFlow()

    init {
        loadEvents()
        loadBets()
    }

    private fun loadEvents() {
        viewModelScope.launch {
            _isLoading.value = true
            _events.value = getEventsUseCase()
            _isLoading.value = false
        }
    }

    private fun loadBets() {
        viewModelScope.launch {
            getBetsUseCase().collect {
                _bets.value = it
            }
        }
    }

    fun placeBet(event: BetEvent, selection: String, odd: Double) {
        viewModelScope.launch {
            val bet = Bet(
                eventId = event.id,
                homeTeam = event.homeTeam,
                awayTeam = event.awayTeam,
                selection = selection,
                odd = odd,
                status = BetStatus.entries.random()
            )
            placeBetUseCase(bet)
            _uiEvent.emit(BetUiEvent.ShowSnackbar(event, selection))
        }
    }

    fun clearBets() {
        viewModelScope.launch {
            deleteAllBetsUseCase()
            _uiEvent.emit(BetUiEvent.AllBetsCleared)
        }
    }
}
