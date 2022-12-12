package ca.project.android_pokemon

import android.graphics.Bitmap
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.navigation.findNavController
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.Poke
import ca.project.android_pokemon.data.PokeApplication
import ca.project.android_pokemon.data.PokeViewModel
import ca.project.android_pokemon.data.PokeViewModelFactory
import ca.project.android_pokemon.databinding.FragmentPKMNFragementBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.processNextEventInCurrentThread
import kotlin.reflect.typeOf


class PKMNFragement : Fragment() {
    private var _binding: FragmentPKMNFragementBinding? = null
    private val binding get() = _binding!!
    private var bundle = Bundle()
    private lateinit var recyclerView: RecyclerView
    private var gson = Gson()
    private lateinit var adapter: PkmnAdapter

    private var listCurrentPokemon: ArrayList<Poke> = arrayListOf<Poke>()
    private var listCurrentPokemonImgs: HashMap<Int, Bitmap?> = hashMapOf<Int, Bitmap?>()

    private val pokeViewModel: PokeViewModel by viewModels {
        PokeViewModelFactory((activity?.application as PokeApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentPKMNFragementBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // get current pokemon data
        getCurrentTeamImage()
        getCurrentTeamPoke()
        println("poekdata "+listCurrentPokemon)
        // show pokemon to user
        recyclerView = binding.pokeCenterRecly
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = PkmnAdapter(listCurrentPokemon, listCurrentPokemonImgs)
        recyclerView.adapter = adapter

        binding.goBack.setOnClickListener {
            var activePoke = adapter.getActivePoke()
            println("??????????? not working"+activePoke?.species)
            switchMesg(activePoke)
            var bundle = Bundle()
            sendDatatoBattle(bundle, activePoke)
            view.findNavController().navigate(R.id.action_Pkmn_to_battleFragment, bundle)
        }
    }


    // notify user switch successful
    private fun switchMesg(activePoke: Poke?){
        println("_--------------------> "+activePoke+"====> "+ listCurrentPokemon[0])
        if(activePoke != listCurrentPokemon[0]){
            Toast.makeText(this.context, R.string.swichPokeMessSucess, Toast.LENGTH_LONG).show()
        }
    }

    private fun sendDatatoBattle(bundle: Bundle, activePoke: Poke?){
        var activePokeJson = gson.toJson(activePoke, object : TypeToken<Poke>() {}.type)
        var pokemons = gson.toJson(listCurrentPokemon, object : TypeToken<ArrayList<Poke>>() {}.type)

        var pokeImage = gson.toJson(
            listCurrentPokemonImgs,
            object : TypeToken<HashMap<Int, Bitmap?>>() {}.type
        )
        bundle.putString("teamPokes", pokemons)
        bundle.putString("teamPokesImgs", pokeImage)
        bundle.putString("activePoke", activePokeJson)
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
}