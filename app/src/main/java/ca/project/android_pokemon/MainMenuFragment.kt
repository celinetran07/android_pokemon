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

    companion object{
        private var flag:Int = 0;

    }
    private var _binding: FragmentMainMenuBinding? = null
    private var jsonData: String? = null
    private var addPokmonsToTeam:String? = null
    private var listPokeInTeam:String? = null
    private var listPokeInPokeCenter:String? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        jsonData = arguments?.getString("defaultPokemon")
        if(flag>0){
            listPokeInTeam = arguments?.getString("listPokes")
            addPokmonsToTeam = arguments?.getString("AddPokemon")
            listPokeInPokeCenter = arguments?.getString("AllPokemon")
            println("list poke in  main "+addPokmonsToTeam)
            println("list poke in  center  "+listPokeInPokeCenter)
        }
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
            println("flag"+ flag)
            val bundle = Bundle()
            println("jsonsdata in the curret for poke"+addPokmonsToTeam)
            // get the state of pokemon team
            bundle.putString("defaultPokemon", jsonData)
            bundle.putString("listPokes", listPokeInTeam)
            println("inside center btn"+listPokeInPokeCenter)
            bundle.putString("AllPokemon", listPokeInPokeCenter)
            view.findNavController().navigate(R.id.action_MainMenu_to_PokeCenter, bundle)
            flag ++
        }

        binding.btnPokeMart.setOnClickListener {
            //findNavController().navigate(R.id.action_SecondFragment_to_FirstFragment)
        }

        binding.btnChangeTeams.setOnClickListener {
            if(flag>0){
                listPokeInTeam = arguments?.getString("listPokes")
                addPokmonsToTeam = arguments?.getString("PokemonTeams")
                println("list poke in  main "+addPokmonsToTeam)
            }
            println("flag"+ flag)
            val bundle = Bundle()
            bundle.putString("defaultPokemon", jsonData)
            if(flag>0){
                bundle.putString("listPokes", listPokeInTeam)
            }
            view.findNavController().navigate(R.id.action_MainMenu_to_CurrentTeam, bundle)
            flag ++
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