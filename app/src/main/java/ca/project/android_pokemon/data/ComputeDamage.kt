package ca.project.android_pokemon.data

import androidx.fragment.app.viewModels
/// update to database
//    pokeViewModel.updateStatistic(pokemon.baseExperienceReward,
//        pokemon.baseStatDefense, pokemon.baseStatSpecialAttack,
//        pokemon.baseStatSpecialDefense, pokemon.baseStatSpeed, pokemon.baseStateAttack,
//        pokemon.baseStateMaxHp, pokemon.name)
//        // update level
//    pokeViewModel.updateLevel(newLevel, pokemon.name)

fun computeDamagePoke(attacker:Poke, defender: Pokemon, move:MovesBattle, pokeViewModel: PokeViewModel):Int{
    var baseDamage = 0
    //get the damage class from the move of attacker and store it into a variable
    val attackerMoves = pokeViewModel.findMovesBattleByID(attacker.pokemonNumber).value
    val attackerDamageClass = attackerMoves?.damageClass!!
    //if damageClass == physical,

   // (if attackerDamageClass == "PHYSICAL"){

    baseDamage = (1/ 50)*(((2*attacker.level)/5)+2)*(attackerMoves.power)*(attacker.baseStateAttack)/(defender.baseStatDefense.toInt()) + 2
   // }
    //base damage=1/50 ((2*AttackerLevel)/5+2)*Move's Power*  (Attacker's Attack Stat)/(Defender's Defense Stat)  +2
    //if damageClass == special
    // base damage=1/50 ((2*AttackerLevel)/5+2)*Move's Power*  (Attacker's Special Attack Stat)/(Defender's Special Defense Stat)+2
    //loop through attackers types and check if == receiver move type
    // if yes, multiply basedamage * 1.5
    //vAL ATTACKING TYPE
    //VAL DEFENDING TYPE
    //basedamage =
    //if attacker(move type of attacker) == "normal" and defender(defender type) == (normal,fire,water,electric,grass,ice,fighting,poison,ground,flying,psychic, bug,dragon) basedamage *1
    //if attacker(move type of attacker) == "normal" and defender(defender type) == (rock), then basedamage*0.5

    //if attacker(move type of attacker) == "normal" and defender(defender type) == (ghost),
    //or attacker(move type of attacker) == "electric" and defender(defender type) == (ground),
    //or attacker(move type of attacker) == "FIGHTING" and defender(defender type) == (ghost),
    //or attacker(move type of attacker) == "ground" and defender(defender type) == (flying),
    //or attacker(move type of attacker) == "ghost" and defender(defender type) == (normal) then basedamage * 0

    //if attacker(move type of attacker) == "fire" and defender(defender type) == (normal,electric,fighting,poison,ground,flying,psychic,ghost), then basedamage*1
    //if attacker(move type of attacker) == "fire" and defender(defender type) == (fire.water,rpck,dragon), then basedamage*0.5
    //if attacker(move type of attacker) == "fire" and defender(defender type) == (grass,ice,bug), then basedamage*2

    // if attacker(move type of attacker) == "water" and defender(defender type) == (rockwater,grass,dgon), then basedamage*0.5f
    //if attacker(move type of attacker) == "water" and defender(defender type) == (fire,ground,rock), then basedamage*2
    //if attacker(move type of attacker) == "water" and defender(defender type) == (normal,electric,ice,fighting,poinson,poison,flying,psychoc,bug,ghost), then basedamage*1

    //if attacker(move type of attacker) == "electric" and defender(defender type) == (normal,fire,ice,fighting,poison,psychic,bug,rock,ghost), then basedamage*1
    //if attacker(move type of attacker) == "electric" and defender(defender type) == (water,flying), then basedamage*2
    //if attacker(move type of attacker) == "electric" and defender(defender type) == (electric,grass,dragon) then basedamage*0.5

    //if attacker(move type of attacker) == "grass" and defender(normal,electric.ice.ffighting.psychic.ghost), then basedamage*1
    //if attacker(move type of attacker) == "grass" and defender(defender type) == (fire.grass.poison,flying,bug.dragon), then basedamage*0.5
    //if attacker(move type of attacker) == "grass" and defender(defender type) == (water,ground,rock), then basedamage*2

    //if attacker(move type of attacker) == "ice" and defender(defender type) == (normal,electric,fighting.poison.psychic.bug.rock.ghost), then basedamage*1
    //if attacker(move type of attacker) == "ice" and defender(defender type) == (fire,water,ice), then basedamage*0.5
    //if attacker(move type of attacker) == "ice" and defender(defender type) == (grass,ground,flying,dradon), then basedamage*2

    //if attacker(move type of attacker) == "fightting" and defender(defender type) == (fire,water,electric.grass,fighting,ground.dragon), then basedamage*1
    //if attacker(move type of attacker) == "fightting" and defender(defender type) == (poison,flying,psychic,bug), then basedamage*0.5
    //if attacker(move type of attacker) == "fightting" and defender(defender type) == (normal,ice,rock), then basedamage*2

    //if attacker(move type of attacker) == "poison" and defender(defender type) == (normal,fire,water,elctric.ice,fighting,flying,psychic,bug.dragon), then basedamage*1
    //if attacker(move type of attacker) == "poison" and defender(defender type) == (poison,flying,psychic,bug), then basedamage*0.5
    //if attacker(move type of attacker) == "poison" and defender(defender type) == (grass), then basedamage*2

    //if attacker(move type of attacker) == "ground" and defender(defender type) == (normal,water.ice,fighting.ground,psychic,ghost,dragon), then basedamage*1
    //if attacker(move type of attacker) == "ground" and defender(defender type) == (grass,bugs), then basedamage*0.5
    //if attacker(move type of attacker) == "ground" and defender(defender type) == (fire,electric.poison,rock), then basedamage*2

    //if attacker(move type of attacker) == "flying" and defender(defender type) == (normal,fire.water.ice.poison,ground,flying,spychic,ghost,dragon), then basedamage*1
    //if attacker(move type of attacker) == "flying" and defender(defender type) == (electric,rock), then basedamage*0.5
    //if attacker(move type of attacker) == "flying" and defender(defender type) == (grass,fighting,,bug), then basedamage*2

    //if attacker(move type of attacker) == "phsychic" and defender(defender type) == (normal,fire,water,electic,grass,ice,ground,flying,bug,rock,ghost,dragon), then basedamage*1
    //if attacker(move type of attacker) == "phsychic" and defender(defender type) == (psyhcic), then basedamage*0.5
    //if attacker(move type of attacker) == "phsychic" and defender(defender type) == (fighting,,poison), then basedamage*2

    //if attacker(move type of attacker) == "bug" and defender(defender type) == (normal,water,electric,ice,ground,bug,rock,dradon), then basedamage*1
    //if attacker(move type of attacker) == "bug" and defender(defender type) == (fire,fighting,poison,flying,ghost), then basedamage*0.5
    //if attacker(move type of attacker) == "bug" and defender(defender type) == (grass,phsycic), then basedamage*2

    //if attacker(move type of attacker) == "rock" and defender(defender type) == (normal,water,electric,grass,poison,), then basedamage*1
    //if attacker(move type of attacker) == "rock" and defender(defender type) == (fighting,ground), then basedamage*0.5
    //if attacker(move type of attacker) == "rock" and defender(defender type) == (fire,ice,flying,ks), then basedamage*2


    //if attacker(move type of attacker) == "ghost" and defender(defender type) == (fire,water,electric,grass.ice.fighting.poison,ground,flying,bug.rock.dragon), then basedamage*1
    //if attacker(move type of attacker) == "ghost" and defender(defender type) == (psychic,ghost), then basedamage*2

    //if attacker(move type of attacker) == "dragon" and defender(defender type) == (normal,fire,water,electric.grass.ice.fighting.poison.ground.flying.psychic,bug.rock.ghost), then basedamage*1
    //if attacker(move type of attacker) == "dragon" and defender(defender type) == (dragon), then basedamage*2
return 0
}

fun computeDamagePokemon(attacker:Poke, defender: Pokemon, pokeViewModel: PokeViewModel){}