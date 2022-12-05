package ca.project.android_pokemon.data

import android.os.Parcelable
import androidx.room.*
import androidx.versionedparcelable.VersionedParcelize

@Entity( tableName = "poke_table",indices = [Index(value = ["name"], unique = true)])
data class Poke(
    @PrimaryKey(autoGenerate = true)
    val UserId:Int,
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
    var name: String ,
    var level: Int,

)
@Entity(tableName = "move_table")
data class Move(
    @PrimaryKey(autoGenerate = true)
    val moveId :Int,
    var moveUserId: Int,
    val level_learned_at: Int,
    val move: String,
)

// one to many relationship
data class PokeWithMoves(
    @Embedded val poke: Poke,
    @Relation(
        parentColumn = "UserId",
        entity = Move::class,
        entityColumn = "moveUserId"
    )
    val moves: List<Move>
)

@Entity( tableName = "sprites_table", primaryKeys = ["front"])
data class Sprites(
    val back: String,
    val front: String,
    var spritesPokeId: Int
)

// one to one replationshipA
data class PokeAndSprites(
    @Embedded val poke: Poke,
    @Relation(
        parentColumn = "pokemonNumber",
        entityColumn = "spritesPokeId"
    )
    val sprites: Sprites
)