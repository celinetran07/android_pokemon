package ca.project.android_pokemon.data

import android.os.Parcelable
import androidx.room.*

import androidx.versionedparcelable.VersionedParcelize

/**
 * Poke class, Move class, Sprites class
 * @author : Shirley Maa
 */

@Entity( tableName = "poke_table")
data class Poke(
    @PrimaryKey
    val pokemonNumber: Int,
    var baseExperienceReward: Int,
    var baseStatDefense: Int,
    var baseStatSpecialAttack: Int,
    var baseStatSpecialDefense: Int,
    var baseStatSpeed: Int,
    var baseStateAttack: Int,
    var baseStateMaxHp: Int,
    val species: String,
    val types: List<String>,
    var name: String,
    var level: Int,
    var currentHp: Int,

    )
@Entity(tableName = "move_table", primaryKeys = ["move"])
data class Move(
    var level_learned_at: Int,
    val move: String,
    var learn : Boolean,
    var movePokeId: Int,
)

// one to many relationship
data class PokeWithMoves(
    @Embedded val poke: Poke,
    @Relation(
        parentColumn = "pokemonNumber",
        entity = Move::class,
        entityColumn = "movePokeId"
    )
    val moves: List<Move>
)

@Entity( tableName = "sprites_table", primaryKeys = ["front"])
data class Sprites(
    val back: String,
    val front: String,
    var spritesPokeId: Int
)

// one to one replationship
data class PokeAndSprites(
    @Embedded val poke: Poke,
    @Relation(
        parentColumn = "pokemonNumber",
        entityColumn = "spritesPokeId"
    )
    val sprites: Sprites
)
