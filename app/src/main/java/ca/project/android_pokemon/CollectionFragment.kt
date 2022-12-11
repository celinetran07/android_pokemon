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

    private val binding get() = _binding!!
    private var _binding: FragmentCollectionBinding? = null

    private lateinit var recyclerView: RecyclerView
    private var gson = Gson()
    private lateinit var adapter: CollectionAdapter

    private var listCurrentPokemon: ArrayList<Poke?> = ArrayList<Poke?>()
    private var collectionPokes: ArrayList<Poke> = ArrayList<Poke>()
    private var collectionPokesImgDictionary: HashMap<Int, Bitmap?> = hashMapOf<Int, Bitmap?>()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentCollectionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // get image of all pokemons
        var collectionPokesImgDictionaryStr = arguments?.getString("collectionPokesImgDictionary")
        if (collectionPokesImgDictionaryStr != null) {
            var collectionPokesImgDictionaryTemporal = gson.fromJson<HashMap<Int, Bitmap?>>(
                collectionPokesImgDictionaryStr,
                object : TypeToken<HashMap<Int, Bitmap?>>() {}.type
            )
            collectionPokesImgDictionary = collectionPokesImgDictionaryTemporal
        }

        // get collection of pokemons
        var pokes = arguments?.getString("collectionPokes")
        if (pokes != null) {
            var listPokes = gson.fromJson<ArrayList<Poke>>(
                pokes,
                object : TypeToken<ArrayList<Poke>>() {}.type
            )
            println("poke inside collection "+ listPokes)
            collectionPokes.addAll(listPokes)

//            println("poke inside collection "+ collectionPokes)
        }

        // get current team of pokemons
        var listPokeInTeam = arguments?.getString("teamPokes")
        if (listPokeInTeam != null) {
            var listPokesInCurrentTeam = gson.fromJson<ArrayList<Poke?>>(
                listPokeInTeam,
                object : TypeToken<ArrayList<Poke?>>() {}.type
            )
            listCurrentPokemon.addAll(listPokesInCurrentTeam)
        }


        // show list of pokemon in current team to player
        recyclerView = binding.recyclerView
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter =
            CollectionAdapter(collectionPokes, listCurrentPokemon, collectionPokesImgDictionary)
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
        var teamPokeImage = adapter.pokeImage()
        var pokemons = gson.toJson(teamPokes, object : TypeToken<ArrayList<Poke>>() {}.type)
        var pokeImgs = gson.toJson(teamPokeImage, object : TypeToken<HashMap<Int, Bitmap>>() {}.type)

        var bundle = Bundle()
        bundle.putString("teamPokes", pokemons)
        bundle.putString("teamPokesImgs", pokeImgs)
        findNavController().navigate(R.id.action_Collection_to_PokeCenter, bundle)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}