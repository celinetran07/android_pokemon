package ca.project.android_pokemon.data


fun computeDamagePoke(attacker:Poke, defender: Pokemon, move:MovesBattle, pokeViewModel: PokeViewModel):Int{
    var baseDamage = 0
    //get the damage class from the move of attacker and store it into a variable
    val attackerDamageClass = move.damageClass

    //if damageClass == physical,
   if (attackerDamageClass == "PHYSICAL"){
    baseDamage = (1/ 50)*(((2*attacker.level)/5)+2)*(move.power)*(attacker.baseStateAttack)/(defender.baseStatDefense.toInt()) + 2
   }
    //if damageClass == special
    if(attackerDamageClass =="SPECIAL"){
        baseDamage = (1/50)*(((2*attacker.level)/5)+2)*(move.power)*(attacker.baseStatSpecialAttack)/(defender.baseStatSpecialDefense.toInt())+2
    }
    //loop through attackers types and check if == receiver move type, if yes, multiply basedamage * 1.5
    for(type in attacker.types){
        if(type == move.type){
            baseDamage*1.5
        }
    }
    //vAL ATTACKING TYPE
    val attackerType = move.type
    //VAL DEFENDING TYPE
    val defenderTypes = defender.types
    for(defenderType in defenderTypes) {
        if (attackerType == "normal" && (defenderType == "normal" || defenderType == "fire" || defenderType == "grass" || defenderType == "water" || defenderType == "electric" || defenderType == "ice" || defenderType == "fighting" || defenderType == "poison" || defenderType == "ground" || defenderType == "flying" || defenderType == "psychic" || defenderType == "bug" || defenderType == "dragon")) {
            baseDamage * 1
        }
        if (attackerType == "normal" && (defenderType == "rock")) {
            baseDamage * 0.5
        }
        if ((attackerType == "normal" && (defenderType == "ghost") || (attackerType == "electric" && defenderType == "ground") || (attackerType == "fighting" && defenderType == "ghost") || (attackerType == "ground" && defenderType == "flying") || attackerType == "ghost" && defenderType == "normal")) {
            baseDamage * 0
        }
        if (attackerType == "fire" && (defenderType == "normal") || (defenderType == "electric") || (defenderType == "fighting") || (defenderType == "poison") || (defenderType == "ground") || (defenderType == "flying") || (defenderType == "psychic") || (defenderType == "ghost")) {
            baseDamage * 1
        }
        if (attackerType == "fire" && ((defenderType == "fire") || (defenderType == "water") || (defenderType == "rock") || (defenderType == "dragon"))) {
            baseDamage * 0.5
        }
        if (attackerType == "fire" && (defenderType == "grass" || defenderType == "ice" || defenderType == "bug")) {
            baseDamage * 2
        }
        if (attackerType == "water" && (defenderType == "rock" || defenderType == "grass" || defenderType == "dragon")) {
            baseDamage * 0.5
        }
        if (attackerType == "water" && (defenderType == "fire" || defenderType == "ground" || defenderType == "rock")) {
            baseDamage * 2
        }
        if (attackerType == "water" && (defenderType == "normal" || defenderType == "electric" || defenderType == "ice" || defenderType == "fighting" || defenderType == "poison" || defenderType == "normal" || defenderType == "flying" || defenderType == "psychic" || defenderType == "bug" || defenderType == "ghost")) {
            baseDamage * 1
        }
        if (attackerType == "electric" && (defenderType == "normal" || defenderType == "fire" || defenderType == "ice" || defenderType == "fighting" || defenderType == "poison" || defenderType == "psychic" || defenderType == "bug" || defenderType == "rock" || defenderType == "ghost")) {
            baseDamage * 1
        }
        if (attackerType == "electric" && (defenderType == "water" || defenderType == "flying")) {
            baseDamage * 2
        }
        if (attackerType == "electric" && (defenderType == "electric" || defenderType == "grass" || defenderType == "dragon")) {
            baseDamage * 0.5
        }
        if (attackerType == "grass" && (defenderType == "normal" || defenderType == "electric" || defenderType == "ice" || defenderType == "fighting" || defenderType == "psychic"
                    || defenderType == "ghost")
        ) {
            baseDamage * 1
        }
        if (attackerType == "grass" && (defenderType == "fire" || defenderType == "grass" || defenderType == "poison" || defenderType == "flying" || defenderType == "bug" || defenderType == "dragon")) {
            baseDamage * 0.5
        }
        if (attackerType == "grass" && (defenderType == "water" || defenderType == "ground" || defenderType == "rock")) {
            baseDamage * 2
        }
        if (attackerType == "ice" && (defenderType == "normal" || defenderType == "electric" || defenderType == "fighting" || defenderType == "poison" || defenderType == "psychic" || defenderType == "bug" || defenderType == "rock" || defenderType == "ghost")) {
            baseDamage * 1
        }
        if (attackerType == "ice" && (defenderType == "fire" || defenderType == "water" || defenderType == "ice")) {
            baseDamage * 0.5
        }
        if (attackerType == "ice" && (defenderType == "grass" || defenderType == "ground" || defenderType == "flying" || defenderType == "dragon")) {
            baseDamage * 2
        }
        if (attackerType == "fighting" && (defenderType == "fire" || defenderType == "water" || defenderType == "electric" || defenderType == "grass" || defenderType == "fighting" || defenderType == "ground" || defenderType == "dragon")) {
            baseDamage * 1
        }
        if (attackerType == "fighting" && (defenderType == "poison" || defenderType == "flying" || defenderType == "psychic" || defenderType == "bug")) {
            baseDamage * 0.5
        }
        if (attackerType == "fighting" && (defenderType == "normal" || defenderType == "ice" || defenderType == "rock")) {
            baseDamage * 2
        }
        if (attackerType == "poison" && (defenderType == "normal" || defenderType == "fire" || defenderType == "water" || defenderType == "electric" || defenderType == "ice" || defenderType == "fighting" || defenderType == "flying" || defenderType == "psychic" || defenderType == "bug" || defenderType == "dragon")) {
            baseDamage * 1
        }
        if (attackerType == "poison" && (defenderType == "poison" || defenderType == "flying" || defenderType == "psychic" || defenderType == "bug")) {
            baseDamage * 0.5
        }
        if (attackerType == "poison" && (defenderType == "grass")) {
            baseDamage * 2
        }
        if (attackerType == "ground" && (defenderType == "normal" || defenderType == "water" || defenderType == "ice" || defenderType == "fighting"
                    || defenderType == "ground" || defenderType == "psychic" || defenderType == "ghost" || defenderType == "dragon")
        ) {
            baseDamage * 1
        }
        if (attackerType == "ground" && (defenderType == "grass" || defenderType == "bug")) {
            baseDamage * 0.5
        }
        if (attackerType == "ground" && (defenderType == "fire" || defenderType == "electric" || defenderType == "poison" || defenderType == "rock")) {
            baseDamage * 2
        }
        if (attackerType == "flying" && (defenderType == "normal" || defenderType == "fire" || defenderType == "water" || defenderType == "ice" || defenderType == "poison" || defenderType == "ground" || defenderType == "flying" || defenderType == "psychic" || defenderType == "ghost" || defenderType == "dragon")) {
            baseDamage * 1
        }
        if (attackerType == "flying" && (defenderType == "electric" || defenderType == "rock")) {
            baseDamage * 0.5
        }
        if (attackerType == "flying" && (defenderType == "grass" || defenderType == "fighting" || defenderType == "bug")) {
            baseDamage * 2
        }
        if (attackerType == "psychic" && (defenderType == "grass" || defenderType == "fire" || defenderType == "water" || defenderType == "electric" || defenderType == "grass" || defenderType == "ice" || defenderType == "ground" || defenderType == "flying" || defenderType == "bug" || defenderType == "rock" || defenderType == "ghost" || defenderType == "dragon")) {
            baseDamage * 1
        }
        if (attackerType == "psychic" && (defenderType == "psychic")) {
            baseDamage * 0.5
        }
        if (attackerType == "psychic" && (defenderType == "fighting" || defenderType == "poison")) {
            baseDamage * 2
        }
        if (attackerType == "bug" && (defenderType == "normal" || defenderType == "water" || defenderType == "electric" || defenderType == "ice" || defenderType == "ground" || defenderType == "bug" || defenderType == "rock" || defenderType == "dragon")) {
            baseDamage * 1
        }
        if (attackerType == "bug" && (defenderType == "fire" || defenderType == "fighting" || defenderType == "poison" || defenderType == "flying" || defenderType == "ghost")) {
            baseDamage * 0.5
        }
        if (attackerType == "bug" && (defenderType == "grass" || defenderType == "psychic")) {
            baseDamage * 2
        }
        if (attackerType == "rock" && (defenderType == "normal" || defenderType == "water" || defenderType == "electric" || defenderType == "grass" || defenderType == "poison")) {
            baseDamage * 1
        }
        if (attackerType == "rock" && (defenderType == "fighting" || defenderType == "ground")) {
            baseDamage * 0.5
        }
        if (attackerType == "rock" && (defenderType == "fire" || defenderType == "ice" || defenderType == "flying" || defenderType == "bug")) {
            baseDamage * 2
        }
        if (attackerType == "ghost" && (defenderType == "fire" || defenderType == "water" || defenderType == "electric" || defenderType == "grass" || defenderType == "ice" || defenderType == "fighting" || defenderType == "poison" || defenderType == "ground" || defenderType == "flying" || defenderType == "bug" || defenderType == "rock" || defenderType == "dragon")) {
            baseDamage * 1
        }
        if (attackerType == "ghost" && (defenderType == "psychic" || defenderType == "ghost")) {
            baseDamage * 2
        }
        if (attackerType == "dragon" && (defenderType == "normal" || defenderType == "fire" || defenderType == "water" || defenderType == "electric" || defenderType == "grass" || defenderType == "ice" || defenderType == "fighting" || defenderType == "poison" || defenderType == "ground" || defenderType == "flying" || defenderType == "psychic" || defenderType == "bug" || defenderType == "rock" || defenderType == "ghost")) {
            baseDamage * 1
        }
        if (attackerType == "dragon" && (defenderType == "dragon")) {
            baseDamage * 2
        }
    }
return baseDamage
}

