package ca.project.android_pokemon

import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.findNavController
import ca.project.android_pokemon.databinding.FragmentPokemartBinding
import kotlinx.coroutines.android.awaitFrame
import kotlin.random.Random

class PokeMart : Fragment() {

    private var _binding: FragmentPokemartBinding? = null
    private val binding get() = _binding!!
    private var canCapture:Boolean? = null
    private var addHP:Int? = null
    private var currentHp:Int? = null
    private var maxHp:Int? = null
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentPokemartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        var theme = resources.newTheme()
        var color = resources.getColor(R.color.potion_color, theme)
        var defaultColor = resources.getColor(R.color.poke_cokor, theme)

        // check if item is clicked
        var flexBall = 0
        var flex = 0
        binding.pokeBall.setOnClickListener {
            if(flexBall == 0){
                binding.pokeBall.setBackgroundColor(color)
                binding.potion.isClickable = false
                binding.potion.setBackgroundColor(Color.GRAY)

                // get the current hp, max hp of pokemon
                canCapture = capturePokemon(1, 1)
                flexBall = 1
            }else{
                binding.pokeBall.setBackgroundColor(defaultColor)
                binding.potion.setBackgroundColor(defaultColor)
                canCapture = null
                flexBall = 0
                binding.potion.isClickable = true
            }
        }


        binding.potion.setOnClickListener {
            if(flex == 0){
                binding.potion.setBackgroundColor(color)
                binding.pokeBall.setBackgroundColor(Color.GRAY)
                binding.pokeBall.isClickable = true
                addHP = 20
                flex = 1
            }else{
                binding.potion.setBackgroundColor(defaultColor)
                binding.pokeBall.setBackgroundColor(defaultColor)
                binding.pokeBall.isClickable = true
                addHP = null
                flex = 0
            }
        }
        binding.useItem.setOnClickListener {
            var bundle = Bundle()
            if(canCapture != null){
//                canCapture = true
                if(canCapture == true){
                    // add pokemon to the collection, update to database
                    view.findNavController().navigate(R.id.MainMenuFragment)
                    Toast.makeText(context, "Capture pokemon successful",
                        Toast.LENGTH_SHORT).show()
                }else{
                    view.findNavController().navigate(R.id.action_PokeMart_to_battleFragment)
                    Toast.makeText(context, "Capture pokemon failed",
                        Toast.LENGTH_SHORT).show()
                }
            }else if(addHP != null){
                // increase current hp by 20
                bundle.putInt("addHP", addHP!!)
                view.findNavController().navigate(R.id.action_PokeMart_to_battleFragment, bundle)
                Toast.makeText(context, "Increase Current HP by 20",
                    Toast.LENGTH_SHORT).show()
            }else{
                view.findNavController().navigate(R.id.action_PokeMart_to_battleFragment)
            }
        }
    }

    fun capturePokemon(currentHp:Int, maxHp:Int): Boolean {
        var percentagePoke = 100*(1-(currentHp/maxHp))
        var rand = Random.nextDouble()*100
//        println(rand)
        return rand <= percentagePoke
    }
}