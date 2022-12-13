package ca.project.android_pokemon

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.Move
import ca.project.android_pokemon.data.Moves
import ca.project.android_pokemon.data.Pokemon
import com.google.gson.Gson
import kotlinx.coroutines.currentCoroutineContext

class FightAdapter(
    var movelist: MutableList<Move>,
    var pokemonImg: String,
    var listPokeInTeamJson: String
) :
    RecyclerView.Adapter<FightAdapter.FightViewHolder>() {
    //    private var movelist = mutableListOf<String>("tackle", "tail-whip", "quick-attack")
    private var gson = Gson()

    //use move_item.xml to hold each moves
    class FightViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val moveHolder: TextView? = view.findViewById<TextView>(R.id.moveTextItem)
    }

    override fun getItemCount(): Int {
        return movelist.size
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FightViewHolder {
        val layout = LayoutInflater
            .from(parent.context)
            .inflate(R.layout.move_item, parent, false)
        return FightViewHolder(layout)

    }

    override fun onBindViewHolder(holder: FightViewHolder, position: Int) {
        var move = movelist[position]
        var bundle = Bundle()
        holder.moveHolder?.findViewById<TextView>(R.id.moveTextItem)?.text = move.move
        holder.moveHolder?.setOnClickListener {
            Toast.makeText(holder.moveHolder.context, R.string.chooseActiveMove, Toast.LENGTH_SHORT)
                .show()
            bundle.putString("activeMove", gson.toJson(move))
            bundle.putString("teamPokes", listPokeInTeamJson)
            bundle.putString("teamPokesImgs", pokemonImg)
            holder.itemView.findNavController().navigate(R.id.battleFragment, bundle)
        }
    }
}

