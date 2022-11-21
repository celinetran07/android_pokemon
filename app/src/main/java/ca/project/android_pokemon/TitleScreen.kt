package ca.project.android_pokemon

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import ca.project.android_pokemon.data.Pokemon
import org.json.JSONArray
import org.json.JSONObject
import kotlin.math.pow
import ca.project.android_pokemon.databinding.FragmentTitleBinding
import kotlin.math.pow

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class TitleScreen : Fragment() {

    private var _binding: FragmentTitleBinding? = null
    private var outputJsonString = JSONObject.NULL
    private lateinit var newPokemon: Pokemon

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentTitleBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonFirst.setOnClickListener {
            findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
        }

        //EXAMPLE CREATING NEW POKEMON
        createPokemon("Bob", 5, "bulbasaur")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    //Reads the json file of the species provided and initializes a global variable
    private fun readFile(species: String) {
        val jsonData = resources.openRawResource(
            resources.getIdentifier(species, "raw", context?.packageName)
        ).bufferedReader().use { it.readText() }

        outputJsonString = JSONObject(jsonData)
    }

    //gets attributes from json file and provided name,level and species to create new pokemon
    private fun createPokemon(name: String, level: Int, species: String) {
        readFile(species)
        val jsonObject = outputJsonString as JSONObject

        val experience = jsonObject.get("baseExperienceReward") as Int
        val attack = jsonObject.get("baseStateAttack") as Int
        val defense = jsonObject.get("baseStatDefense") as Int
        val maxHP = jsonObject.get("baseStateMaxHp") as Int
        val specialAttack = jsonObject.get("baseStatSpecialAttack") as Int
        val specialDefence = jsonObject.get("baseStatSpecialDefense") as Int
        val speed = jsonObject.get("baseStatSpeed") as Int
        val pokemonNumber = jsonObject.get("pokemonNumber") as Int
        val currentHP = jsonObject.get("baseStateMaxHp") as Int

        val types = jsonObject.getJSONArray("types") as JSONArray
        val moves = jsonObject.getJSONArray("moves") as JSONArray

//        for(i in 0 until moves.length()){
//            val move = moves.getJSONObject(i).get("move")
//        }

        // create the pokemon
        newPokemon = Pokemon(
            species,
            name,
            level,
            experience,
            types,
            maxHP,
            currentHP,
            attack,
            defense,
            specialAttack,
            specialDefence,
            speed,
            pokemonNumber,
            moves
        )
//        println("--------------------------"+newPokemon)
    }

    //not sure it should should return the level or set the level and return nothing?
    private fun updateLevel(experience: Int): Int {
        return Math.floor(experience.toDouble().pow(1 / 3.toDouble())).toInt()
    }

}