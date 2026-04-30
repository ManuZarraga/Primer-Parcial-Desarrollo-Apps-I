package edu.uade.primerparcial.data.network

import edu.uade.primerparcial.data.api.PokemonResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface PokeApiService {
    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("limit") limit: Int = 251,
        @Query("offset") offset: Int = 0
    ): PokemonResponse
}