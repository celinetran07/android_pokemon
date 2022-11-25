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
        if(jsonData != null){
            var defaultPoke = gson.fromJson<Pokemon>(jsonData, object : TypeToken<Pokemon>() {}.type )
            listCurrentPokemon.add(defaultPoke as Pokemon)
        }
        recyclerView = binding.recyclerView
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = CurrentTeamAdapter(listCurrentPokemon)

        binding.addPokemon.setOnClickListener {
            findNavController().navigate(R.id.action_CurrentTeam_to_MainMenu)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}