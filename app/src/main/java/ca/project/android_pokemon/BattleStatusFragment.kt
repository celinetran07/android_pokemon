package ca.project.android_pokemon

import android.graphics.Bitmap
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import ca.project.android_pokemon.data.*
import ca.project.android_pokemon.databinding.FragmentBattleStatusBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

//import ca.project.android_pokemon.databinding.FragmentBattleStatusBinding


class BattleStatusFragment : Fragment() {
//    var binding : FragmentBattleStatusBinding =
//        FragmentBattleStatusBinding.inflate(layoutInflater)
    private var listCurrentPokemon: ArrayList<Poke> = arrayListOf<Poke>()
    private var listCurrentPokemonImgs: HashMap<Int, Bitmap?> = hashMapOf<Int, Bitmap?>()
    private var listPokemonIds: ArrayList<Int> = arrayListOf<Int>()
    private var activePoke: Poke? = null
    private var gson = Gson()
//    var opponentPokemon: Poke? = null
//
//    private val pokeViewModel: PokeViewModel by viewModels {
//        PokeViewModelFactory((activity?.application as PokeApplication).repository)
//    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_battle_status, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // get data of current team
        getCurrentTeamImage()
        getCurrentTeamPoke()
        // get active Poke
        getActivePokemon()
//        CoroutineScope(IO).launch {
//            generateOpponent()
//        }
        //println("active pokemon in ======================> " + activePoke)
        view.findViewById<Button>(R.id.fightBtn).setOnClickListener {
            
            findNavController().navigate(R.id.fightFragment)
        }

        view.findViewById<Button>(R.id.pkmnBtn).setOnClickListener {
            val bundle = Bundle()
            var pokemons = gson.toJson(listCurrentPokemon, object : TypeToken<ArrayList<Poke>>() {}.type)

            var pokeImage = gson.toJson(
                listCurrentPokemonImgs,
                object : TypeToken<HashMap<Int, Bitmap?>>() {}.type
            )
            bundle.putString("teamPokes", pokemons)
            bundle.putString("teamPokesImgs", pokeImage)
            view.findNavController().navigate(R.id.PkmnFragment, bundle)
        }


        // -------------------------list for item -----------------------------------------------
        view.findViewById<Button>(R.id.itemBtn).setOnClickListener {
//            getListIdsOfPokemon()
//            var bundle = Bundle()
//            if (listCurrentPokemon.size != 0) {
//                var currenPoke =
//                    gson.toJson(listCurrentPokemon[0], object : TypeToken<Poke>() {}.type)
//                bundle.putString("currentPoke", currenPoke)
//            }
            view.findNavController().navigate(R.id.PokeMartFragment)
        }
        view.findViewById<Button>(R.id.runStatusBtn).setOnClickListener {
            findNavController().navigate(R.id.MainMenuFragment)
        }

    }

//    //generate random opponent pokemon
//    private suspend fun generateOpponent() {
//        getCurrentTeamPoke()
//        var maxLevel = 0
//        val rndPokemonNumber = (1..150).random()
//        // get the highest level from pokemon team + 5, then plug in maxLevel
//        for (pokemon in listCurrentPokemon) {
//            if (pokemon != null) {
//                if (pokemon.level > maxLevel) {
//                    maxLevel = pokemon.level
//                }
//            }
//        }
//        var minLevel = maxLevel
//        //get the lowest level from pokemon team - 5, then plug in minLevel
//        for (pokemon in listCurrentPokemon) {
//            // get the highest level from pokemon team + 5, then plug in maxLevel
//            if (pokemon != null) {
//                if (pokemon.level < minLevel) {
//                    minLevel = pokemon.level
//                }
//            }
//        }
//        val rndLevel = (minLevel..maxLevel).random()
//
//        lifecycleScope.launch {
//            activity?.let {
//                handleThreading("$rndPokemonNumber","",pokeViewModel,it.applicationContext
//                )
//            }
//            pokeViewModel.updateLevelID(rndLevel, rndPokemonNumber)
//        }
//        withContext(IO){
//            opponentPokemon = pokeViewModel.findByID(rndPokemonNumber).value!!
//        }
//        println("++++++++=="+opponentPokemon)
//    }
//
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

    fun getListIdsOfPokemon() {
        for (poke in listCurrentPokemon) {
            listPokemonIds.add(poke.pokemonNumber)
        }
    }

    // get active pokemon, if active poke is then, then dfault will be the first pokemon
    fun getActivePokemon(){
        var activePokeJson = arguments?.getString("activePoke")
        if(activePokeJson != null){
            activePoke = gson.fromJson<Poke>(activePokeJson, object : TypeToken<Poke>(){}.type)
        }else{
            activePoke = listCurrentPokemon[0]
        }
    }
}