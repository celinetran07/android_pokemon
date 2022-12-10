package ca.project.android_pokemon

import android.annotation.SuppressLint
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
import java.util.*
import kotlin.math.pow


/**
 * A simple [Fragment] subclass.
 * Use the [IntroSequence.newInstance] factory method to
 * create an instance of this fragment.
 */
class IntroSequence() : Fragment() {
    private var _binding: FragmentIntroSequenceBinding? = null
    private var outputJsonPokemon = JSONObject.NULL
    public var outputJsonMoves = JSONObject.NULL
    public lateinit var newPokemon: Pokemon
    public lateinit var initialMovesList: JSONArray
    private var gson = Gson()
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

            val pokemon = gson.toJson(newPokemon, object : TypeToken<Pokemon>() {}.type)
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
        val name = binding.pkNameEt.text.toString()
        createPokemon(5, species, name)

        // updateLevel(2621)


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
    private fun createPokemon(level: Int, species: String, pName: String = "") {
        readFile(species, "pokemon")
        var name = ""
        val jsonObject = outputJsonPokemon as JSONObject

        val experience = (jsonObject.get("baseExperienceReward") as Int).toDouble().pow(3.0).toInt()

        val maxHP = ((jsonObject.get("baseStateMaxHp") as Number).toFloat() * (50 + level) / 50)
        val currentHP = ((jsonObject.get("baseStateMaxHp") as Number).toFloat() * (50 + level) / 50)
        val attack = ((jsonObject.get("baseStateAttack") as Number).toFloat() * (50 + level) / 50)
        val defense = ((jsonObject.get("baseStatDefense") as Number).toFloat() * (50 + level) / 50)
        val specialAttack =
            ((jsonObject.get("baseStatSpecialAttack") as Number).toFloat() * (50 + level) / 50)
        val specialDefence =
            ((jsonObject.get("baseStatSpecialDefense") as Number).toFloat() * (50 + level) / 50)
        val speed = ((jsonObject.get("baseStatSpeed") as Number).toFloat() * (50 + level) / 50)

        val pokemonNumber = jsonObject.get("pokemonNumber") as Int
        val types = jsonObject.getJSONArray("types") as JSONArray
        initialMovesList = jsonObject.getJSONArray("moves") as JSONArray
        val moves = getMoves(initialMovesList, level)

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
    @SuppressLint("DiscouragedApi")
    fun readFile(filename: String, fileType: String) {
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
}
