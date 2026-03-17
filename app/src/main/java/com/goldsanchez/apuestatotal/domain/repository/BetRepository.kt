package com.goldsanchez.apuestatotal.domain.repository

import com.goldsanchez.apuestatotal.domain.model.Bet
import com.goldsanchez.apuestatotal.domain.model.BetEvent
import kotlinx.coroutines.flow.Flow

interface BetRepository {
    suspend fun getEvents(): List<BetEvent>
    fun getBets(): Flow<List<Bet>>
    suspend fun placeBet(bet: Bet)
    suspend fun getBetById(id: Int): Bet?
    suspend fun deleteAllBets()
}
