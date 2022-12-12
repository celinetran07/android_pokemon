package ca.project.android_pokemon.data

import ca.project.android_pokemon.BattleFragment
import ca.project.android_pokemon.IntroSequence
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.JsonObject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.URL
import javax.net.ssl.HttpsURLConnection
import kotlin.collections.ArrayList
import kotlin.math.floor
import kotlin.math.pow


lateinit var initialMovesList: ArrayList<Moves>

//call whenever the experience increases
suspend fun updateLevel(experience: Int, pokemon: Poke, pokeViewModel: PokeViewModel) {

    val newLevel = floor(experience.toDouble().pow(1 / 3.toDouble())).toInt()
    val oldLevel = pokemon.level
    val oldMaxHP = pokemon.baseStateMaxHp
    val oldAttack = pokemon.baseStateAttack
    val oldDefense = pokemon.baseStatDefense
    val oldSA = pokemon.baseStatSpecialAttack
    val oldSD = pokemon.baseStatSpecialDefense
    val oldSpeed = pokemon.baseStatSpeed

    //level has increased if it is not equal to the current level
    if (newLevel > oldLevel) {
        pokemon.level = newLevel
        pokemon.baseStateMaxHp = oldMaxHP + (oldMaxHP / (50 + oldLevel))
        pokemon.baseStateAttack = oldAttack + (oldAttack / (50 + oldLevel))
        pokemon.baseStatDefense = oldDefense + (oldDefense / (50 + oldLevel))
        pokemon.baseStatSpecialAttack = oldSA + (oldSA / (50 + oldLevel))
        pokemon.baseStatSpecialDefense = oldSD + (oldSD / (50 + oldLevel))
        pokemon.baseStatSpeed = oldSpeed + (oldSpeed / (50 + oldLevel))
        updateMoves()

    }

    // update to database
    pokeViewModel.updateStatistic(pokemon.baseExperienceReward,
        pokemon.baseStatDefense, pokemon.baseStatSpecialAttack,
        pokemon.baseStatSpecialDefense, pokemon.baseStatSpeed, pokemon.baseStateAttack,
        pokemon.baseStateMaxHp, pokemon.name)
        // update level
    pokeViewModel.updateLevel(newLevel, pokemon.name)

}

//    This is a helper function for updateLevel
//    If there is a move on this list for which the required level is equal to the pokemon’s new level, the pokemon can learn that move:
//    o	Prompt the player with the name of the move, and ask if they would like to learn it
//    o	If the player refuses to learn the move, nothing happens.
//    o	If the player accepts to learn the move, and the pokemon has fewer than 4 moves, simply add the move to the pokemon’s list of moves.
//    o	If the player accepts to learn the move but already has 4 moves, prompt the player to choose one of the pokemon’s existing moves to replace with.
private fun updateMoves() {
    //loop through the moves old moves list
    for (move in initialMovesList) {
        val moveLevel = move.level_learned_at
        //check if the level of the move is equal to the pokemon level
        if (moveLevel == IntroSequence().newPokemon.level) {
            BattleFragment().openDialog(move)
        }
    }
}


//Function gets a pokemon number or species from user and uses HTTP GET request to retrieve jsonObject.
//Pop up toast message after getting info from API
suspend fun getResultFromAPI(pokemon: String): String {
    val GSON: Gson = GsonBuilder().setPrettyPrinting().create()
    val url = URL("https://pokeapi.co/api/v2/pokemon/${pokemon}/")
    val conn: HttpsURLConnection =
        withContext(Dispatchers.IO) {
            url.openConnection()
        } as HttpsURLConnection

    if (conn.responseCode == 200) {
        conn.requestMethod = "GET"
        withContext(Dispatchers.IO) {
            conn.connect()
        }
        val response = conn.inputStream.bufferedReader()
        val json = parsePokemonData(GSON.fromJson(response, JsonObject::class.java)).toString()
        withContext(Dispatchers.Main) {
        }
        return json
    } else {
        return ""
    }
}


//gets attributes from json file and provided name,level and species to create new pokemon
suspend fun createPokemon(level: Int, species: String, pName: String = ""): Pokemon {
    val stringData = getResultFromAPI(species)
    val gson = Gson().fromJson(stringData, Pokemon::class.java)

    var name = ""
    val experience = (gson.baseExperienceReward).toDouble().pow(3.0).toFloat()
    val maxHP = (gson.baseStateMaxHp) * (50 + level) / 50
    val currentHP = (gson.baseStateMaxHp) * (50 + level) / 50
    val attack = (gson.baseStateAttack) * (50 + level) / 50
    val defense = gson.baseStatDefense * (50 + level) / 50
    val specialAttack = gson.baseStatSpecialAttack * (50 + level) / 50
    val specialDefence = gson.baseStatSpecialDefense * (50 + level) / 50
    val speed = gson.baseStatSpeed * (50 + level) / 50
    val pokemonNumber = gson.pokemonNumber
    val types = gson.types
    initialMovesList = gson.moves
    val moves = getMoves(initialMovesList, level)
    val sprites = gson.sprites

    if (pName == "")
        name = species
    else
        name = pName

    // create the pokemon
    return Pokemon(
        species, name, level, pokemonNumber, experience, defense, attack, maxHP,
        specialAttack, specialDefence, speed, types, sprites, moves, currentHP
    )
}

//Helper function for createPokemon function. Choose 4 unique moves from the pokemon’s move list.
// You should only choose moves whose required level is less than or equal to the pokemon’s level.
// If there are less than 4 unique moves meeting this criteria, those are the only moves the pokemon will know.
// For each move, set it’s data as specified, unchanged from the underlying json file.
private fun getMoves(moves: ArrayList<Moves>, pkLevel: Int): ArrayList<Moves> {
    val newPokemonMovesArray = ArrayList<Moves>()
    var moveCount = 0

    for (move in moves) {
        val level = move.level_learned_at
        if (moveCount < 5) {
            if (level <= pkLevel) {
                newPokemonMovesArray.add(move)
                moveCount++
            }
        }
    }
    return newPokemonMovesArray
}



