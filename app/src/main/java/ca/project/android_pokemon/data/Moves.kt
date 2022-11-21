package ca.project.android_pokemon.data

data class Moves(
    val Accuracy: Int,
    val Power: Int,
    val DamageClass: String,
    val Types: String,
    val Target: String
){
    override fun toString(): String {
        return super.toString()
    }
}
