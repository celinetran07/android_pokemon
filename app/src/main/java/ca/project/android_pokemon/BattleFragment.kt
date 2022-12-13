package ca.project.android_pokemon

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import ca.project.android_pokemon.data.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.async
import kotlin.collections.ArrayList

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
    }

    //how to access movesbattlebyname?
    private fun getDamageComputation() {
        lifecycleScope.launch {
            withContext(Dispatchers.Main) {
                activeMove?.let {
                    pokeViewModel.findMovesBattleByID(it.movePokeId)
                        .observe(viewLifecycleOwner) { moves ->
                            println("-----------MOVESS-------" + moves.damageClass)
//                        damageValue = opponentPokemon?.let { it1 ->
//                            computeDamagePoke(
//                                activePokemon,
//                                it1, moves, pokeViewModel
//                            )
//                        }!!
//                        println("-----DAMAGE COMPUTATION--$damageValue")
                        }
                }
            }
        }
    }

    private fun getCurrentPokemon() {
        var activePokemonString = arguments?.getString("activePoke")
        if (activePokemonString != null) {
             activePokemon =gson.fromJson<Poke>(activePokemonString, object : TypeToken<Poke>() {}.type)

        }else{
            activePokemon = listCurrentPokemons[0]!!
        }
        println("------this is the active pokemon-----  $activePokemon")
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
//            var opponent = Opponent()
//            opponent.fetchOpponent("$rndPokemonNumber",rndLevel)
//            println("intro oppoenent move----------"+opponent.moves[1].move)

            opponentPokemon = createPokemon(rndLevel,"$rndPokemonNumber","opponent")
            println("--------this is the opponent pokemon---$opponentPokemon")
            getDamageComputation()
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

}