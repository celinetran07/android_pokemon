package ca.project.android_pokemon

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager

import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.Pokemon
import ca.project.android_pokemon.databinding.FragmentChangeTeamBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import org.json.JSONArray
import org.json.JSONObject

class ChangeTeam : Fragment() {
    private var _binding: FragmentChangeTeamBinding? = null
    private lateinit var recyclerView: RecyclerView
    private lateinit var newPokemon: Pokemon
    private var gson = Gson()
    private var outputJsonString = JSONObject.NULL

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    private lateinit var defaultPokemon:Pokemon
    private lateinit var listCurrentPokemon: ArrayList<Pokemon>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentChangeTeamBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        listCurrentPokemon = ArrayList<Pokemon>()
        val jsonData = arguments?.getString("defaultPokemon")
        var defaultPoke = gson.fromJson<Pokemon>(jsonData, object : TypeToken<Pokemon>() {}.type )
        listCurrentPokemon.add(defaultPoke as Pokemon)
        defaultPokemon = createPokemon("Haha", 5, "bulbasaur")
        newPokemon = createPokemon("Bob", 5, "bulbasaur")
        listCurrentPokemon.add(newPokemon)
        listCurrentPokemon.add(defaultPokemon)

        recyclerView = binding.currentPokemonsRecylce
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = CurrentTeamAdapter(listCurrentPokemon)

        binding.addPokemon.setOnClickListener {
            findNavController().navigate(R.id.PokeCenterFragment)
        }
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
    private fun createPokemon(name: String, level: Int, species: String): Pokemon {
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
        val newPokemon = Pokemon(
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
        return newPokemon
//        println("--------------------------"+newPokemon)

    }
}