package edu.uade.primerparcial.data.repository

import edu.uade.primerparcial.data.model.Pokemon
import edu.uade.primerparcial.data.network.PokeApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class PokemonRepository {

    private val apiService: PokeApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://pokeapi.co/api/v2/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PokeApiService::class.java)
    }

    suspend fun getPokemons(): List<Pokemon> {
        return try {
            val response = apiService.getPokemonList(limit = 251)
            response.results
        } catch (e: Exception) {
            emptyList()
        }
    }
}
