package com.goldsanchez.apuestatotal.domain.model

enum class BetStatus {
    PENDING, WON, LOST
}

data class Bet(
    val id: Int = 0,
    val eventId: String,
    val homeTeam: String,
    val awayTeam: String,
    val selection: String,
    val odd: Double,
    val status: BetStatus = BetStatus.PENDING
)
