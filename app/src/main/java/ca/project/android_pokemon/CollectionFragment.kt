package ca.project.android_pokemon

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.Pokemon
import ca.project.android_pokemon.databinding.FragmentCollectionBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.newFixedThreadPoolContext

class CollectionFragment : Fragment() {
    private var _binding: FragmentCollectionBinding? = null
    private lateinit var recyclerView: RecyclerView
    private var gson = Gson()
    private lateinit var adapter:CollectionAdapter

    private val binding get() = _binding!!
    private var listCurrentPokemon: ArrayList<Pokemon> = ArrayList<Pokemon>()
    private var newPokemon: Pokemon? = null

    companion object{
        private var pokemons = ArrayList<Pokemon>()
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentCollectionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // get pokemon from main menu

        var poke = arguments?.getString("NewPoke")
        var jsonData = arguments?.getString("defaultPokemon")
        var listPokeInTeam = arguments?.getString("teamPokes")
        // added default poke to the main team
        if(jsonData != null) {
            newPokemon = gson.fromJson<Pokemon>(jsonData, object : TypeToken<Pokemon>() {}.type)
        }
        if(listPokeInTeam != null){
            var listPokesInCurrentTeam = gson.fromJson<ArrayList<Pokemon>>(listPokeInTeam, object : TypeToken<ArrayList<Pokemon>>() {}.type )
            if(listPokesInCurrentTeam !=null){
                listCurrentPokemon.addAll(listPokesInCurrentTeam)
            }
        }

        if(poke != null){
            newPokemon = gson.fromJson<Pokemon>(poke, object : TypeToken<Pokemon>() {}.type)
        }

        // show list of pokemon in current team to player
        recyclerView = binding.recyclerView
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = CollectionAdapter(newPokemon,listCurrentPokemon)
        recyclerView.adapter = adapter
        pokemons = adapter.savePoke()
        // added current team to UI
        binding.goBackToChangeTeam.setOnClickListener {
            // get pokemon in the current team
            var teamPokes = adapter.addPoke()
            var pokemons = gson.toJson(teamPokes, object : TypeToken<ArrayList<Pokemon>>() {}.type )
            var bundle = Bundle()
            bundle.putString("teamPokes", pokemons)
            findNavController().navigate(R.id.action_Collection_to_PokeCenter, bundle)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}