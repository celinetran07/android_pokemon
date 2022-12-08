package ca.project.android_pokemon

import android.content.Context
import android.os.Bundle
import android.util.Log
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
import androidx.transition.Visibility
import ca.project.android_pokemon.data.*
import ca.project.android_pokemon.databinding.FragmentMainMenuBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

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
    private var gson = Gson()
    private var pokeName : String? = null
    private var myPoke : Poke? = null
    private val pokeViewModel: PokeViewModel by viewModels {
        PokeViewModelFactory((activity?.application as PokeApplication).repository)
    }

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        jsonData = arguments?.getString("defaultPokemon")

        //shirley ----------test on pass name to get data----------------------
        pokeName = arguments?.getString("defaultPokemon")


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

        //shirley ----------test on pass name to get data----------------------
        lifecycleScope.launch{
            pokeName?.let {
                pokeViewModel.findByName(it).observe(viewLifecycleOwner) { poke ->
                    if(poke != null) {
                        myPoke = poke
                        Log.d("findByName in Main---------", myPoke?.name + ", " + myPoke?.types.toString())
                    }
                }
            }
//            withContext(Dispatchers.Main) {
//                if (myPoke == null) {
//                    Toast.makeText(context, "my pokemon is not exist", Toast.LENGTH_LONG).show()
//                }else{
//                    Toast.makeText(context, "my name is " + myPoke?.name, Toast.LENGTH_LONG).show()
//                }
//
//            }
        }
        //---------------------------------------------------------

        listPokeInTeam = arguments?.getString("teamPokes")
        if(flag > 0 ){
            binding.btnPokeCenter.visibility = View.VISIBLE
        }

        binding.btnWildPokemonBattle.setOnClickListener {
            findNavController().navigate(R.id.battleFragment)
        }

        binding.btnTrainerBattles.setOnClickListener {
            //findNavController().navigate(R.id.action_SecondFragment_to_FirstFragment)
        }

        binding.btnPokeCenter.setOnClickListener {
            val bundle = Bundle()
            bundle.putString("teamPokes", listPokeInTeam)
            println(listPokeInTeam)
            Navigation.findNavController(it).navigate(R.id.action_MainMenu_to_PokeCenter, bundle)
            flag ++
        }


        binding.btnChangeTeams.setOnClickListener {
            val bundle = Bundle()
            bundle.putString("defaultPokemon", jsonData)
            bundle.putString("teamPokes", listPokeInTeam)
            // add pokemon to collection
            bundle.putString("NewPoke", jsonData)
            Navigation.findNavController(it).navigate(R.id.action_MainMenu_to_CurrentTeam, bundle)
            flag ++
        }

        binding.btnSave.setOnClickListener {
            //findNavController().navigate(R.id.action_SecondFragment_to_FirstFragment)
        }
    }

    fun addPokeToCollection(pokeData: String): String? {
        var listPokemon = ArrayList<Pokemon>()
        if(pokeData != null){
            var listPokes = gson.fromJson<ArrayList<Pokemon>>(pokeData, object : TypeToken<ArrayList<Pokemon>>() {}.type )
            if(listPokes !=null){
                listPokemon.addAll(listPokes)
            }
        }
        var pokemons = gson.toJson(listPokemon, object : TypeToken<ArrayList<Pokemon>>() {}.type )
        return pokemons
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