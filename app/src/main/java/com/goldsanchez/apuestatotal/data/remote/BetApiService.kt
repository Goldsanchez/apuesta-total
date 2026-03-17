package com.goldsanchez.apuestatotal.data.remote

import com.goldsanchez.apuestatotal.domain.model.BetEvent
import retrofit2.http.GET

interface BetApiService {
    // Aquí es donde pones el ID de tu npoint
    @GET("4f0bc55a3befd12a624d")
    suspend fun getEvents(): List<BetEvent>
}
