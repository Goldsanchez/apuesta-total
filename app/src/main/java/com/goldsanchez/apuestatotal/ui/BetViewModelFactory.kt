package com.goldsanchez.apuestatotal.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.goldsanchez.apuestatotal.domain.usecase.DeleteAllBetsUseCase
import com.goldsanchez.apuestatotal.domain.usecase.GetBetsUseCase
import com.goldsanchez.apuestatotal.domain.usecase.GetEventsUseCase
import com.goldsanchez.apuestatotal.domain.usecase.PlaceBetUseCase

class BetViewModelFactory(
    private val getEventsUseCase: GetEventsUseCase,
    private val getBetsUseCase: GetBetsUseCase,
    private val placeBetUseCase: PlaceBetUseCase,
    private val deleteAllBetsUseCase: DeleteAllBetsUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BetViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BetViewModel(getEventsUseCase, getBetsUseCase, placeBetUseCase, deleteAllBetsUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
