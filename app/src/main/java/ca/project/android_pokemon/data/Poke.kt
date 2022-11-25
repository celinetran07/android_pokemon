package ca.project.android_pokemon.data

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity( tableName = "pokemon_table")
data class Poke(
    val baseExperienceReward: Int,
    val baseStatDefense: Int,
    val baseStatSpecialAttack: Int,
    val baseStatSpecialDefense: Int,
    val baseStatSpeed: Int,
    val baseStateAttack: Int,
    val baseStateMaxHp: Int,
    @Embedded val moves: List<Move>,
    @PrimaryKey val pokemonNumber: Int,
    val species: String,
    @Embedded val sprites: Sprites,
    val types: List<String>
)
data class Move(
    val level_learned_at: Int,
    @ColumnInfo(name = "move") val move: String
)

data class Sprites(
    val back: String,
    val front: String
)
