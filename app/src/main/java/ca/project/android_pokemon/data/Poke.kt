package ca.project.android_pokemon.data

import android.os.Parcelable
import androidx.room.*

import androidx.versionedparcelable.VersionedParcelize

@Entity( tableName = "poke_table")
data class Poke(
    @PrimaryKey
    val pokemonNumber: Int ,
    val baseExperienceReward: Int,
    val baseStatDefense: Int,
    val baseStatSpecialAttack: Int,
    val baseStatSpecialDefense: Int,
    val baseStatSpeed: Int,
    val baseStateAttack: Int,
    val baseStateMaxHp: Int,
    val species: String ,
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
