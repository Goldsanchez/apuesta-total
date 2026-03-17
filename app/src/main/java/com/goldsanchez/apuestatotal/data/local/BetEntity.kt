package com.goldsanchez.apuestatotal.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.goldsanchez.apuestatotal.domain.model.Bet
import com.goldsanchez.apuestatotal.domain.model.BetStatus

@Entity(tableName = "bets")
data class BetEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val eventId: String,
    val homeTeam: String,
    val awayTeam: String,
    val selection: String,
    val odd: Double,
    val status: String
)

fun BetEntity.toDomain() = Bet(
    id = id,
    eventId = eventId,
    homeTeam = homeTeam,
    awayTeam = awayTeam,
    selection = selection,
    odd = odd,
    status = BetStatus.valueOf(status)
)

fun Bet.toEntity() = BetEntity(
    id = id,
    eventId = eventId,
    homeTeam = homeTeam,
    awayTeam = awayTeam,
    selection = selection,
    odd = odd,
    status = status.name
)
