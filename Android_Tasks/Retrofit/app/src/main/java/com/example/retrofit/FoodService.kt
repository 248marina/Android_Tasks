package com.example.retrofit

import retrofit2.http.GET
import retrofit2.Call

interface FoodService {
    @GET("recipes")
    fun listAllRecipes(): Call<FoodRecipes>
}