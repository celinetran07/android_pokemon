package ca.project.android_pokemon

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.navigation.Navigation
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.Pokemon
//import ca.project.android_pokemon.databinding.FragmentChangeTeamBinding
import ca.project.android_pokemon.databinding.FragmentPokeCenterBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import org.json.JSONArray
import org.json.JSONObject

class PokeCenter : Fragment() {


    private var _binding: FragmentPokeCenterBinding? = null
    private lateinit var recyclerView: RecyclerView
    private var gson = Gson()
    private lateinit var adapter:PokeCenterAdapter
    private val binding get() = _binding!!
    private lateinit var listCurrentPokemon: ArrayList<Pokemon>
    private var bundle = Bundle()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentPokeCenterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        listCurrentPokemon = ArrayList<Pokemon>()
        // get pokemon in the team
        var listPokeInTeam = arguments?.getString("teamPokes")
        if(listPokeInTeam != null){
            var allPokes = gson.fromJson<ArrayList<Pokemon>>(listPokeInTeam, object : TypeToken<ArrayList<Pokemon>>() {}.type )
            if(allPokes !=null){
                listCurrentPokemon.addAll(allPokes)
            }
        }

        // show pokemon to user
        recyclerView = binding.pokeCenterRecly
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = PokeCenterAdapter(listCurrentPokemon)
        recyclerView.adapter = adapter

        // when click button reset HP of Pokemon
        binding.resetHp.setOnClickListener {
           if(listCurrentPokemon.size == 0){
               Toast.makeText(this.context, R.string.noPokemon, Toast.LENGTH_SHORT).show()
           }else{
               resetPokeHp()
           }
        }

        binding.goBackToMain.setOnClickListener {
            var pokemons = gson.toJson(listCurrentPokemon, object : TypeToken<ArrayList<Pokemon>>() {}.type )
            bundle.putString("teamPokes", pokemons)
            view.findNavController().navigate(R.id.action_PokeCenter_to_MainMenu, bundle)
        }
    }

    fun resetPokeHp(){
        for (pokemon in listCurrentPokemon){
            pokemon.currentHP = pokemon.baseStateMaxHp
        }
        adapter.notifyDataSetChanged()
        recyclerView.adapter = adapter

        var pokemons = gson.toJson(listCurrentPokemon, object : TypeToken<ArrayList<Pokemon>>() {}.type )
        bundle.putString("teamPokes", pokemons)
        Toast.makeText(this.context, R.string.resetHP, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}