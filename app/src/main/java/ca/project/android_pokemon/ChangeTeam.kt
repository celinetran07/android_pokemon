package ca.project.android_pokemon

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.Navigation
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager

import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.*
import ca.project.android_pokemon.databinding.FragmentChangeTeamBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.io.InputStream
import java.net.URL
import java.util.Collections
import javax.net.ssl.HttpsURLConnection

class ChangeTeam : Fragment() {

    private var _binding: FragmentChangeTeamBinding? = null
    private lateinit var recyclerView: RecyclerView
    private var gson = Gson()
    private lateinit var adapter:CurrentTeamAdapter

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    private lateinit var defaultPokemon:Pokemon
    private var listCurrentPokemon: ArrayList<Pokemon> = arrayListOf<Pokemon>()
    private var listPokemon: ArrayList<Pokemon> = arrayListOf<Pokemon>()
    private var jsonData:String? = null
    private var bundle:Bundle = Bundle()
    private var pokemons:String? = null

    private var collectionPoks: ArrayList<Poke> = arrayListOf<Poke>()
    private var collectionPokesImg: ArrayList<Bitmap?> = ArrayList<Bitmap?>()
    private var collectionPokesImgDictionary:  HashMap<Int, Bitmap?> = hashMapOf<Int, Bitmap?>()

    private val pokeViewModel: PokeViewModel by viewModels {
        PokeViewModelFactory((activity?.application as PokeApplication).repository)
    }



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
        lifecycleScope.launch {
            pokeViewModel.allPoke.observe(viewLifecycleOwner) { pokes ->
                // Update the cached copy of the words in the adapter.
                pokes.forEach { poke ->
                    println("poke data ----------------> " + poke)
                    collectionPoks.add(poke)
                }
            }
            pokeViewModel.allSprites.observe(viewLifecycleOwner) { sprList ->
                sprList.forEach { sprite ->
                    showImg(sprite.front, sprite.spritesPokeId)
//                   var bitmap = loadImage(sprite.front)
//                    if (bitmap != null) {
//                        collectionPokesImgDictionary[sprite.spritesPokeId] = bitmap
//                    }
//                    collectionPokesImg.add(bitmap)
                }
            }
        }
        // get pokemon from main menu
        jsonData = arguments?.getString("defaultPokemon")
        var newPokemon = arguments?.getString("NewPoke")
        var listPokeInTeam = arguments?.getString("teamPokes")

        // added default poke to the main team
        if(jsonData != null) {
            var defaultPoke =
                gson.fromJson<Pokemon>(jsonData, object : TypeToken<Pokemon>() {}.type)
            listCurrentPokemon.add(defaultPoke as Pokemon)
            newPokemon = jsonData
        }

        // collection of the pokemon
//        if(listPokeInTeam != null){
//            var listPokesInCurrentTeam = gson.fromJson<ArrayList<Pokemon>>(listPokeInTeam, object : TypeToken<ArrayList<Pokemon>>() {}.type )
//            if(listPokesInCurrentTeam !=null){
//                listCurrentPokemon.addAll(listPokesInCurrentTeam)
//            }
//        }

        // show list of pokemon in current team to player
        recyclerView = binding.recyclerView
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = CurrentTeamAdapter(listCurrentPokemon)
        recyclerView.adapter = adapter


        // get position of pokemon
        var pokemonPosition = adapter.orderPokemon()
        println("pokemon position"+pokemonPosition)
//        if(pokemonPosition.size == 2){
//            var tmp = listCurrentPokemon[pokemonPosition[0]]
//            listCurrentPokemon[pokemonPosition[0]] = listCurrentPokemon[pokemonPosition[1]]
//            listCurrentPokemon[pokemonPosition[1]] = tmp
//            adapter.notifyItemMoved(pokemonPosition[0], pokemonPosition[1])
//        }

        // added current team to UI
        binding.goBackToMain.setOnClickListener {
            // get pokemon in the current team
            var listPokes = adapter.getCurrentTeam()
             pokemons = gson.toJson(listPokes, object : TypeToken<ArrayList<Pokemon>>() {}.type )

            bundle.putString("teamPokes", pokemons)
            println("list pokes "+ pokemons)
            findNavController().navigate(R.id.action_CurrentTeam_to_MainMenu, bundle)
        }

        binding.addPoke.setOnClickListener {
            println("inside poke taem %%%%%%% "+ collectionPoks)
            println("indide hashp "+ collectionPokesImgDictionary)
            var bundle = Bundle()
            var listPokes = adapter.getCurrentTeam()
            pokemons = gson.toJson(listPokes, object : TypeToken<ArrayList<Pokemon>>() {}.type )

            var pokeCollections = gson.toJson(collectionPoks, object : TypeToken<ArrayList<Poke>>() {}.type )
            var pokeCollectionsImgs = gson.toJson(collectionPokesImg, object : TypeToken<ArrayList<Bitmap>>() {}.type )
            bundle.putString("NewPoke", newPokemon)
            bundle.putString("teamPokes", pokemons)
            bundle.putString("collectionPokes", pokeCollections)
            bundle.putString("collectionPokesImgs", pokeCollectionsImgs)
            var collectionPokesImgDictionaryStr = gson.toJson(collectionPokesImgDictionary, object : TypeToken<HashMap<Int, Bitmap>>() {}.type )
            bundle.putString("collectionPokesImgDictionary", collectionPokesImgDictionaryStr)

            Navigation.findNavController(it).navigate(R.id.action_CurrentTeam_to_Collection, bundle)
            flag = 1
        }
    }

    // show image
    private fun showImg(pokemonImg: String, pokeId:Int) {

        lifecycleScope.launch(Dispatchers.IO) {
            var bitmap: Bitmap? = loadImage(pokemonImg)
            withContext(Dispatchers.Main) {
                if(bitmap != null){
                    collectionPokesImgDictionary[pokeId] = bitmap
                }
            }
        }
    }

    // load image
    private fun loadImage(pokemonImg: String): Bitmap? {
        var bitmap: Bitmap? = null
        var inputStream: InputStream?
        try {
            val url = URL(pokemonImg)
            val conn: HttpsURLConnection = url.openConnection() as HttpsURLConnection
            conn.requestMethod = "GET"
            conn.connect()
            inputStream = conn.inputStream
            bitmap = BitmapFactory.decodeStream(inputStream)
            inputStream.close()
            conn.disconnect()
        } catch (e: IOException) {
            e.printStackTrace()
        }
        return bitmap
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}