fun computeDamagePokemon(attacker:Pokemon, defender: Poke, move: ArrayList<Moves>, pokeViewModel: PokeViewModel):Int{
    var baseDamage = 0
    //get the damage class from the move of attacker and store it into a variable
    val attackerDamageClass = move.damageClass

    //if damageClass == physical,
    if (attackerDamageClass == "PHYSICAL"){
        baseDamage = ((1/ 50)*(((2*attacker.level)/5)+2)*(move.power)*(attacker.baseStateAttack)/(defender.baseStatDefense) + 2).toInt()
    }
    //if damageClass == special
    if(attackerDamageClass =="SPECIAL"){
        baseDamage = ((1/50)*(((2*attacker.level)/5)+2)*(move.power)*(attacker.baseStatSpecialAttack)/(defender.baseStatSpecialDefense.toInt())+2).toInt()
    }
    //loop through attackers types and check if == receiver move type, if yes, multiply basedamage * 1.5
    for(type in attacker.types){
        if(type == move.type){
            baseDamage*1.5
        }
    }
    //vAL ATTACKING TYPE
    val attackerType = move.type
    //VAL DEFENDING TYPE
    val defenderTypes = defender.types
    for(defenderType in defenderTypes) {
        if (attackerType == "normal" && (defenderType == "normal" || defenderType == "fire" || defenderType == "grass" || defenderType == "water" || defenderType == "electric" || defenderType == "ice" || defenderType == "fighting" || defenderType == "poison" || defenderType == "ground" || defenderType == "flying" || defenderType == "psychic" || defenderType == "bug" || defenderType == "dragon")) {
            baseDamage * 1
        }
        if (attackerType == "normal" && (defenderType == "rock")) {
            baseDamage * 0.5
        }
        if ((attackerType == "normal" && (defenderType == "ghost") || (attackerType == "electric" && defenderType == "ground") || (attackerType == "fighting" && defenderType == "ghost") || (attackerType == "ground" && defenderType == "flying") || attackerType == "ghost" && defenderType == "normal")) {
            baseDamage * 0
        }
        if (attackerType == "fire" && (defenderType == "normal") || (defenderType == "electric") || (defenderType == "fighting") || (defenderType == "poison") || (defenderType == "ground") || (defenderType == "flying") || (defenderType == "psychic") || (defenderType == "ghost")) {
            baseDamage * 1
        }
        if (attackerType == "fire" && ((defenderType == "fire") || (defenderType == "water") || (defenderType == "rock") || (defenderType == "dragon"))) {
            baseDamage * 0.5
        }
        if (attackerType == "fire" && (defenderType == "grass" || defenderType == "ice" || defenderType == "bug")) {
            baseDamage * 2
        }
        if (attackerType == "water" && (defenderType == "rock" || defenderType == "grass" || defenderType == "dragon")) {
            baseDamage * 0.5
        }
        if (attackerType == "water" && (defenderType == "fire" || defenderType == "ground" || defenderType == "rock")) {
            baseDamage * 2
        }
        if (attackerType == "water" && (defenderType == "normal" || defenderType == "electric" || defenderType == "ice" || defenderType == "fighting" || defenderType == "poison" || defenderType == "normal" || defenderType == "flying" || defenderType == "psychic" || defenderType == "bug" || defenderType == "ghost")) {
            baseDamage * 1
        }
        if (attackerType == "electric" && (defenderType == "normal" || defenderType == "fire" || defenderType == "ice" || defenderType == "fighting" || defenderType == "poison" || defenderType == "psychic" || defenderType == "bug" || defenderType == "rock" || defenderType == "ghost")) {
            baseDamage * 1
        }
        if (attackerType == "electric" && (defenderType == "water" || defenderType == "flying")) {
            baseDamage * 2
        }
        if (attackerType == "electric" && (defenderType == "electric" || defenderType == "grass" || defenderType == "dragon")) {
            baseDamage * 0.5
        }
        if (attackerType == "grass" && (defenderType == "normal" || defenderType == "electric" || defenderType == "ice" || defenderType == "fighting" || defenderType == "psychic"
                    || defenderType == "ghost")
        ) {
            baseDamage * 1
        }
        if (attackerType == "grass" && (defenderType == "fire" || defenderType == "grass" || defenderType == "poison" || defenderType == "flying" || defenderType == "bug" || defenderType == "dragon")) {
            baseDamage * 0.5
        }
        if (attackerType == "grass" && (defenderType == "water" || defenderType == "ground" || defenderType == "rock")) {
            baseDamage * 2
        }
        if (attackerType == "ice" && (defenderType == "normal" || defenderType == "electric" || defenderType == "fighting" || defenderType == "poison" || defenderType == "psychic" || defenderType == "bug" || defenderType == "rock" || defenderType == "ghost")) {
            baseDamage * 1
        }
        if (attackerType == "ice" && (defenderType == "fire" || defenderType == "water" || defenderType == "ice")) {
            baseDamage * 0.5
        }
        if (attackerType == "ice" && (defenderType == "grass" || defenderType == "ground" || defenderType == "flying" || defenderType == "dragon")) {
            baseDamage * 2
        }
        if (attackerType == "fighting" && (defenderType == "fire" || defenderType == "water" || defenderType == "electric" || defenderType == "grass" || defenderType == "fighting" || defenderType == "ground" || defenderType == "dragon")) {
            baseDamage * 1
        }
        if (attackerType == "fighting" && (defenderType == "poison" || defenderType == "flying" || defenderType == "psychic" || defenderType == "bug")) {
            baseDamage * 0.5
        }
        if (attackerType == "fighting" && (defenderType == "normal" || defenderType == "ice" || defenderType == "rock")) {
            baseDamage * 2
        }
        if (attackerType == "poison" && (defenderType == "normal" || defenderType == "fire" || defenderType == "water" || defenderType == "electric" || defenderType == "ice" || defenderType == "fighting" || defenderType == "flying" || defenderType == "psychic" || defenderType == "bug" || defenderType == "dragon")) {
            baseDamage * 1
        }
        if (attackerType == "poison" && (defenderType == "poison" || defenderType == "flying" || defenderType == "psychic" || defenderType == "bug")) {
            baseDamage * 0.5
        }
        if (attackerType == "poison" && (defenderType == "grass")) {
            baseDamage * 2
        }
        if (attackerType == "ground" && (defenderType == "normal" || defenderType == "water" || defenderType == "ice" || defenderType == "fighting"
                    || defenderType == "ground" || defenderType == "psychic" || defenderType == "ghost" || defenderType == "dragon")
        ) {
            baseDamage * 1
        }
        if (attackerType == "ground" && (defenderType == "grass" || defenderType == "bug")) {
            baseDamage * 0.5
        }
        if (attackerType == "ground" && (defenderType == "fire" || defenderType == "electric" || defenderType == "poison" || defenderType == "rock")) {
            baseDamage * 2
        }
        if (attackerType == "flying" && (defenderType == "normal" || defenderType == "fire" || defenderType == "water" || defenderType == "ice" || defenderType == "poison" || defenderType == "ground" || defenderType == "flying" || defenderType == "psychic" || defenderType == "ghost" || defenderType == "dragon")) {
            baseDamage * 1
        }
        if (attackerType == "flying" && (defenderType == "electric" || defenderType == "rock")) {
            baseDamage * 0.5
        }
        if (attackerType == "flying" && (defenderType == "grass" || defenderType == "fighting" || defenderType == "bug")) {
            baseDamage * 2
        }
        if (attackerType == "psychic" && (defenderType == "grass" || defenderType == "fire" || defenderType == "water" || defenderType == "electric" || defenderType == "grass" || defenderType == "ice" || defenderType == "ground" || defenderType == "flying" || defenderType == "bug" || defenderType == "rock" || defenderType == "ghost" || defenderType == "dragon")) {
            baseDamage * 1
        }
        if (attackerType == "psychic" && (defenderType == "psychic")) {
            baseDamage * 0.5
        }
        if (attackerType == "psychic" && (defenderType == "fighting" || defenderType == "poison")) {
            baseDamage * 2
        }
        if (attackerType == "bug" && (defenderType == "normal" || defenderType == "water" || defenderType == "electric" || defenderType == "ice" || defenderType == "ground" || defenderType == "bug" || defenderType == "rock" || defenderType == "dragon")) {
            baseDamage * 1
        }
        if (attackerType == "bug" && (defenderType == "fire" || defenderType == "fighting" || defenderType == "poison" || defenderType == "flying" || defenderType == "ghost")) {
            baseDamage * 0.5
        }
        if (attackerType == "bug" && (defenderType == "grass" || defenderType == "psychic")) {
            baseDamage * 2
        }
        if (attackerType == "rock" && (defenderType == "normal" || defenderType == "water" || defenderType == "electric" || defenderType == "grass" || defenderType == "poison")) {
            baseDamage * 1
        }
        if (attackerType == "rock" && (defenderType == "fighting" || defenderType == "ground")) {
            baseDamage * 0.5
        }
        if (attackerType == "rock" && (defenderType == "fire" || defenderType == "ice" || defenderType == "flying" || defenderType == "bug")) {
            baseDamage * 2
        }
        if (attackerType == "ghost" && (defenderType == "fire" || defenderType == "water" || defenderType == "electric" || defenderType == "grass" || defenderType == "ice" || defenderType == "fighting" || defenderType == "poison" || defenderType == "ground" || defenderType == "flying" || defenderType == "bug" || defenderType == "rock" || defenderType == "dragon")) {
            baseDamage * 1
        }
        if (attackerType == "ghost" && (defenderType == "psychic" || defenderType == "ghost")) {
            baseDamage * 2
        }
        if (attackerType == "dragon" && (defenderType == "normal" || defenderType == "fire" || defenderType == "water" || defenderType == "electric" || defenderType == "grass" || defenderType == "ice" || defenderType == "fighting" || defenderType == "poison" || defenderType == "ground" || defenderType == "flying" || defenderType == "psychic" || defenderType == "bug" || defenderType == "rock" || defenderType == "ghost")) {
            baseDamage * 1
        }
        if (attackerType == "dragon" && (defenderType == "dragon")) {
            baseDamage * 2
        }
    }
    return baseDamage
}