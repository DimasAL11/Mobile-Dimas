package com.example.tif_dimas.Data.api

import com.example.tif_dimas.Data.model.CatFactModel
import retrofit2.http.GET

interface CatFactApiService {
    @GET("fact")
    suspend fun getCatFact(): CatFactModel
}