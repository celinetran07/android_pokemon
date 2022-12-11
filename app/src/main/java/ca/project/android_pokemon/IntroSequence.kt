package ca.project.android_pokemon

import android.location.GnssAutomaticGainControl
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import ca.project.android_pokemon.data.*
import ca.project.android_pokemon.databinding.FragmentIntroSequenceBinding
import kotlinx.coroutines.*

/**
 * A simple [Fragment] subclass.
 * Use the [IntroSequence.newInstance] factory method to
 * create an instance of this fragment.
 */
class IntroSequence : Fragment() {
    private var _binding: FragmentIntroSequenceBinding? = null
    private lateinit var newPoke: Poke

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
    ): View {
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

    //no use
    private fun checkFetchDataInDB(name:String){
        pokeViewModel.findByName(name).observe(viewLifecycleOwner){poke ->
            if(poke ==null){
                newPoke=poke
                Toast.makeText(context, "Pokemon is not created", Toast.LENGTH_SHORT).show()
            }
        }
    }
    //CREATING NEW USER POKEMON
    private fun createFirstPKM(){
        var species = ""
        when (binding.pokemonRg.checkedRadioButtonId){
            R.id.bulbasaur_btn-> species = "charmander"
            R.id.charmander_btn -> species = "bulbasaur"
            R.id.squirtle_btn -> species = "squirtle"
        }
        val name = binding.pkNameEt.text.toString()
        bundle.putString("defaultPokemon", name)
        lifecycleScope.launch{
            activity?.let { handleThreading(species, pokeViewModel, it.applicationContext) }
            pokeViewModel.updateName(name, species)
            Log.d("create 1st poke----------", name)
        }

    }


    }