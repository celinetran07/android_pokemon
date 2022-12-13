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

//import ca.project.android_pokemon.databinding.FragmentBattleStatusBinding


class BattleStatusFragment : Fragment() {
    private var listCurrentPokemon: ArrayList<Poke> = arrayListOf<Poke>()
    private var listCurrentPokemonImgs: HashMap<Int, Bitmap?> = hashMapOf<Int, Bitmap?>()
    private var activePoke: Poke? = null
    private var gson = Gson()
    private var movesList: ArrayList<Move> = arrayListOf()
    private val pokeViewModel: PokeViewModel by viewModels {
        PokeViewModelFactory((activity?.application as PokeApplication).repository)
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_battle_status, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        getDefaultPoke()
        // get data of current team
        getCurrentTeamImage()
        getCurrentTeamPoke()
        // get active Poke
        getActivePokemon()

        // get active move of the current pokemon
        getMovesOfActivePoke()
        view.findViewById<Button>(R.id.fightBtn).setOnClickListener {
            var bundle = Bundle()
            bundleMoves(bundle)
            findNavController().navigate(R.id.fightFragment, bundle)
        }

        view.findViewById<Button>(R.id.pkmnBtn).setOnClickListener {
            val bundle = Bundle()
            getTeamBundle(bundle)
            view.findNavController().navigate(R.id.PkmnFragment, bundle)
        }


        // -------------------------list for item -----------------------------------------------
        view.findViewById<Button>(R.id.itemBtn).setOnClickListener {
            var bundle = Bundle()
            bundle.putString("activePoke", gson.toJson(activePoke))
            getTeamBundle(bundle)
           findNavController().navigate(R.id.PokeMartFragment, bundle)
        }
        view.findViewById<Button>(R.id.runStatusBtn).setOnClickListener {
            val bundle = Bundle()
            getTeamBundle(bundle)
            findNavController().navigate(R.id.MainMenuFragment, bundle)
        }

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
                listCurrentPokemon = listPokesInCurrentTeam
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


    // get active pokemon, if active poke is then, then dfault will be the first pokemon
    fun getActivePokemon(){
        var activePokeJson = arguments?.getString("activePoke")
        if(activePokeJson != null){
            activePoke = gson.fromJson<Poke>(activePokeJson, object : TypeToken<Poke>(){}.type)
            if(listCurrentPokemon.size == 0 && activePoke != null){
                listCurrentPokemon.add(activePoke!!)
            }
        }else{
            activePoke = listCurrentPokemon[0]
        }
    }

    fun getDefaultPoke(){
        var jsonPoke = arguments?.getString("defaultPokemon")
        if(jsonPoke != null){
            var tempPoke = gson.fromJson<Poke>(jsonPoke, object:TypeToken<Poke>(){}.type)
            if(tempPoke != null && listCurrentPokemon.size == 0){
               listCurrentPokemon.add(tempPoke)
            }
        }
        println("default poke here $$$$$$$$$$$$$$$$$44444444 +++=. "+listCurrentPokemon)
    }

    // get moves of current active pokemon
    fun getMovesOfActivePoke(){
        println("activepokemon "+activePoke)
        if(activePoke != null){
            pokeViewModel.getMovesBaseOnLevelById(activePoke!!.pokemonNumber, activePoke!!.level).observe(viewLifecycleOwner){ moves ->
                moves.forEach{ move ->
                    println("Moves"+move.move)
                    movesList.add(move)
                }
            }
        }
    }

    fun bundleMoves(bundle:Bundle){
        var moveJsonObject = gson.toJson(movesList, object : TypeToken<ArrayList<Moves>>(){}.type)
        bundle.putString("movesJson", moveJsonObject)
        var pokemons = gson.toJson(listCurrentPokemon, object : TypeToken<ArrayList<Poke>>() {}.type)
        var pokeImage = gson.toJson(
            listCurrentPokemonImgs,
            object : TypeToken<HashMap<Int, Bitmap?>>() {}.type
        )
        bundle.putString("teamPokes", pokemons)
        bundle.putString("teamPokesImgs", pokeImage)
    }

    fun getTeamBundle(bundle: Bundle){
        var pokemons = gson.toJson(listCurrentPokemon, object : TypeToken<ArrayList<Poke>>() {}.type)
        var pokeImage = gson.toJson(
            listCurrentPokemonImgs,
            object : TypeToken<HashMap<Int, Bitmap?>>() {}.type
        )
        bundle.putString("teamPokes", pokemons)
        bundle.putString("teamPokesImgs", pokeImage)
    }

}