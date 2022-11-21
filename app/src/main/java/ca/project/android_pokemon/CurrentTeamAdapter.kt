package ca.project.android_pokemon

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class CurrentTeamAdapter(val list_pokemons:Array<String>):RecyclerView.Adapter<CurrentTeamAdapter.ViewHolder> (){
    class ViewHolder(v: View):RecyclerView.ViewHolder(v){
        val onePokemon = v.findViewById<LinearLayout>(R.id.one_pokemon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.pokemon_items,parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        var pokemon = list_pokemons[position]
        holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view).text = pokemon

        val packageName = "ca.project.android_pokemon"
//

    }

    override fun getItemCount(): Int = list_pokemons.size;
}