package ca.project.android_pokemon

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.Navigation
import androidx.navigation.fragment.findNavController
import ca.project.android_pokemon.data.*
import ca.project.android_pokemon.databinding.FragmentMainMenuBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import java.util.Objects

/**
 * A simple [Fragment] subclass as the second destination in the navigation.
 */
const val DefaultPokemon = "defaultPokemon"
class MainMenuFragment : Fragment(){

    companion object{
        private var flag:Int = 0;
    }

    private var _binding: FragmentMainMenuBinding? = null
    private var listPokeInTeam:String? = null
    private var pokemonImg: String? = null
    private var pokeImgLink: String? = null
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

        //shirley ----------test on pass name to get data----------------------
        pokeName = arguments?.getString("myDefaultPokeName")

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
//
//        CoroutineScope(Dispatchers.IO).launch {
//            IntroSequence().newPokemon = createPokemon(5, "bulbasaur", "name")
//            println("-----------${IntroSequence().newPokemon}")
//        }

        // get myPoke : Poke from database-------------------------------
            getMyPoke()

        //---------------get the pokemon in current team------------------------------------------

        listPokeInTeam = arguments?.getString("teamPokes")
        pokemonImg = arguments?.getString("teamPokesImgs")


        if(flag > 0){
            binding.btnPokeCenter.visibility = View.VISIBLE
        }

        binding.btnWildPokemonBattle.setOnClickListener {
            val bundle = Bundle()
            bundle.putString("defaultPokemon", gson.toJson(myPoke))
            bundle.putString("teamPokes", listPokeInTeam)
            bundle.putString("teamPokesImgs", pokemonImg)
            findNavController().navigate(R.id.battleFragment, bundle)
        }

        binding.btnTrainerBattles.setOnClickListener {
            //findNavController().navigate(R.id.action_SecondFragment_to_FirstFragment)
        }

        binding.btnPokeCenter.setOnClickListener {
            val bundle = Bundle()
            bundle.putString("teamPokes", listPokeInTeam)
            bundle.putString("teamPokesImgs", pokemonImg)
            Navigation.findNavController(it).navigate(R.id.action_MainMenu_to_PokeCenter, bundle)
            flag ++
        }


        binding.btnChangeTeams.setOnClickListener {
            val bundle = Bundle()
            var defaultPokeJson = gson.toJson(myPoke, object : TypeToken<Poke>(){}.type)
            bundle.putString("defaultPokemon", defaultPokeJson)
            bundle.putString("teamPokes", listPokeInTeam)
            bundle.putString("teamPokesImgs", pokemonImg)
            Navigation.findNavController(it).navigate(R.id.action_MainMenu_to_CurrentTeam, bundle)
            flag = 1
        }

        binding.btnSave.setOnClickListener {
            //findNavController().navigate(R.id.action_SecondFragment_to_FirstFragment)
        }
    }

    // get default pokemon
    private fun getMyPoke(){
        var defaultPokeJson = arguments?.getString("defaultPokemon")
        if(defaultPokeJson != null){
            var tempPoke = gson.fromJson<Poke>(defaultPokeJson, object:TypeToken<Poke>(){}.type)
            if(tempPoke != null){
                myPoke = tempPoke
            }
        }else{
            pokeName?.let {
                pokeViewModel.findByName(it).observe(viewLifecycleOwner) { poke ->
                    if (poke != null) {
                        myPoke = poke
                    }
                }
            }
        }
    }
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}