package ca.project.android_pokemon

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.Navigation.findNavController
import androidx.navigation.fragment.findNavController
import ca.project.android_pokemon.data.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlin.random.Random

/**
 * @author : Wanting Huang, Shirley Maa, Celine Tran
 */



class BattleFragment : Fragment() {
    private val statusFragment = BattleStatusFragment()
    private var myPoke: Poke? = null
    private var gson = Gson()
    private var listCurrentPokemons: ArrayList<Poke?> = ArrayList<Poke?>()
    var opponentPokemon: Pokemon? = null
    lateinit var activePokemon: Poke
    private var damageValue:Int = 0
    private var activeMove: Move? = null
    private var battleMoves: MovesBattle?=null

    private val pokeViewModel: PokeViewModel by viewModels {
        PokeViewModelFactory((activity?.application as PokeApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //add BattleStatusFragment in current fragment's FragmentLayout

        var jsonPoke = arguments?.getString("defaultPokemon")
        var listPokeInTeamJson = arguments?.getString("teamPokes")
        var pokemonImgJson = arguments?.getString("teamPokesImgs")
        var activePokeJson = arguments?.getString("activePoke")

        var bundle = Bundle()
        bundle.putString("teamPokes", listPokeInTeamJson)
        bundle.putString("teamPokesImgs", pokemonImgJson)
        bundle.putString("activePoke", activePokeJson)
        bundle.putString("defaultPokemon", jsonPoke)

        GlobalScope.launch{
            generateOpponent()
        }


        val ft = childFragmentManager.beginTransaction()
        statusFragment.arguments = bundle
        ft.replace(R.id.stateFly, statusFragment)
        ft.commit()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        var listpokemonTeamJson = arguments?.getString("teamPokes")
        if (listpokemonTeamJson != null) {
            var currentPokemonTeam = gson.fromJson<ArrayList<Poke?>>(
                listpokemonTeamJson,
                object : TypeToken<ArrayList<Poke?>>() {}.type
            )
            listCurrentPokemons.addAll(currentPokemonTeam)
        }
        return inflater.inflate(R.layout.fragment_battle, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        getCurrentPokemon()
        getActiveMove()
        getBattleMoves()
    }

    private fun getBattleMoves() {
        if(activeMove != null) {
            pokeViewModel.findMovesBattleByID(activeMove!!.movePokeId).observe(viewLifecycleOwner) { moves ->
                println("-----------MOVESS-------$moves")
                battleMoves = moves
            }
            println("-----------damage value-------$damageValue")
            println("--------this is the opponent pokemon inside damagecomputation---==$opponentPokemon")
        }
    }
    private fun getCurrentPokemon() {
        var activePokemonString = arguments?.getString("activePoke")
        if (activePokemonString != null) {
             activePokemon =gson.fromJson<Poke>(activePokemonString, object : TypeToken<Poke>() {}.type)

        }else{
            activePokemon = listCurrentPokemons[0]!!
        }
        println("------this is the active pokemon-----$activePokemon")
        }

    //generate random opponent pokemon
    private suspend fun generateOpponent() {
        getCurrentTeamPoke()
        var maxLevel = 0
        val rndPokemonNumber = (1..150).random()
        // get the highest level from pokemon team + 5, then plug in maxLevel
        for (pokemon in listCurrentPokemons) {
            if (pokemon != null) {
                if (pokemon.level > maxLevel) {
                    maxLevel = pokemon.level
                }
            }
        }
        var minLevel = maxLevel
        //get the lowest level from pokemon team - 5, then plug in minLevel
        for (pokemon in listCurrentPokemons) {
            // get the highest level from pokemon team + 5, then plug in maxLevel
            if (pokemon != null) {
                if (pokemon.level < minLevel) {
                    minLevel = pokemon.level
                }
            }
        }
        val rndLevel = (minLevel..maxLevel).random()

        GlobalScope.launch(Dispatchers.IO){
            opponentPokemon = createPokemon(rndLevel,"$rndPokemonNumber","opponent")
            println("--------this is the opponent pokemon---==$opponentPokemon")
        }
    }

    private fun getCurrentTeamPoke() {
        // get pokmon in current team
        var listPokeInTeam = arguments?.getString("teamPokes")
        if (listPokeInTeam != null) {
            var listPokesInCurrentTeam = gson.fromJson<ArrayList<Poke>>(
                listPokeInTeam,
                object : TypeToken<ArrayList<Poke>>() {}.type
            )
            if (listPokesInCurrentTeam != null) {
                listCurrentPokemons.addAll(listPokesInCurrentTeam)
            }
        }
    }


    @SuppressLint("SuspiciousIndentation")
    fun openDialog(move: Moves) {
        val builder = AlertDialog.Builder(activity)
        builder.setTitle(getString(R.string.newMove) + move.Name)
        //prompt player with name of move and ask if they want to learn it
        builder.setMessage(getString(R.string.newMoveMsg))
        //if he player accepts
        builder.setPositiveButton(getString(R.string.yes)) { dialog, _ ->
            //get total moves in current list
            val totalMoves = IntroSequence().newPokemon?.moves?.size
            // if total moves is less than 4 moves, simply add the move to the pokemon’s list of moves.
            if (totalMoves != null) {
                if (totalMoves < 4) {
                    IntroSequence().newPokemon?.moves?.add(move)
                    Toast.makeText(this.context, R.string.moveAddedMgs, Toast.LENGTH_SHORT).show()
                    dialog.cancel()
                }
                //else, prompt player to choose one of the pokemon’s existing moves to replace with.
                else {
                    test(move)
                }
            }
            dialog.cancel()
        }
        //If the player refuses to learn the move, nothing happens.
        builder.setNegativeButton(getString(R.string.no)) { dialog, _ -> dialog.cancel() }
        val alert = builder.create()
        alert.show()
    }

    private fun test(move: Moves) {
        val pokemon = IntroSequence().newPokemon
        val arrLOptions: ArrayList<String> = ArrayList()
        //get existing list of moves print it
        if (pokemon != null) {
            for (i in 0 until pokemon.moves.size) {
                arrLOptions.add(pokemon.moves[i].Name)
            }
        }
        val alertDialog = AlertDialog.Builder(activity)
        alertDialog.setTitle("${getString(R.string.changeMoveMsg)} $move")
        alertDialog.setSingleChoiceItems(arrLOptions.toTypedArray(), 0) { dialog, i ->
            pokemon?.moves?.add(move)
            pokemon?.moves?.removeAt(i)
            Toast.makeText(
                this.context,
                "${arrLOptions[i]}${getString(R.string.replaceMoveMsg)} $move",
                Toast.LENGTH_SHORT
            ).show()
            dialog.dismiss()
        }
        val customAlertDialog = alertDialog.create()
        customAlertDialog.show()
    }

    fun getActiveMove(){

        var activeMoveJson = arguments?.getString("activeMove")
        if(activeMoveJson != null ){
            activeMove = gson.fromJson<Move>(activeMoveJson, object : TypeToken<Move>(){}.type)
            println("active "+activeMove)
        }
        var test:Poke? = null
        lifecycleScope.launch{
            val deffered = async(Dispatchers.IO){
                test = pokeViewModel.findByName("13").value
            }
            deffered.await()
           println("data testing****** "+ test)
        }
    }

    // gets the last pokemon from current list that has hp > 0 active pokemon
    private fun getActivePokemon():Boolean{
        var noMorePokemon = true
        for(pokemon in listCurrentPokemons){
            if (pokemon != null) {
                if(pokemon.currentHp > 0){
                    activePokemon = pokemon
                    noMorePokemon = false
                }
            }
        }
        return noMorePokemon
    }

    //This function performs the battle actions during the game. should be called after user exits from fightfragment
    private fun battlePhaseFight(){
        var activePKCurrentHP = activePokemon.currentHp
        var opponentPKCurrentHP = opponentPokemon?.currentHP

        if (opponentPKCurrentHP != null) {
            if(activePKCurrentHP !=0 || opponentPKCurrentHP.toInt()!=0){
                var speedPoke = activePokemon.baseStatSpeed
                var speedPokemon = opponentPokemon?.baseStatSpeed
                //pokemon with higher speed gets to perform first
                val isSuccessful:Boolean?
                //check if activepk speed is higher than opponent
                if(speedPoke < speedPokemon!!){
                    //passes through random boolean generator according to their move accuracy
                    isSuccessful = opponentPokemon?.moves?.get(0)?.Accuracy?.let { getRandomBoolean(it.toFloat()) }

                    if(isSuccessful!=true){
                        //display toast for missed move
                        Toast.makeText(context, R.string.moveMissed, Toast.LENGTH_SHORT)
                            .show()
                    } else{
                        //move succeeded, compute damage
                        opponentPokemon?.let { computeDamagePokemon(it,activePokemon,
                            opponentPokemon!!.moves,pokeViewModel) }
                        //reduce currentHP by damageValue
                        activePKCurrentHP -= damageValue
                    }
                }
                //when opponent pk is higher than active pk
                else{
                    //passes through random boolean generator according to their move accuracy
                    isSuccessful = battleMoves?.accuracy?.let { getRandomBoolean(it.toFloat()) }

                    if(isSuccessful!=true){
                        //display toast for missed move
                        Toast.makeText(context, R.string.moveMissed, Toast.LENGTH_SHORT)
                            .show()
                    } else{
                        //move succeeded, compute damage
                        damageValue = opponentPokemon?.let { battleMoves?.let { it1 -> computeDamagePoke(activePokemon, it, it1, pokeViewModel) } }!!
                        //reduce currentHP by damageValue
                        opponentPKCurrentHP -= damageValue

                }}
        }
            if(activePKCurrentHP<=0) {
                //call a method that goes through list of current and assign the first pokemon that has current hp more than 0
                //if return true, then game ends and player is returned to main game menu
                if (getActivePokemon()) {
                    findNavController().popBackStack()
                }
            }
            if (opponentPKCurrentHP<= 0){
            //activepokemon gains experience
                val expGain = activePokemon.baseExperienceReward + 0.3 * (opponentPokemon?.baseExperienceReward!!) * (opponentPokemon?.level!!)
                //update the db provide currentpkmn id and get update experience of that pokemon
                //---
                //call the prompt to check if level also increase
                updateLevel(expGain.toInt(),activePokemon,pokeViewModel)
            //return to main game menu
            findNavController().popBackStack()
        }
    }

    }

    private fun getRandomBoolean(p: Float): Boolean {
        return Random.nextFloat() < p
    }

}