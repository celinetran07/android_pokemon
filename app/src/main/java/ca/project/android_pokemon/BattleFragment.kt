package ca.project.android_pokemon

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.add
import androidx.navigation.fragment.findNavController
import ca.project.android_pokemon.data.Poke
import ca.project.android_pokemon.databinding.FragmentBattleStatusBinding
import com.google.gson.Gson


class BattleFragment : Fragment() {
    private val statusFragment = BattleStatusFragment()
    private val fightFragment = FightFragment()
    private var myPoke: Poke? = null
    private var gson = Gson()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
         var jsonPoke = arguments?.getString("myPoke")
        myPoke = gson.fromJson<Poke>(jsonPoke, Poke::class.java)
        Log.d("BattleFragment-------------", myPoke.toString())
        //add BattleStatusFragment in current fragment's FragmentLayout



        var listPokeInTeamJson = arguments?.getString("teamPokes")
        var pokemonImgJson = arguments?.getString("teamPokesImgs")

        var bundle = Bundle()
        bundle.putString("teamPokes", listPokeInTeamJson)
        bundle.putString("teamPokesImgs", pokemonImgJson)

        val ft = childFragmentManager.beginTransaction()
        statusFragment.arguments = bundle
        ft.replace(R.id.stateFly, statusFragment)
        ft.commit()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

       return inflater.inflate(R.layout.fragment_battle, container, false)

    }


}