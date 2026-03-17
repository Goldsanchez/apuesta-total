package com.goldsanchez.apuestatotal.domain.usecase

import com.goldsanchez.apuestatotal.domain.repository.BetRepository

class DeleteAllBetsUseCase(private val repository: BetRepository) {
    suspend operator fun invoke() = repository.deleteAllBets()
}
