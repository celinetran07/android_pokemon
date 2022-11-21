package ca.project.android_pokemon.data

data class BattleStatistics(
   val MaxHp: Int,
   val CurrentHp: Int,
   val Attack: Int,
   val Defense: Int,
   val SpecialAttack: Int,
   val SpecialDefense: Int,
   val Speed: Int
){
    override fun toString(): String {
        return super.toString()
    }
}
