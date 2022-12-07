package ca.project.android_pokemon

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.*
import ca.project.android_pokemon.databinding.FragmentCollectionBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.*
import java.io.IOException
import java.io.InputStream
import java.net.URL
import javax.net.ssl.HttpsURLConnection

class CollectionFragment : Fragment() {
    private var _binding: FragmentCollectionBinding? = null
    private lateinit var recyclerView: RecyclerView
    private var gson = Gson()
    private lateinit var adapter: CollectionAdapter

    private val binding get() = _binding!!
    private var listCurrentPokemon: ArrayList<Poke> = ArrayList<Poke>()
    private var listCurrentPokemonImg: ArrayList<Bitmap> = ArrayList<Bitmap>()

    private var newPokemon: Pokemon? = null
    private var collectionPokesImgDictionary:  HashMap<Int, Bitmap?> = hashMapOf<Int, Bitmap?>()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentCollectionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var pokes = arguments?.getString("collectionPokes")
        var listPokeInTeam = arguments?.getString("teamPokes")
        var collectionPokesImgs = arguments?.getString("collectionPokesImgs")
        var collectionPokesImgDictionaryStr = arguments?.getString("collectionPokesImgDictionary")

        if(collectionPokesImgDictionaryStr != null){
            var collectionPokesImgDictionaryTemporal = gson.fromJson<HashMap<Int, Bitmap?>>(collectionPokesImgDictionaryStr, object : TypeToken<HashMap<Int, Bitmap?>>() {}.type )
            collectionPokesImgDictionary = collectionPokesImgDictionaryTemporal
        }
        if (pokes != null) {
            var listPokesInCurrentTeam = gson.fromJson<ArrayList<Poke>>(
                pokes,
                object : TypeToken<ArrayList<Poke>>() {}.type
            )
            if (listPokesInCurrentTeam != null) {
                listCurrentPokemon.addAll(listPokesInCurrentTeam)
            }
        }
        // added images
        if (collectionPokesImgs != null) {
            var listPokesImgs = gson.fromJson<ArrayList<Bitmap>>(
                collectionPokesImgs,
                object : TypeToken<ArrayList<Bitmap>>() {}.type
            )
            if (listPokeInTeam != null) {
                listCurrentPokemonImg.addAll(listPokesImgs)
            }
        }

        if (listPokeInTeam != null) {
//            var listPokesInCurrentTeam = gson.fromJson<ArrayList<Poke>>(
//                listPokeInTeam,
//                object : TypeToken<ArrayList<Pokemon>>() {}.type
//            )
//            if (listPokesInCurrentTeam != null) {
//                listCurrentPokemon.addAll(listPokesInCurrentTeam)
//            }
        }


        // show list of pokemon in current team to player
        recyclerView = binding.recyclerView
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = CollectionAdapter(listCurrentPokemon, listCurrentPokemon, collectionPokesImgDictionary)
        recyclerView.adapter = adapter


        // get pokemon from main menu

//        var poke = arguments?.getString("NewPoke")

//        var listPokeInTeam = arguments?.getString("teamPokes")
//        // added default poke to the main team
//        if (listPokeInTeam != null) {
//            var listPokesInCurrentTeam = gson.fromJson<ArrayList<Poke>>(
//                listPokeInTeam,
//                object : TypeToken<ArrayList<Pokemon>>() {}.type
//            )
//            if (listPokesInCurrentTeam != null) {
//                listCurrentPokemon.addAll(listPokesInCurrentTeam)
//            }
//        }
//
//        if (poke != null) {
//            newPokemon = gson.fromJson<Pokemon>(poke, object : TypeToken<Pokemon>() {}.type)
//        }


        // added current team to UI
        binding.goBackToChangeTeam.setOnClickListener {
            // get pokemon in the current team
            backToTeam()
        }
    }


    // go back to the current team
    fun backToTeam() {
        var teamPokes = adapter.addPoke()
        var pokemons = gson.toJson(teamPokes, object : TypeToken<ArrayList<Poke>>() {}.type)
        var bundle = Bundle()
        bundle.putString("teamPokes", pokemons)
        findNavController().navigate(R.id.action_Collection_to_PokeCenter, bundle)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    // show image
    private fun showImg(pokemonImg: String) {
        lifecycleScope.launch(Dispatchers.IO) {
            var bitmap: Bitmap? = loadImage(pokemonImg)
            withContext(Dispatchers.Main) {
                if (bitmap != null) {
                   listCurrentPokemonImg.add(bitmap)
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
}