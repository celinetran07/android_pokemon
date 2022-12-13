package ca.project.android_pokemon

import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import ca.project.android_pokemon.data.Poke
import ca.project.android_pokemon.data.PokeApplication
import ca.project.android_pokemon.data.PokeViewModel
import ca.project.android_pokemon.data.PokeViewModelFactory
import ca.project.android_pokemon.databinding.FragmentPokemartBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.random.Random


/**
 * @author : Wanting Huang
 */

class PokeMartkFragment : Fragment() {
    private var _binding: FragmentPokemartBinding? = null
    private val binding get() = _binding!!
    private var gson = Gson()

    private var addHP: Int = 0
    private var captureBall: Boolean = false
    private var activePoke: Poke? = null
    private val pokeViewModel: PokeViewModel by viewModels {
        PokeViewModelFactory((activity?.application as PokeApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentPokemartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        var pokemonImg = arguments?.getString("teamPokesImgs")
        var listPokeInTeamJson = arguments?.getString("teamPokes")


        // when click capture wild pokemon, it will by chance caputre it
        binding.pokeBall.setOnClickListener {
            binding.pokeBall.setBackgroundColor(Color.parseColor("#8DB6CD"))
            binding.potion.setBackgroundColor(Color.WHITE)
            addHP = 0
            captureBall = true
        }

        // when use potion, the active pokemo's current Hp will increase
        binding.potion.setOnClickListener {
            binding.potion.setBackgroundColor(Color.parseColor("#8DB6CD"))
            binding.pokeBall.setBackgroundColor(Color.WHITE)
            addHP = 20
            captureBall = false
        }

        binding.useItem.setOnClickListener {
            var bundle = Bundle()
            bundle.putString("teamPokes", listPokeInTeamJson)
            bundle.putString("teamPokesImgs", pokemonImg)
            if (addHP == 20) {
                getDataofCurrentPoke()
                bundle.putString("activePoke", gson.toJson(activePoke))
                view.findNavController().navigate(R.id.battleFragment, bundle)
                Toast.makeText(
                    context, "Increase Current HP by 20",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                capturePokemon(bundle)
            }
        }
    }

    // when use poke player has chance capture it
    fun capturePokemon(bundle: Bundle) {
        var opponentJsonObject = arguments?.getString("opponent")
        if (opponentJsonObject != null) {
            var opponent =
                gson.fromJson<Poke>(opponentJsonObject, object : TypeToken<Poke>() {}.type)
            var percentagePoke = 100 * (1 - (opponent.currentHp / opponent.baseStateMaxHp))
            var rand = Random.nextDouble() * 100
            if (rand <= percentagePoke) {
                // update pokemon to DB
                view?.findNavController()?.navigate(R.id.MainMenuFragment, bundle)
                Toast.makeText(
                    context, "Capture pokemon successful",
                    Toast.LENGTH_SHORT
                ).show()
            }
        } else {
            view?.findNavController()?.navigate(R.id.battleFragment, bundle)
            Toast.makeText(
                context, "Capture pokemon failed",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // get data of current pokemon
    fun getDataofCurrentPoke() {
        var currentPokeJson = arguments?.getString("activePoke")
        if (currentPokeJson != null) {
            var pokeTemp = gson.fromJson<Poke>(currentPokeJson, object : TypeToken<Poke>() {}.type)
            if (pokeTemp != null) {
                activePoke = pokeTemp
                activePoke!!.currentHp = pokeTemp.currentHp + addHP
                // updata to DB
                lifecycleScope.launch(Dispatchers.IO) {
                    var tempHp = activePoke!!.currentHp + addHP
                    if (tempHp > activePoke!!.baseStateMaxHp) {
                        pokeViewModel.updateHp(activePoke!!.baseStateMaxHp, activePoke!!.name)
                    } else {
                        pokeViewModel.updateHp(tempHp, activePoke!!.name)
                    }
                }
            }
        }
    }
}