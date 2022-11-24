package ca.project.android_pokemon

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.Pokemon


class CurrentTeamAdapter(val list_pokemons:ArrayList<Pokemon>):RecyclerView.Adapter<CurrentTeamAdapter.ViewHolder> (){
    class ViewHolder(v: View):RecyclerView.ViewHolder(v){
        val onePokemon = v.findViewById<ScrollView>(R.id.one_pokemon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.pokemon_items,parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        var pokemon = list_pokemons[position]
        val infoPokmon = "Name: ${pokemon.name} \n" +
                "Species: ${pokemon.species} \n" +
                "Attack: ${pokemon.attack} Defense: ${pokemon.defense} \n" +
                "Max HP: ${pokemon.maxHP}"
        holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view).text = infoPokmon
        holder.onePokemon.findViewById<Button>(R.id.replace_pokemon).setOnClickListener{
                list_pokemons.removeAt(position)
                this.notifyDataSetChanged()
        }
    }

    override fun getItemCount(): Int = list_pokemons.size;
}