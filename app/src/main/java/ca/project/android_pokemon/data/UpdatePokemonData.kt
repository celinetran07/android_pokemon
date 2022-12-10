package ca.project.android_pokemon.data

import ca.project.android_pokemon.BattleFragment
import ca.project.android_pokemon.IntroSequence
import org.json.JSONObject
import kotlin.math.floor
import kotlin.math.pow

//call whenever the experience increases
fun updateLevel(experience: Int) {
    val pokemon = IntroSequence().newPokemon
    val newLevel = floor(experience.toDouble().pow(1 / 3.toDouble())).toInt()
    val oldLevel = pokemon.level
    val oldMaxHP = pokemon.maxHP
    val oldAttack = pokemon.attack
    val oldDefense = pokemon.defense
    val oldSA = pokemon.specialAttack
    val oldSD = pokemon.specialDefense
    val oldSpeed = pokemon.speed
    //level has increased if it is not equal to the current level
    if (newLevel > oldLevel) {
        pokemon.level = newLevel
        pokemon.maxHP = oldMaxHP + (oldMaxHP / (50 + oldLevel))
        pokemon.attack = oldAttack + (oldAttack / (50 + oldLevel))
        pokemon.defense = oldDefense + (oldDefense / (50 + oldLevel))
        pokemon.specialAttack = oldSA + (oldSA / (50 + oldLevel))
        pokemon.specialDefense = oldSD + (oldSD / (50 + oldLevel))
        pokemon.speed = oldSpeed + (oldSpeed / (50 + oldLevel))
        updateMoves()

    }
}

//    If there is a move on this list for which the required level is equal to the pokemon’s new level, the pokemon can learn that move:
//    o	Prompt the player with the name of the move, and ask if they would like to learn it
//    o	If the player refuses to learn the move, nothing happens.
//    o	If the player accepts to learn the move, and the pokemon has fewer than 4 moves, simply add the move to the pokemon’s list of moves.
//    o	If the player accepts to learn the move but already has 4 moves, prompt the player to choose one of the pokemon’s existing moves to replace with.
    private fun updateMoves() {
        val initialMoveList = IntroSequence().initialMovesList
        //loop through the moves old moves list
        for (i in 0 until initialMoveList.length()) {
            val moveLevel = initialMoveList.getJSONObject(i).get("level_learned_at") as Int
            //check if the level of the move is equal to the pokemon level
            if (moveLevel == IntroSequence().newPokemon.level) {
                BattleFragment().openDialog(initialMoveList.getJSONObject(i))
            }
        }
    }


fun addMove(jsonObject: JSONObject): Moves {
    val accuracy = jsonObject.get("accuracy") as Int
    val power = jsonObject.get("power") as Int
    val damageClass = jsonObject.get("damageClass") as String
    val type = jsonObject.get("type") as String
    val target = jsonObject.get("target") as String
    val ailmentChance = jsonObject.get("ailmentChance") as Int
    val category = jsonObject.get("category") as String
    val heal = jsonObject.get("heal") as Int
    val maxPP = jsonObject.get("maxPP") as Int
    val name = jsonObject.get("name") as String

    return Moves(
        accuracy, ailmentChance, category, damageClass,
        heal, maxPP, name, power, type, target
    )
}



