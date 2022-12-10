package ca.project.android_pokemon.data

import org.json.JSONArray

data class Pokemon(
    val species : String,
    var name: String,
    var level: Int,
    val experience: Int,
    val types : JSONArray,
    var maxHP : Float,
    var currentHP: Float,
    var attack : Float,
    var defense : Float,
    var specialAttack : Float,
    var specialDefense : Float,
    var speed : Float,
    val pokemonNumber : Int,
    //val moves : JSONArray,
    val moves : ArrayList<Moves>,
)
