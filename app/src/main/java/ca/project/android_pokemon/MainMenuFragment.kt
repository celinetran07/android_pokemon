package ca.project.android_pokemon

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import ca.project.android_pokemon.data.Pokemon
import ca.project.android_pokemon.databinding.FragmentMainMenuBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

/**
 * A simple [Fragment] subclass as the second destination in the navigation.
 */
const val DefaultPokemon = "defaultPokemon"
class MainMenuFragment : Fragment(){

    private var _binding: FragmentMainMenuBinding? = null
    private var jsonData: String? = null
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // get the previous state of app
        if (savedInstanceState != null) {
            jsonData = savedInstanceState?.getString(DefaultPokemon)
        }
        jsonData = arguments?.getString("defaultPokemon")
        println(jsonData+"================================")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentMainMenuBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnWildPokemonBattle.setOnClickListener {
            //findNavController().navigate(R.id.action_SecondFragment_to_FirstFragment)
        }

        binding.btnTrainerBattles.setOnClickListener {
            //findNavController().navigate(R.id.action_SecondFragment_to_FirstFragment)
        }

        binding.btnPokeCenter.setOnClickListener {
            val bundle = Bundle()
            bundle.putString("defaultPokemon", jsonData)
            view.findNavController().navigate(R.id.PokeCenterFragment, bundle)
        }

        binding.btnPokeMart.setOnClickListener {
            //findNavController().navigate(R.id.action_SecondFragment_to_FirstFragment)
        }

        binding.btnChangeTeams.setOnClickListener {
            val bundle = Bundle()
            bundle.putString("defaultPokemon", jsonData)
            println(jsonData)
            view.findNavController().navigate(R.id.ChangeTeamsFragment, bundle)
        }

        binding.btnSave.setOnClickListener {
            //findNavController().navigate(R.id.action_SecondFragment_to_FirstFragment)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(DefaultPokemon, jsonData)
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}