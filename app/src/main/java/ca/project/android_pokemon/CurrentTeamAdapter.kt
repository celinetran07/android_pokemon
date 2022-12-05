package ca.project.android_pokemon

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ScrollView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.Pokemon
import java.util.Collections


class CurrentTeamAdapter(val list_pokemons:ArrayList<Pokemon>):RecyclerView.Adapter<CurrentTeamAdapter.ViewHolder> (){
    companion object {
        private var pokemonOrder: ArrayList<Int> = arrayListOf()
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
                if(list_pokemons.size == 0){
                    holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view).text = "You don't have pokemon in your team!"
                }
            this.notifyItemRemoved(position)
        }

        var theme = holder.onePokemon.resources.newTheme()
        var color = holder.onePokemon.resources.getColor(R.color.poke_center_selected, theme)

        var flag = 0
        holder.onePokemon.setOnClickListener{
            if(flag%2 == 0){
                holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view).setBackgroundColor(color)
                holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view).setTextColor(Color.WHITE)
                flag++
                pokemonOrder.add(holder.adapterPosition)
                println(holder.adapterPosition.toString()+" -----layout-------->"+holder.layoutPosition)
                println(" -----old-------->"+holder.oldPosition)

            } else {
                flag++
                pokemonOrder.remove(holder.adapterPosition)
                holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view).setBackgroundColor(Color.WHITE)
                holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view).setTextColor(Color.GRAY)
            }

            if(pokemonOrder.size == 2){
                var tmp = list_pokemons[pokemonOrder[0]]
                list_pokemons[pokemonOrder[0]] = list_pokemons[pokemonOrder[1]]
                list_pokemons[pokemonOrder[1]] = tmp
                this.notifyDataSetChanged()
                pokemonOrder.clear()
                holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view).setBackgroundColor(Color.WHITE)
                holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view).setTextColor(Color.GRAY)
            }
        }
    }

    override fun getItemCount(): Int = list_pokemons.size
    fun getCurrentTeam(): ArrayList<Pokemon> {
        return list_pokemons
    }
    fun orderPokemon(): ArrayList<Int> {
//        if(pokemonOrder.size >2){
//           pokemonOrder.subList(0, pokemonOrder.size-2).clear()
//        }
        return pokemonOrder
    }
}