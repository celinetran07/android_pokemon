package ca.project.android_pokemon

import android.graphics.Bitmap
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.Navigation
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.*
//import ca.project.android_pokemon.databinding.FragmentChangeTeamBinding
import ca.project.android_pokemon.databinding.FragmentPokeCenterBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject

class PokeCenter : Fragment() {


    private var _binding: FragmentPokeCenterBinding? = null
    private lateinit var recyclerView: RecyclerView
    private var gson = Gson()
    private lateinit var adapter: PokeCenterAdapter
    private val binding get() = _binding!!
    private var bundle = Bundle()

    private var listCurrentPokemon: ArrayList<Poke> = arrayListOf<Poke>()
    private var listCurrentPokemonImgs: HashMap<Int, Bitmap?> = hashMapOf<Int, Bitmap?>()

    private val pokeViewModel: PokeViewModel by viewModels {
        PokeViewModelFactory((activity?.application as PokeApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentPokeCenterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // get current pokemon data
        getCurrentTeamImage()
        getCurrentTeamPoke()

        // show pokemon to user
        recyclerView = binding.pokeCenterRecly
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = PokeCenterAdapter(listCurrentPokemon, listCurrentPokemonImgs)
        recyclerView.adapter = adapter

        // when click button reset HP of Pokemon
        binding.resetHp.setOnClickListener {
            if (listCurrentPokemon.size == 0) {
                Toast.makeText(this.context, R.string.noPokemon, Toast.LENGTH_SHORT).show()
            } else {
                resetPokeHp()
            }
        }

        binding.goBackToMain.setOnClickListener {
            var pokemons =
                gson.toJson(listCurrentPokemon, object : TypeToken<ArrayList<Pokemon>>() {}.type)
            bundle.putString("teamPokes", pokemons)
            var pokeImage = gson.toJson(
                listCurrentPokemonImgs,
                object : TypeToken<HashMap<Int, Bitmap?>>() {}.type
            )
            bundle.putString("teamPokesImgs", pokeImage)
            view.findNavController().navigate(R.id.action_PokeCenter_to_MainMenu, bundle)
        }
    }

    // reset hp of current pokemon
    fun resetPokeHp() {
        for (pokemon in listCurrentPokemon) {
            pokemon.currentHp = pokemon.baseStateMaxHp
        }
        adapter.notifyDataSetChanged()
        recyclerView.adapter = adapter

        // update data to database
        lifecycleScope.launch(Dispatchers.Default) {
            for (pokemon in listCurrentPokemon) {
                pokeViewModel.updateHp(pokemon.baseStateMaxHp, pokemon.name)
            }
        }
        var pokemons =
            gson.toJson(listCurrentPokemon, object : TypeToken<ArrayList<Pokemon>>() {}.type)
        bundle.putString("teamPokes", pokemons)
        var pokeImage = gson.toJson(
            listCurrentPokemonImgs,
            object : TypeToken<HashMap<Int, Bitmap?>>() {}.type
        )
        bundle.putString("teamPokes", pokemons)
        bundle.putString("teamPokesImgs", pokeImage)
        Toast.makeText(this.context, R.string.resetHP, Toast.LENGTH_SHORT).show()
    }

    // get pokemon of current team
    private fun getCurrentTeamPoke() {
        // get pokmon in current team
        var listPokeInTeam = arguments?.getString("teamPokes")
        if (listPokeInTeam != null) {
            var listPokesInCurrentTeam = gson.fromJson<ArrayList<Poke>>(
                listPokeInTeam,
                object : TypeToken<ArrayList<Poke>>() {}.type
            )
            if (listPokesInCurrentTeam != null) {
                listCurrentPokemon.addAll(listPokesInCurrentTeam)
            }
        }
    }

    // get image of current team poke
    private fun getCurrentTeamImage() {
        var pokemonImg = arguments?.getString("teamPokesImgs")
        if (pokemonImg != null) {
            var collectionPokesImgDictionaryTemporal = gson.fromJson<HashMap<Int, Bitmap?>>(
                pokemonImg,
                object : TypeToken<HashMap<Int, Bitmap?>>() {}.type
            )
            listCurrentPokemonImgs = collectionPokesImgDictionaryTemporal
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}