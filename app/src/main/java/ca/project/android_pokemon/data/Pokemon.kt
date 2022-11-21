package ca.project.android_pokemon.data

data class Pokemon(
    val Species: String,
    val Name: String,
    val Level: Int,
    val Experience: Int,
    val Types: LinkedHashMap<Int, Any>,
    val BattleStatistics: BattleStatistics,
    val Moves: LinkedHashMap<Int, Any>,
){
    override fun toString(): String {
        return super.toString()
    }
}
