package ca.project.android_pokemon

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.DialogInterface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import ca.project.android_pokemon.data.*
import ca.project.android_pokemon.databinding.FragmentIntroSequenceBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import kotlin.math.floor
import kotlin.math.pow


/**
 * A simple [Fragment] subclass.
 * Use the [IntroSequence.newInstance] factory method to
 * create an instance of this fragment.
 */
class IntroSequence () : Fragment() {
    private var _binding: FragmentIntroSequenceBinding? = null
    private var outputJsonPokemon = JSONObject.NULL
    private var outputJsonMoves = JSONObject.NULL
    public lateinit var newPokemon: Pokemon
    private lateinit var initialMoveSList: JSONArray
    private var gson  = Gson()
    private val pokeViewModel: PokeViewModel by viewModels {
        PokeViewModelFactory((activity?.application as PokeApplication).repository)
    }

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentIntroSequenceBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonSecond.setOnClickListener {
            val bundle = Bundle()
            createFirstPKM()
//                if ( view != null){
//                pokeViewModel.findByName(name).observe(viewLifecycleOwner) { poke ->
//                    if (poke != null) {
//                        println("----------" + poke.name + ", " + poke.level)
//                    }
//                }
//                }

                var pokemon = gson.toJson(newPokemon, object : TypeToken<Pokemon>() {}.type)
                bundle.putString("defaultPokemon", pokemon)
                view.findNavController().navigate(R.id.action_SecondFragment_to_MainMenu, bundle)
        }
    }

    //CREATING NEW USER POKEMON
    private fun createFirstPKM() {
        var species = ""
        when (binding.pokemonRg.checkedRadioButtonId) {
            R.id.bulbasaur_btn -> species = "bulbasaur"
            R.id.charmander_btn -> species = "charmander"
            R.id.squirtle_btn -> species = "squirtle"
        }
        var name = binding.pkNameEt.text.toString()
        createPokemon(5, species, name)
        println("-------------pokemon---${newPokemon}")
        updateLevel(2621)
        println("---------new----pokemon---${newPokemon}")

//shirley-----------------------------call fetch data-------------------------------
        lifecycleScope.launch {
            activity?.let { handleThreading(species, pokeViewModel, it.applicationContext) }
            pokeViewModel.updateName(name, species)
        }
//            pokeViewModel.updateLevel(10, name)
//            pokeViewModel.updateHp(30, name )
//            pokeViewModel.updateStatistic(0,100,0,0,0,0,0,name)
//            }
//        }

        Toast.makeText(this.context, R.string.createdMsg, Toast.LENGTH_SHORT).show()

//        lifecycleScope.launch {
//            pokeViewModel.findMovesBattleByID(1).observe(viewLifecycleOwner) { poke ->
//                Log.d("findByMoveBattle---------", poke.name)
//            }
//        }
}

    //gets attributes from json file and provided name,level and species to create new pokemon
    private fun createPokemon( level: Int, species: String, pName: String = "") {
        readFile(species, "pokemon")
        var name = ""
        val jsonObject = outputJsonPokemon as JSONObject

        val experience = (jsonObject.get("baseExperienceReward") as Int).toDouble().pow(3.0).toInt()

        val maxHP = ((jsonObject.get("baseStateMaxHp") as Number).toFloat() * (50 + level) / 50)
        val currentHP = ((jsonObject.get("baseStateMaxHp") as Number).toFloat() * (50 + level) / 50)
        val attack = ((jsonObject.get("baseStateAttack") as Number).toFloat() * (50 + level) / 50)
        val defense = ((jsonObject.get("baseStatDefense") as Number).toFloat() * (50 + level) / 50)
        val specialAttack = ((jsonObject.get("baseStatSpecialAttack") as Number).toFloat() * (50 + level) / 50)
        val specialDefence = ((jsonObject.get("baseStatSpecialDefense") as Number).toFloat() * (50 + level) / 50)
        val speed = ((jsonObject.get("baseStatSpeed") as Number).toFloat() * (50 + level) / 50)

        val pokemonNumber = jsonObject.get("pokemonNumber") as Int
        val types = jsonObject.getJSONArray("types") as JSONArray
        initialMoveSList = jsonObject.getJSONArray("moves") as JSONArray
        val moves = getMoves(initialMoveSList, level)

        if (pName == "")
            name = species
        else
            name = pName

        // create the pokemon
        newPokemon = Pokemon(
            species, name, level, experience, types, maxHP, currentHP, attack,
            defense, specialAttack, specialDefence, speed, pokemonNumber, moves
        )
    }


    //Reads the json file of the species or moves provided and initializes a global variable
    private fun readFile(filename: String, fileType: String) {
        val jsonData = resources.openRawResource(
            resources.getIdentifier(filename, "raw", context?.packageName)
        ).bufferedReader().use { it.readText() }

        if (fileType.equals("pokemon", true)) {
            outputJsonPokemon = JSONObject(jsonData)
        } else {
            outputJsonMoves = JSONObject(jsonData)
        }
    }


    //Choose 4 unique moves from the pokemon’s move list.
    // You should only choose moves whose required level is less than or equal to the pokemon’s level.
    // If there are less than 4 unique moves meeting this criteria, those are the only moves the pokemon will know.
    // For each move, set it’s data as specified, unchanged from the underlying json file.
    private fun getMoves(moves: JSONArray, pkLevel: Int): ArrayList<Moves> {
        val newPokemonMovesArray = ArrayList<Moves>()
        var moveCount = 0

        for (i in 0 until moves.length()) {
            val level = moves.getJSONObject(i).get("level_learned_at") as Int
            if (moveCount < 5) {
                if (level <= pkLevel) {
                    val move = moves.getJSONObject(i).get("move")
                    readFile(move as String, "move")
                    val jsonObject = outputJsonMoves as JSONObject
                    val newMove = addMove(jsonObject)
                    newPokemonMovesArray.add(newMove)
                    moveCount++
                }
            }
        }
        return newPokemonMovesArray
    }

    private fun addMove(jsonObject: JSONObject): Moves {
        val accuracy = jsonObject.get("accuracy") as Int
        val power = jsonObject.get("power") as Int
        val damageClass = jsonObject.get("damageClass") as String
        val type = jsonObject.get("type") as String
        val target = jsonObject.get("target") as String
        val ailmentChance = jsonObject.get("ailmentChance") as Int
        val category = jsonObject.get("category") as String
        val heal = jsonObject.get("heal") as Int
        val maxPP = jsonObject.get("maxPP") as Int
        val name = jsonObject.get("name") as String

        return Moves(
            accuracy, ailmentChance, category, damageClass,
            heal, maxPP, name, power, type, target
        )
    }

