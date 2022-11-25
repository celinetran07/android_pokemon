package ca.project.android_pokemon

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ScrollView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.Pokemon


class PokeCenterAdapter(val list_pokemons:ArrayList<Pokemon>):RecyclerView.Adapter<PokeCenterAdapter.ViewHolder> (){
    companion object {
        private var flag: Int = 0
        private var newTeam: ArrayList<Pokemon> = ArrayList()
    }

    class ViewHolder(v: View):RecyclerView.ViewHolder(v){
        val pokeCenter = v.findViewById<ConstraintLayout>(R.id.poke_center)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.poke_center_items,parent, false)
        return ViewHolder(v)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        var pokemon = list_pokemons[position]
        val infoPokmon = "Name: ${pokemon.name} \n" +
                "Species: ${pokemon.species} \n" +
                "Attack: ${pokemon.attack} Defense: ${pokemon.defense} \n" +
                "Max HP: ${pokemon.maxHP}"
        holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).text = infoPokmon
        var theme = holder.pokeCenter.resources.newTheme()
        var color = holder.pokeCenter.resources.getColor(R.color.poke_center_selected, theme)
        var oldcolor = holder.pokeCenter.resources.getColor(R.color.white, theme)
        var black = holder.pokeCenter.resources.getColor(R.color.black, theme)

        holder.pokeCenter.setOnClickListener{
            if(flag%2 == 0){
                holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).setBackgroundColor(color)
                holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).setTextColor(oldcolor)
                newTeam.add(pokemon)
                flag = 1
            } else {
                holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).setBackgroundColor(oldcolor)
                holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).setTextColor(black)
                newTeam.remove(pokemon)
                flag = 0
            }
        }

    }

    override fun getItemCount(): Int = list_pokemons.size

    fun addToTeam(): ArrayList<Pokemon> {
        return newTeam
    }
}
