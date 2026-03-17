package com.goldsanchez.apuestatotal.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BetDao {
    @Query("SELECT * FROM bets")
    fun getAllBets(): Flow<List<BetEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBet(bet: BetEntity)

    @Query("SELECT * FROM bets WHERE id = :id")
    suspend fun getBetById(id: Int): BetEntity?

    @Query("DELETE FROM bets")
    suspend fun deleteAllBets()
}
