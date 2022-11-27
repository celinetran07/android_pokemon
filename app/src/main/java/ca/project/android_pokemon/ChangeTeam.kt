package ca.project.android_pokemon

import android.content.Context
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
    private lateinit var adapter:CurrentTeamAdapter

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    private lateinit var defaultPokemon:Pokemon
    private var listCurrentPokemon: ArrayList<Pokemon> = arrayListOf<Pokemon>()
    private var jsonData:String? = null

    companion object{
        private var flag:Int = 0
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentChangeTeamBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // get pokemon from main menu
        jsonData = arguments?.getString("defaultPokemon")
        var listPokeInTeam = arguments?.getString("listPokes")

        // added default poke to the main team
        if(jsonData != null) {
            var defaultPoke =
                gson.fromJson<Pokemon>(jsonData, object : TypeToken<Pokemon>() {}.type)
            listCurrentPokemon.add(defaultPoke as Pokemon)
        }

        if(listPokeInTeam != null){
            var listPokesInCurrentTeam = gson.fromJson<ArrayList<Pokemon>>(listPokeInTeam, object : TypeToken<ArrayList<Pokemon>>() {}.type )
            if(listPokesInCurrentTeam !=null){
                listCurrentPokemon.addAll(listPokesInCurrentTeam)
            }
        }

        // show list of pokemon in current team to player
        recyclerView = binding.recyclerView
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = CurrentTeamAdapter(listCurrentPokemon)
        recyclerView.adapter = adapter

        // added current team to UI
        binding.goBackToMain.setOnClickListener {
            // get pokemon in the current team
            var listPokes = adapter.getCurrentTeam()
            var pokemons = gson.toJson(listPokes, object : TypeToken<ArrayList<Pokemon>>() {}.type )
            var bundle = Bundle()
            bundle.putString("listPokes", pokemons)
            println("list pokes "+ pokemons)
            findNavController().navigate(R.id.action_CurrentTeam_to_MainMenu, bundle)
            flag = 1
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}