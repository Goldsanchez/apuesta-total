package com.goldsanchez.apuestatotal.data.repository

import com.goldsanchez.apuestatotal.data.local.BetDao
import com.goldsanchez.apuestatotal.data.local.toDomain
import com.goldsanchez.apuestatotal.data.local.toEntity
import com.goldsanchez.apuestatotal.data.remote.BetApiService
import com.goldsanchez.apuestatotal.domain.model.Bet
import com.goldsanchez.apuestatotal.domain.model.BetEvent
import com.goldsanchez.apuestatotal.domain.repository.BetRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class BetRepositoryImpl(
    private val betDao: BetDao, 
    private val apiService: BetApiService
) : BetRepository {

    override suspend fun getEvents(): List<BetEvent> {
        return try {
            apiService.getEvents()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    override fun getBets(): Flow<List<Bet>> {
        return betDao.getAllBets().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun placeBet(bet: Bet) {
        betDao.insertBet(bet.toEntity())
    }

    override suspend fun getBetById(id: Int): Bet? {
        return betDao.getBetById(id)?.toDomain()
    }

    override suspend fun deleteAllBets() {
        betDao.deleteAllBets()
    }
}
