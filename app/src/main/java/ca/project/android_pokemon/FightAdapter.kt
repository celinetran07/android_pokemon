package ca.project.android_pokemon

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.Move
import ca.project.android_pokemon.data.Pokemon

class FightAdapter(var movelist: MutableList<Move>) : RecyclerView.Adapter<FightAdapter.FightViewHolder> (){
//    private var movelist = mutableListOf<String>("tackle", "tail-whip", "quick-attack")

    //use move_item.xml to hold each moves
    class FightViewHolder(view: View): RecyclerView.ViewHolder(view){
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
        holder.moveHolder?.findViewById<TextView>(R.id.moveTextItem)?.text  = move.toString()

    }







}
