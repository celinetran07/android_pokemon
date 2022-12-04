package ca.project.android_pokemon.data

import androidx.room.*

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
//    val moves: List<Move>,
    val species: String ,
//    val sprites: Sprites,
    val types: List<String>
)

@Entity(tableName = "move_table", primaryKeys = ["move"])
data class Move(
//    @PrimaryKey(autoGenerate = true)
//    val moveId : Int,
    val level_learned_at: Int,
    val move: String,
    var movePokeId: Int
)

// one to many relationship
data class PokeWithMoves(
    @Embedded val poke: Poke,
    @Relation(
        parentColumn = "pokemonNumber",
        entity = Move::class,
//        add foreign key in Move to match primary key in Pokemon
        entityColumn = "movePokeId"
    )
    val moves: List<Move>
)

@Entity( tableName = "sprites_table")
data class Sprites(
    @PrimaryKey(autoGenerate = true)
    val Sprite_id : Int,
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