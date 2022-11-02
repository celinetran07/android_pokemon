package ca.project.android_pokemon

import android.util.ArrayMap

data class Pokemon(
    val baseExperienceReward : Int,
    val baseStateAttack : Int,
    val baseStatDefense : Int,
    val baseStateMaxHp : Int,
    val baseStatSpecialAttack : Int,
    val baseStatSpecialDefense : Int,
    val baseStatSpeed : Int,
    val pokemonNumber : Int,
    val species : String,
    val types : List<String>,
    val moves : LinkedHashMap<String, Any>,
)
//override fun toString(): String {
//    return "Metro {entryReason: ${this.entryReason}, entryMethod: ${this.entryMethod}, " +
//            "metroLineOrigin: ${this.metroLineOrigin}, metroNumber: ${this.metroNumber}," +
//            " metroArrivalDateTime: ${this.metroArrivalDate}, metroArrivalTime：${this.metroArrivalTime}" +
//            "studentNumber: ${this.studentNumber}}"
//}