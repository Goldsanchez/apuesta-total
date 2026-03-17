package com.goldsanchez.apuestatotal.domain.usecase

import com.goldsanchez.apuestatotal.domain.model.Bet
import com.goldsanchez.apuestatotal.domain.repository.BetRepository

class PlaceBetUseCase(private val repository: BetRepository) {
    suspend operator fun invoke(bet: Bet) = repository.placeBet(bet)
}
