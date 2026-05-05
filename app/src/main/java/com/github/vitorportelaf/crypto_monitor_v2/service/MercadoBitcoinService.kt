package com.github.vitorportelaf.crypto_monitor_v2.service

import com.github.vitorportelaf.crypto_monitor_v2.model.TickerResponse
import retrofit2.Response
import retrofit2.http.GET

interface MercadoBitcoinService {

    @GET("api/BTC/ticker/")
    suspend fun getTicker(): Response<TickerResponse>
}