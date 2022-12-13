package ca.project.android_pokemon

import android.animation.TypeEvaluator
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.Navigation
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.ItemTouchHelper.ACTION_STATE_DRAG
import androidx.recyclerview.widget.LinearLayoutManager

import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.*
import ca.project.android_pokemon.databinding.FragmentChangeTeamBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.IOException
import java.io.InputStream
import java.net.URL
import java.util.Collections
import javax.net.ssl.HttpsURLConnection


/**
 * @author : Wanting Huang
 */

class ChangeTeam : Fragment() {

    private var _binding: FragmentChangeTeamBinding? = null
    private lateinit var recyclerView: RecyclerView
    private var gson = Gson()
    private lateinit var adapter: CurrentTeamAdapter

    private val binding get() = _binding!!
    private var listCurrentPokemon: ArrayList<Poke> = arrayListOf<Poke>()
    private var pokemons: String? = null
    private var defaultPoke:Poke? = null
    private var collectionPoks: ArrayList<Poke> = arrayListOf<Poke>()
    private var collectionPokesImgDictionary: HashMap<Int, Bitmap?> = hashMapOf<Int, Bitmap?>()

    private val pokeViewModel: PokeViewModel by viewModels {
        PokeViewModelFactory((activity?.application as PokeApplication).repository)
    }

    // player can change order of current team
     var simpleCallback = object : ItemTouchHelper.SimpleCallback(
        ItemTouchHelper.UP.or(ItemTouchHelper.DOWN).or(ItemTouchHelper.START)
            .or((ItemTouchHelper.END)), 0
    ) {
        override fun onSelectedChanged(viewHolder: RecyclerView.ViewHolder?, actionState: Int) {
            super.onSelectedChanged(viewHolder, actionState)
            if (actionState == ACTION_STATE_DRAG) {
                viewHolder?.itemView?.alpha = 0.5f
            }
        }

        override fun clearView(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder) {
            super.clearView(recyclerView, viewHolder)
            viewHolder?.itemView?.alpha = 1.0f
        }
        // sorting order of pokemon by clicking
        override fun onMove(
            recyclerView: RecyclerView,
            viewHolder: RecyclerView.ViewHolder,
            target: RecyclerView.ViewHolder
        ): Boolean {
            var start = viewHolder.adapterPosition
            var end = target.adapterPosition
            Collections.swap(listCurrentPokemon, start, end)
            recyclerView.adapter?.notifyItemMoved(start, end)
            return true
        }

        override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
            TODO("Not yet implemented")
        }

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
        // notification for player
        Toast.makeText(this.context, R.string.notificationForMovePoke, Toast.LENGTH_SHORT).show()
        Toast.makeText(this.context, R.string.timeForPressing, Toast.LENGTH_SHORT).show()

        // get default poke
        getDefaultPoke()

        // get all pokemons in the databse
        getPokeCollections()

        // get pokmon data in current team
        getCurrentTeamPoke()

        // get image of current team
        getCurrentTeamImage()

        // show list of pokemon in current team to player
        recyclerView = binding.recyclerView
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = CurrentTeamAdapter(listCurrentPokemon, collectionPokesImgDictionary)
        recyclerView.adapter = adapter

        // change order of team when player pressing on a pokemon
        val itemTouchHelper = ItemTouchHelper(simpleCallback)
        itemTouchHelper.attachToRecyclerView(recyclerView)


        // added current team to UI
        binding.goBackToMain.setOnClickListener {
            var bundle = Bundle()
            sendDataToMainMenu(bundle)
            findNavController().navigate(R.id.action_CurrentTeam_to_MainMenu, bundle)
        }

        // click add btn will select new pokemon from pokemon collections
        binding.addPoke.setOnClickListener {
            var bundle = Bundle()
            sendDataToCollection(bundle)
            Navigation.findNavController(it).navigate(R.id.action_CurrentTeam_to_Collection, bundle)
        }
    }

    private fun getPokeCollections() {
        lifecycleScope.launch {
            // get all pokemons in DB
            pokeViewModel.allPoke.observe(viewLifecycleOwner) { pokes ->
                pokes.forEach { poke ->
                    collectionPoks.add(poke)
                }
            }
            // get all images of Pokemons
            pokeViewModel.allSprites.observe(viewLifecycleOwner) { sprList ->
                sprList.forEach { sprite ->
                    showImg(sprite.front, sprite.spritesPokeId)
                }
            }
        }
    }

    // send data of current team poke to main menu
    private fun sendDataToMainMenu(bundle: Bundle) {
        // get pokemon in the current team
        var listPokes = adapter.getCurrentTeam()
        println("pokes"+listPokes)
        pokemons = gson.toJson(listPokes, object : TypeToken<ArrayList<Poke>>() {}.type)

        var pokeImage = gson.toJson(
            collectionPokesImgDictionary,
            object : TypeToken<HashMap<Int, Bitmap?>>() {}.type
        )
        bundle.putString("teamPokes", pokemons)
        bundle.putString("teamPokesImgs", pokeImage)
    }

    // send data of collection pokemon and current team to collection fragement
    private fun sendDataToCollection(bundle: Bundle) {
        var listPokes = adapter.getCurrentTeam()
        pokemons = gson.toJson(listPokes, object : TypeToken<ArrayList<Poke>>() {}.type)

        // pokemon collection data
        var pokeCollections =
            gson.toJson(collectionPoks, object : TypeToken<ArrayList<Poke>>() {}.type)
        bundle.putString("teamPokes", pokemons)
        bundle.putString("collectionPokes", pokeCollections)
        var collectionPokesImgDictionaryStr = gson.toJson(
            collectionPokesImgDictionary,
            object : TypeToken<HashMap<Int, Bitmap>>() {}.type
        )
        bundle.putString("collectionPokesImgDictionary", collectionPokesImgDictionaryStr)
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
            if(listPokesInCurrentTeam != null){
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
            collectionPokesImgDictionary = collectionPokesImgDictionaryTemporal
        }
    }

    private fun getDefaultPoke(){
        var poke = arguments?.getString("defaultPokemon")
        if(poke!= null){
            defaultPoke = gson.fromJson<Poke>(poke, object : TypeToken<Poke>(){}.type)
        }
        println("default poke"+defaultPoke)
        if(defaultPoke != null && listCurrentPokemon.size == 0){
            listCurrentPokemon.add(defaultPoke!!)
        }
    }

    // added all pokemon images
    private fun showImg(pokemonImg: String, pokeId: Int) {
        lifecycleScope.launch(Dispatchers.IO) {
            var bitmap: Bitmap? = loadImage(pokemonImg)
            withContext(Dispatchers.Main) {
                if (bitmap != null) {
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