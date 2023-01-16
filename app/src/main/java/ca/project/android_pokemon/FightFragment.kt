package ca.project.android_pokemon

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.Move
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken


/**
 * @author : Wanting Huang, Shirley Maa
 */

class FightFragment : Fragment() {
    private lateinit var recyclerView: RecyclerView
    private var movesList: ArrayList<Move> = arrayListOf()
    private var gson = Gson()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_fight, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        var moveJsonObject = arguments?.getString("movesJson")
        if (moveJsonObject != null) {
            var tempMoves = gson.fromJson<ArrayList<Move>>(
                moveJsonObject,
                object : TypeToken<ArrayList<Move>>() {}.type
            )
            println("temp moves "+tempMoves)
            if (tempMoves != null) {
                movesList.addAll(tempMoves)
            }

        }
        var pokemonImg = arguments?.getString("teamPokesImgs")
        var listPokeInTeamJson = arguments?.getString("teamPokes")
        recyclerView = view.findViewById(R.id.moveRecycleView)!!
        recyclerView.layoutManager = LinearLayoutManager(context)
        // parameter of move list
        recyclerView.adapter = FightAdapter(movesList, pokemonImg!!, listPokeInTeamJson!!)
    }
}
