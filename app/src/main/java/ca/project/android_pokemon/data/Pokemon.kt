package ca.project.android_pokemon.data

import org.json.JSONArray

data class Pokemon(
    val species : String,
    var name: String,
    val level: Int,
    val experience: Int,
    val types : JSONArray,
    val maxHP : Int,
    val currentHP: Int,
    val attack : Int,
    val defense : Int,
    val specialAttack : Int,
    val specialDefense : Int,
    val speed : Int,
    val pokemonNumber : Int,
    //val moves : JSONArray,
    val moves : ArrayList<Moves>,
)
