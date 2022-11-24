package ca.project.android_pokemon

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResult
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import ca.project.android_pokemon.data.Pokemon
import ca.project.android_pokemon.databinding.FragmentIntroSequenceBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import org.json.JSONArray
import org.json.JSONObject
import kotlin.math.pow

/**
 * A simple [Fragment] subclass.
 * Use the [IntroSequence.newInstance] factory method to
 * create an instance of this fragment.
 */
class IntroSequence : Fragment() {
    private var _binding: FragmentIntroSequenceBinding? = null
    private var outputJsonString = JSONObject.NULL
    private lateinit var newPokemon: Pokemon
    private var gson  = Gson()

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
            createPokemon("Hahahhhahhahha", 5, "bulbasaur")
            var pokemon = gson.toJson(newPokemon, object : TypeToken<Pokemon>() {}.type )
            bundle.putString("defaultPokemon", pokemon)
            println("--------------------------"+pokemon)
            view.findNavController().navigate(R.id.action_SecondFragment_to_Main_Menu, bundle)
        }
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
    }

    //not sure it should should return the level or set the level and return nothing?
    private fun updateLevel(experience: Int): Int {
        return Math.floor(experience.toDouble().pow(1 / 3.toDouble())).toInt()
    }
}