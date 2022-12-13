package ca.project.android_pokemon

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.Poke


/**
 * @author : Wanting Huang
 */

class CurrentTeamAdapter(
    val list_pokemons: ArrayList<Poke>,
    var currentPokeImage: HashMap<Int, Bitmap?>,
) : RecyclerView.Adapter<CurrentTeamAdapter.ViewHolder>() {
    private lateinit var context: Context

    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val pokemonLayout: ConstraintLayout = v.findViewById<ConstraintLayout>(R.id.one_pokemon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        context = parent.context
        val v = LayoutInflater.from(parent.context).inflate(R.layout.pokemon_items, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        var pokemon = list_pokemons[position]
        val infoPokmon = "Name: ${pokemon.name} \n" +
                "Species: ${pokemon.species}   \n " +
                "Level: ${pokemon.level}\n" +
                "Attack: ${pokemon.baseStateAttack} \n " +
                "Defense: ${pokemon.baseStatDefense} \n" +
                "Current HP: ${pokemon.currentHp} \n"
        holder.pokemonLayout.findViewById<TextView>(R.id.one_pokemon_text_view).text = infoPokmon
        holder.pokemonLayout.findViewById<ImageView>(R.id.one_pokemon_image)
            .setImageBitmap(currentPokeImage[pokemon.pokemonNumber])

        setDefaultPokeImage(holder, pokemon)
        // if click remove button, it will removed pokemon in current team
        holder.pokemonLayout.findViewById<Button>(R.id.replace_pokemon).setOnClickListener {
            if (list_pokemons.size == 1) {
                Toast.makeText(context, R.string.notRemoveInfo, Toast.LENGTH_SHORT).show()
            } else {
                list_pokemons.remove(pokemon)
            }
            this.notifyDataSetChanged()
        }
    }

    override fun getItemCount(): Int = list_pokemons.size

    fun getCurrentTeam(): ArrayList<Poke> {
        return list_pokemons
    }

    // set deult pokmon image
    fun setDefaultPokeImage(holder: ViewHolder, poke: Poke) {
        when (poke.species) {
            "bulbasaur" ->
                holder.pokemonLayout.findViewById<ImageView>(R.id.one_pokemon_image)
                    .setImageResource(R.drawable.bulbasaur)
            "charmander" ->
                holder.pokemonLayout.findViewById<ImageView>(R.id.one_pokemon_image)
                    .setImageResource(R.drawable.charmander)
            "squirtle" ->
                holder.pokemonLayout.findViewById<ImageView>(R.id.one_pokemon_image)
                    .setImageResource(R.drawable.squirtle)
        }
    }
}