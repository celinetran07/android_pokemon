package ca.project.android_pokemon

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import ca.project.android_pokemon.data.*
import ca.project.android_pokemon.databinding.FragmentIntroSequenceBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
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
    private lateinit var newPokemon: Pokemon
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
            var pokemon = gson.toJson(newPokemon, object : TypeToken<Pokemon>() {}.type)
            bundle.putString("defaultPokemon", pokemon)
            view.findNavController().navigate(R.id.action_SecondFragment_to_MainMenu, bundle)

        }
//      access database ???
        lifecycleScope.launch {
            pokeViewModel.findBySpecies("charmander").observe(viewLifecycleOwner) { poke ->
               if(poke != null) {
                   Log.d("findBySpecies---------", poke.name + ", " + poke.types.toString())
               }
            }
        }
        }

    //CREATING NEW USER POKEMON
    private fun createFirstPKM(){
        var species = ""
        when (binding.pokemonRg.checkedRadioButtonId){
            R.id.bulbasaur_btn-> species = "charmander"
            R.id.charmander_btn -> species = "bulbasaur"
            R.id.squirtle_btn -> species = "squirtle"
        }
        val name = binding.pkNameEt.text.toString()
        createPokemon(5, species,name)
//shirley-----------------------------call fetch data-------------------------------
        GlobalScope.launch{

            activity?.let { handleThreading(species, pokeViewModel, it.applicationContext) }

            activity?.let { handleThreading("charmander", pokeViewModel, it.applicationContext) }
            activity?.let { handleThreading("squirtle", pokeViewModel, it.applicationContext) }
            activity?.let { handleThreading("ivysaur", pokeViewModel, it.applicationContext) }
            activity?.let { handleThreading("charmeleon", pokeViewModel, it.applicationContext) }
            activity?.let { handleThreading("charizard", pokeViewModel, it.applicationContext) }
            activity?.let { handleThreading("wartortle", pokeViewModel, it.applicationContext) }
            activity?.let { handleThreading("blastoise", pokeViewModel, it.applicationContext) }



            pokeViewModel.updateName( name, species)

//            pokeViewModel.updateLevel(10, name)
//            pokeViewModel.updateHp(30, name )
//            pokeViewModel.updateStatistic(0,100,0,0,0,0,0,name)

//            withContext(Dispatchers.Main) {}
        }
        Toast.makeText(this.context, R.string.createdMsg, Toast.LENGTH_SHORT).show()
//        lifecycleScope.launch{
//            pokeViewModel.findMovesBattleByID(1).observe(viewLifecycleOwner){
////                    poke-> Log.d("findByMoveBattle---------",poke.damageClass+", "+poke.name)
//            }
//        }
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

    //gets attributes from json file and provided name,level and species to create new pokemon
    private fun createPokemon( level: Int, species: String, pName: String = "") {
        readFile(species, "pokemon")
        var name = ""
        val jsonObject = outputJsonPokemon as JSONObject

        val experience = (jsonObject.get("baseExperienceReward") as Int).toDouble().pow(3.0).toInt()
        val maxHP = (jsonObject.get("baseStateMaxHp") as Int) * (50 + level) / 50
        val currentHP = (jsonObject.get("baseStateMaxHp") as Int) * (50 + level) / 50
        val attack = (jsonObject.get("baseStateAttack") as Int) * (50 + level) / 50
        val defense = (jsonObject.get("baseStatDefense") as Int) * (50 + level) / 50
        val specialAttack = (jsonObject.get("baseStatSpecialAttack") as Int) * (50 + level) / 50
        val specialDefence = (jsonObject.get("baseStatSpecialDefense") as Int) * (50 + level) / 50
        val speed = (jsonObject.get("baseStatSpeed") as Int) * (50 + level) / 50
        val pokemonNumber = jsonObject.get("pokemonNumber") as Int
        val types = jsonObject.getJSONArray("types") as JSONArray
        val moves = getMoves(jsonObject.getJSONArray("moves") as JSONArray, level)

        if(pName == "")
            name = species
        else
            name = pName

        // create the pokemon
        newPokemon = Pokemon(
            species, name, level, experience, types, maxHP, currentHP, attack,
            defense, specialAttack, specialDefence, speed, pokemonNumber, moves
        )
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

                    newPokemonMovesArray.add(
                        Moves(
                            accuracy, ailmentChance, category, damageClass,
                            heal, maxPP, name, power, type, target
                        )
                    )
                    moveCount++
                }
            }
        }
        return newPokemonMovesArray
    }


    //not sure it should should return the level or set the level and return nothing?
//    private fun updateLevel(experience: Int): Int {
//        return Math.floor(experience.toDouble().pow(1 / 3.toDouble())).toInt()
//    }



}