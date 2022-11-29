package ca.project.android_pokemon

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import androidx.transition.Visibility
import ca.project.android_pokemon.data.Poke
import ca.project.android_pokemon.data.Pokemon


class CollectionAdapter(var newPokemon: Pokemon?, var current_pokemons:ArrayList<Pokemon>):RecyclerView.Adapter<CollectionAdapter.ViewHolder> (){
    companion object{
        private var pokemons = ArrayList<Pokemon>()
    }
    class ViewHolder(v: View):RecyclerView.ViewHolder(v){
        val pokeCenter = v.findViewById<ConstraintLayout>(R.id.poke_center)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.poke_center_items,parent, false)
        return ViewHolder(v)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val pokemon = pokemons[position]
        val infoPokmon = "Name: ${pokemon.name} \n" +
                "Species: ${pokemon.species} \n" +
                "Attack: ${pokemon.attack} Defense: ${pokemon.defense} \n" +
                "Max HP: ${pokemon.maxHP}"
        holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).text = infoPokmon
        var theme = holder.pokeCenter.resources.newTheme()
        var color = holder.pokeCenter.resources.getColor(R.color.poke_center_selected, theme)

        var temp_team = current_pokemons
        for (poke in temp_team){
            poke.currentHP = poke.maxHP
        }
        var flag = 0
        if(temp_team.contains(pokemon)){
//            holder.pokeCenter.visibility = View.GONE
            holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).setBackgroundColor(Color.GRAY)
            holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).setTextColor(Color.BLACK)
        }else{
            holder.pokeCenter.setOnClickListener{
                if(current_pokemons.size < 6){
                    if(flag == 0){
                        holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).setBackgroundColor(color)
                        holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).setTextColor(Color.WHITE)
                        current_pokemons.add(pokemon)
                        flag = 1
                    } else {
                        holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).setBackgroundColor(Color.WHITE)
                        holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).setTextColor(Color.BLACK)
                        current_pokemons.remove(pokemon)
                        flag = 0
                    }
                }
            }
        }
    }

    override fun getItemCount(): Int = pokemons.size

    fun addPoke(): ArrayList<Pokemon> {
        return current_pokemons
    }
    fun savePoke():ArrayList<Pokemon>{
        var tmp = newPokemon
        if(newPokemon != null){
            pokemons.add(newPokemon!!)
            tmp!!.name = "wwwww"
            tmp.currentHP = newPokemon!!.maxHP
            pokemons.add(tmp!!)
        }
        return pokemons
    }
}
