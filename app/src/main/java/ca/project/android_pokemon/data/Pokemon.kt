package ca.project.android_pokemon.data

import androidx.room.ColumnInfo
import androidx.room.PrimaryKey

data class Pokemon(
    val species: String,
    var name: String,
    var level: Int,
    @PrimaryKey @ColumnInfo(name = "pokemonNumber") val pokemonNumber: Int,
    @ColumnInfo(name = "baseExperienceReward") val baseExperienceReward: Float,
    @ColumnInfo(name = "baseStatDefense") var baseStatDefense: Float,
    @ColumnInfo(name = "baseStateAttack") var baseStateAttack: Float,
    @ColumnInfo(name = "baseStateMaxHp") var baseStateMaxHp: Float,
    @ColumnInfo(name = "baseStatSpecialAttack") var baseStatSpecialAttack: Float,
    @ColumnInfo(name = "baseStatSpecialDefense") var baseStatSpecialDefense: Float,
    @ColumnInfo(name = "baseStatSpeed") var baseStatSpeed: Float,
    @ColumnInfo(name = "types") val types: ArrayList<String>,
    @ColumnInfo(name = "sprites") val sprites: Sprites,
    @ColumnInfo(name = "moves") val moves: ArrayList<Moves>,
    var currentHP: Float
)
