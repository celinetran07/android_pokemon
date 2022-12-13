package ca.project.android_pokemon

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import ca.project.android_pokemon.data.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlin.collections.ArrayList


class BattleFragment : Fragment() {
    private val statusFragment = BattleStatusFragment()
    private val fightFragment = FightFragment()
    private var myPoke: Poke? = null
    private var gson = Gson()
    lateinit var opponentPokemon: Poke
    lateinit var activePokemon: Poke

    private val pokeViewModel: PokeViewModel by viewModels {
        PokeViewModelFactory((activity?.application as PokeApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        myPoke = gson.fromJson<Poke>(jsonPoke, Poke::class.java)
//        Log.d("BattleFragment-------------", myPoke.toString())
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


        getActiveMove()
        val ft = childFragmentManager.beginTransaction()
        statusFragment.arguments = bundle
        ft.replace(R.id.stateFly, statusFragment)
        ft.commit()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        generateOpponent()
       return inflater.inflate(R.layout.fragment_battle, container, false)

    }

    //generate random opponent pokemon
    private fun generateOpponent(){
        val maxLevel = 0
        val minLevel = 0
        val rndPokemonNumber = (1..150).random()
        //go through pokemon team
        // get the highest level from pokemon team + 5, then plug in maxLevel
        //get the lowest level from pokemon team - 5, then plug in minLevel

        val rndLevel = (minLevel..maxLevel).random()
        //opponentPokemon = createPokemon(rndLevel,rndPokemonNumber)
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
            val totalMoves = IntroSequence().newPokemon.moves.size
            // if total moves is less than 4 moves, simply add the move to the pokemon’s list of moves.
            if (totalMoves < 4) {
                IntroSequence().newPokemon.moves.add(move)
                Toast.makeText(this.context, R.string.moveAddedMgs, Toast.LENGTH_SHORT).show()
                dialog.cancel()
            }
            //else, prompt player to choose one of the pokemon’s existing moves to replace with.
            else {
                test(move)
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
        for (i in 0 until pokemon.moves.size) {
            arrLOptions.add(pokemon.moves[i].Name)
        }
        val alertDialog = AlertDialog.Builder(activity)
        alertDialog.setTitle("${getString(R.string.changeMoveMsg)} $move")
        alertDialog.setSingleChoiceItems(arrLOptions.toTypedArray(), 0) { dialog, i ->
            pokemon.moves.add(move)
            pokemon.moves.removeAt(i)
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
            var activeMove = gson.fromJson<Move>(activeMoveJson, object : TypeToken<Move>(){}.type)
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