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
        val pokemon = list_pokemons[position]
        this.notifyDataSetChanged()
        pokemon.currentHP = pokemon.maxHP
        val infoPokmon = "Name: ${pokemon.name} \n" +
                "Species: ${pokemon.species} \n" +
                "Attack: ${pokemon.attack} Defense: ${pokemon.defense} \n" +
                "Current HP: ${pokemon.currentHP}"
        holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).text = infoPokmon
    }

    override fun getItemCount(): Int = list_pokemons.size

    fun resetHP(): ArrayList<Pokemon> {
        return list_pokemons
    }
}
