package com.goldsanchez.apuestatotal.domain.usecase

import com.goldsanchez.apuestatotal.domain.model.Bet
import com.goldsanchez.apuestatotal.domain.repository.BetRepository
import kotlinx.coroutines.flow.Flow

class GetBetsUseCase(private val repository: BetRepository) {
    operator fun invoke(): Flow<List<Bet>> = repository.getBets()
}
