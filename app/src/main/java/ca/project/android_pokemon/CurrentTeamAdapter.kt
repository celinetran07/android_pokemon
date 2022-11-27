package ca.project.android_pokemon

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ScrollView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.Pokemon


class CurrentTeamAdapter(val list_pokemons:ArrayList<Pokemon>):RecyclerView.Adapter<CurrentTeamAdapter.ViewHolder> (){
    companion object {
        private var newTeam: ArrayList<Pokemon> = ArrayList()
    }
    class ViewHolder(v: View):RecyclerView.ViewHolder(v){
        val onePokemon = v.findViewById<ConstraintLayout>(R.id.one_pokemon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.pokemon_items,parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        var pokemon = list_pokemons[position]
        val infoPokmon = "Name: ${pokemon.name} \n" +
                "Species: ${pokemon.species}    Level: ${pokemon.level}\n" +
                "Attack: ${pokemon.attack} Defense: ${pokemon.defense} \n" +
                "Current HP: ${pokemon.currentHP}"
        holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view).text = infoPokmon
        holder.onePokemon.findViewById<Button>(R.id.replace_pokemon).setOnClickListener{

                list_pokemons.removeAt(position)
                this.notifyDataSetChanged()
                if(list_pokemons.size == 0){
                    holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view).text = "You don't have pokemon in your team!"
                }
        }
//        var theme = holder.pokeCenter.resources.newTheme()
//        var color = holder.pokeCenter.resources.getColor(R.color.poke_center_selected, theme)
//        var oldcolor = holder.pokeCenter.resources.getColor(R.color.white, theme)
//        var black = holder.pokeCenter.resources.getColor(R.color.black, theme)
//        holder.pokeCenter.setOnClickListener{
//            if(PokeCenterAdapter.flag %2 == 0){
//                holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).setBackgroundColor(color)
//                holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).setTextColor(oldcolor)
//                PokeCenterAdapter.newTeam.add(pokemon)
//                PokeCenterAdapter.flag = 1
//            } else {
//                holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).setBackgroundColor(oldcolor)
//                holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).setTextColor(black)
//                PokeCenterAdapter.newTeam.remove(pokemon)
//                PokeCenterAdapter.flag = 0
//            }
//        }
    }

    override fun getItemCount(): Int = list_pokemons.size
    fun getCurrentTeam(): ArrayList<Pokemon> {
        return list_pokemons
    }
}