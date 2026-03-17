package com.goldsanchez.apuestatotal.domain.model

data class BetEvent(
    val id: String,
    val league: String,
    val homeTeam: String,
    val awayTeam: String,
    val startTime: String,
    val odds: Odds
)

data class Odds(
    val homeWin: Double,
    val draw: Double,
    val awayWin: Double
)
