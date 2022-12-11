package ca.project.android_pokemon

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import ca.project.android_pokemon.data.createPokemon
import ca.project.android_pokemon.data.*
import ca.project.android_pokemon.databinding.FragmentIntroSequenceBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.*


/**
 * A simple [Fragment] subclass.
 * Use the [IntroSequence.newInstance] factory method to
 * create an instance of this fragment.
 */
class IntroSequence() : Fragment() {
    lateinit var newPokemon : Pokemon
    private var _binding: FragmentIntroSequenceBinding? = null
    private val pokeViewModel: PokeViewModel by viewModels {
        PokeViewModelFactory((activity?.application as PokeApplication).repository)
    }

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
            val bundle = Bundle()
            createFirstPKM()
//                if ( view != null){
//                pokeViewModel.findByName(name).observe(viewLifecycleOwner) { poke ->
//                    if (poke != null) {
//                        println("----------" + poke.name + ", " + poke.level)
//                    }
//                }
//                }

            //val pokemon = gson.toJson(newPokemon, object : TypeToken<Pokemon>() {}.type)
            //bundle.putString("defaultPokemon", pokemon)
            view.findNavController().navigate(R.id.action_SecondFragment_to_MainMenu)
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

        CoroutineScope(Dispatchers.IO).launch {
            newPokemon = createPokemon(5, species, name)
            println("-----------"+newPokemon)
            //updateLevel(2621)
        }



//shirley-----------------------------call fetch data-------------------------------
        lifecycleScope.launch {
            activity?.let { handleThreading(species, pokeViewModel, it.applicationContext) }
            pokeViewModel.updateName(name, species)
        }
//            pokeViewModel.updateLevel(10, name)
//            pokeViewModel.updateHp(30, name )
//            pokeViewModel.updateStatistic(0,100,0,0,0,0,0,name)
//            }
//        }

        Toast.makeText(this.context, R.string.createdMsg, Toast.LENGTH_SHORT).show()

//        lifecycleScope.launch {
//            pokeViewModel.findMovesBattleByID(1).observe(viewLifecycleOwner) { poke ->
//                Log.d("findByMoveBattle---------", poke.name)
//            }
//        }
    }
}