//
    //call whenever the experience increases
    private fun updateLevel(experience: Int) {
        val newLevel = floor(experience.toDouble().pow(1 / 3.toDouble())).toInt()
        val oldLevel = newPokemon.level
        val oldMaxHP = newPokemon.maxHP
        val oldAttack = newPokemon.attack
        val oldDefense = newPokemon.defense
        val oldSA = newPokemon.specialAttack
        val oldSD = newPokemon.specialDefense
        val oldSpeed = newPokemon.speed
    //level has increased if it is not equal to the current level
        if(newLevel > oldLevel){
            newPokemon.level = newLevel
            newPokemon.maxHP = oldMaxHP + (oldMaxHP/(50+oldLevel))
            newPokemon.attack = oldAttack  + (oldAttack/(50+oldLevel))
            newPokemon.defense = oldDefense + (oldDefense/(50+oldLevel))
            newPokemon.specialAttack = oldSA + (oldSA/(50+oldLevel))
            newPokemon.specialDefense = oldSD + (oldSD/(50+oldLevel))
            newPokemon.speed = oldSpeed + (oldSpeed/(50+oldLevel))
            updateMoves()
        }
    }

//    If there is a move on this list for which the required level is equal to the pokemon’s new level, the pokemon can learn that move:
//    o	Prompt the player with the name of the move, and ask if they would like to learn it
//    o	If the player refuses to learn the move, nothing happens.
//    o	If the player accepts to learn the move, and the pokemon has fewer than 4 moves, simply add the move to the pokemon’s list of moves.
//    o	If the player accepts to learn the move but already has 4 moves, prompt the player to choose one of the pokemon’s existing moves to replace with.
    private fun updateMoves(){
            //loop through the moves old moves list
            for (i in 0 until initialMoveSList.length()) {
                var moveLevel = initialMoveSList.getJSONObject(i).get("level_learned_at") as Int
            //check if the level of the move is equal to the pokemon level
            if(moveLevel == newPokemon.level) {
                openDialog(initialMoveSList.getJSONObject(i))


            }
                   }
    }
    @SuppressLint("SuspiciousIndentation")
    private fun openDialog(moveObj: JSONObject){
        var move = moveObj.get("move") as String
        var builder = AlertDialog.Builder(activity)
        builder.setTitle(getString(R.string.newMove)+ move)
        //prompt player with name of move and ask if they want to learn it
        builder.setMessage(getString(R.string.newMoveMsg))
        //if he player accepts
        builder.setPositiveButton(getString(R.string.yes),DialogInterface.OnClickListener{ dialog, _ ->
            //get total moves in current list
            val totalMoves = newPokemon.moves.size
            // if total moves is less than 4 moves, simply add the move to the pokemon’s list of moves.
            if(totalMoves<4){
                readFile(move, "move")
                val jsonObject = outputJsonMoves as JSONObject
                newPokemon.moves.add(addMove(jsonObject))
                Toast.makeText(this.context, R.string.moveAddedMgs, Toast.LENGTH_SHORT).show()
                dialog.cancel()
            }
            //else, prompt player to choose one of the pokemon’s existing moves to replace with.
            else{
            test(move)
            }
            dialog.cancel()
        })
        //If the player refuses to learn the move, nothing happens.
        builder.setNegativeButton(getString(R.string.no)) { dialog, _ ->
            dialog.cancel()
        }
        val alert = builder.create()
        alert.show()
    }

private fun test(move:String){
    var arrLOptions : ArrayList<String> = ArrayList()
    //get existing list of moves print it
    for (i in 0 until newPokemon.moves.size){
        arrLOptions.add(newPokemon.moves[i].Name)
    }
    val alertDialog = AlertDialog.Builder(activity)
    alertDialog.setMessage(getString(R.string.changeMoveMsg) +" "+ move)
    alertDialog.setSingleChoiceItems(arrLOptions.toTypedArray(), 0) { dialog, i ->
        Toast.makeText(this.context,"${arrLOptions[i]}${R.string.replaceMoveMsg} $move", Toast.LENGTH_SHORT).show()
        //remove old and add new move
        dialog.dismiss()
    }
    alertDialog.setNegativeButton("Cancel") { _, _ -> }
    val customAlertDialog = alertDialog.create()
    customAlertDialog.show()
}
}