package ca.project.android_pokemon

import android.graphics.Bitmap
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.ScrollView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.Poke
import ca.project.android_pokemon.data.Pokemon


class PokeCenterAdapter(
    val list_pokemons: ArrayList<Poke>,
    var currentPokeImage: HashMap<Int, Bitmap?>
) : RecyclerView.Adapter<PokeCenterAdapter.ViewHolder>() {
    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val pokeCenter: ConstraintLayout = v.findViewById<ConstraintLayout>(R.id.poke_center)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v =
            LayoutInflater.from(parent.context).inflate(R.layout.poke_center_items, parent, false)
        return ViewHolder(v)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val pokemon = list_pokemons[position]
        val infoPokmon = "Name: ${pokemon.name} \n" +
                "Species: ${pokemon.species} \n" +
                "Attack: ${pokemon.baseStateAttack} Defense: ${pokemon.baseStatDefense} \n" +
                "Current HP: ${pokemon.currentHp}"
        holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).text = infoPokmon
        holder.pokeCenter.findViewById<ImageView>(R.id.pokecenterimage)
            .setImageBitmap(currentPokeImage[pokemon.pokemonNumber])

    }

    override fun getItemCount(): Int = list_pokemons.size
}
