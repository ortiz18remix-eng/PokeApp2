package com.example.pokeapp

// Representa la respuesta completa de la API
data class PokemonResponse(
    val count: Int,
    val results: List<Pokemon>
)

// Representa cada Pokémon de la lista
data class Pokemon(
    val name: String,
    val url: String
)
