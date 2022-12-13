package ca.project.android_pokemon

import android.os.Bundle
import android.provider.Settings.Global
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.findNavController
import ca.project.android_pokemon.data.*
import ca.project.android_pokemon.databinding.FragmentIntroSequenceBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.*
import org.json.JSONArray
import org.json.JSONObject
import kotlin.math.pow


/**
 * A simple [Fragment] subclass.
 * Use the [IntroSequence.newInstance] factory method to
 * create an instance of this fragment.
 */
class IntroSequence() : Fragment() {
    private var _binding: FragmentIntroSequenceBinding? = null
    private var newPoke:Poke? = null

    //-----celine--------------------------------
    lateinit var newPokemon: Pokemon
    //-----------------------------------------

    private val pokeViewModel: PokeViewModel by viewModels {
        PokeViewModelFactory((activity?.application as PokeApplication).repository)
    }
    val bundle = Bundle()


    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        // Inflate the layout for this fragment
        _binding = FragmentIntroSequenceBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonSecond.setOnClickListener {
            createFirstPKM()
            view.findNavController().navigate(R.id.action_SecondFragment_to_MainMenu, bundle)
        }
    }
    //CREATING NEW USER POKEMON
    private fun createFirstPKM() {
        var species = ""
        when (binding.pokemonRg.checkedRadioButtonId) {
            R.id.bulbasaur_btn -> species = "bulbasaur"
            R.id.charmander_btn -> species = "charmander"
            R.id.squirtle_btn -> species = "squirtle"
        }
        val name = binding.pkNameEt.text.toString()
        //send name to next fragement
        bundle.putString("myDefaultPokeName", name)
        //fetch the pokemon from API and save in the database
        var job = lifecycleScope.launch(Dispatchers.IO) {
            activity?.let {
                handleThreading(species, name, pokeViewModel, it.applicationContext) }
            pokeViewModel.updateName(name, species)
            pokeViewModel.updateLevel(10, name)

//            pokeViewModel.updateStatistic(0,100,0,0,0,0,0,name)
//            pokeViewModel.updateLevel(10, name)
//            pokeViewModel.updateHp(30, name )

        GlobalScope.launch {

//            activity?.let { handleThreading(species, pokeViewModel, it.applicationContext) }
            activity?.let { handleThreading("20", "1", pokeViewModel, it.applicationContext) }
            activity?.let { handleThreading("squirtle","2", pokeViewModel, it.applicationContext) }
            activity?.let { handleThreading("ivysaur", "3", pokeViewModel, it.applicationContext) }
            activity?.let { handleThreading("charmeleon","4", pokeViewModel, it.applicationContext) }
            activity?.let { handleThreading("charizard","5", pokeViewModel, it.applicationContext) }
            activity?.let { handleThreading("wartortle","5", pokeViewModel, it.applicationContext) }
            activity?.let { handleThreading("blastoise","7", pokeViewModel, it.applicationContext) }
            activity?.let { handleThreading("13","8", pokeViewModel, it.applicationContext) }
        }
    }
}
    }



