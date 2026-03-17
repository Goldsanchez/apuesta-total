package com.goldsanchez.apuestatotal.domain.usecase

import com.goldsanchez.apuestatotal.domain.model.BetEvent
import com.goldsanchez.apuestatotal.domain.repository.BetRepository

class GetEventsUseCase(private val repository: BetRepository) {
    suspend operator fun invoke(): List<BetEvent> = repository.getEvents()
}
