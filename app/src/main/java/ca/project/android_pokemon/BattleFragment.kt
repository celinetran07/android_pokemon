package ca.project.android_pokemon

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.navigation.fragment.findNavController
import ca.project.android_pokemon.databinding.FragmentBattleStatusBinding


class BattleFragment : Fragment() {
    private val statusFragment = BattleStatusFragment()
    private val fightFragment = FightFragment()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //add BattleStatusFragment in current fragment's FragmentLayout
        val ft = childFragmentManager.beginTransaction()
        ft.replace(R.id.stateFly, statusFragment)//
        ft.commit()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

       return inflater.inflate(R.layout.fragment_battle, container, false)

    }


}