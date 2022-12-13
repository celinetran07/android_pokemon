package ca.project.android_pokemon.data

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Relation

/**
 * Move class
 * @author: Shirley Maa
 */

@Entity(tableName = "moves_battle_table")
data class MovesBattle(
    @PrimaryKey
    var movesBattlePokeId: Int,
    var accuracy: Int,
    var ailment: String,
    var ailmentChance: Int,
    var category: String,
    var damageClass: String,
    var heal: Int,
    var maxPP: Int,
    var name: String,
    var power: Int,
    var target: String,
    var type: String
)

data class PokeAndMovesBattle(
    @Embedded val poke: Poke,
    @Relation(
        parentColumn = "pokemonNumber",
        entityColumn = "MovesBattlePokeId"
    )
    val movesBattle: MovesBattle
)