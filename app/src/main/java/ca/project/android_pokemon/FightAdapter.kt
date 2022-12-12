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

class FightAdapter(movelist: MutableList<Move>) : RecyclerView.Adapter<FightAdapter.FightViewHolder> (){
    private var movelist = mutableListOf<String>("tackle", "tail-whip", "quick-attack")

    //use move_item.xml to hold each moves
    inner class FightViewHolder(view: View): RecyclerView.ViewHolder(view){

        var moveHolder : TextView
        init {
            moveHolder = view.findViewById(R.id.moveTextItem)
            view.setOnClickListener {
                val position: Int= adapterPosition
                Toast.makeText(view.context, "you select ${movelist[position]}",
                    Toast.LENGTH_LONG).show()
            }
        }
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
        holder.moveHolder.text = movelist[position]
    }







}
