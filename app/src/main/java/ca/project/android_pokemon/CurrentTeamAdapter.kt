package ca.project.android_pokemon

import android.graphics.Bitmap
import android.graphics.Color
import android.media.Image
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
import ca.project.android_pokemon.data.Pokemon


class CurrentTeamAdapter(
    val list_pokemons: ArrayList<Poke>,
    var collectionPokesImgDictionary: HashMap<Int, Bitmap?>
) : RecyclerView.Adapter<CurrentTeamAdapter.ViewHolder>() {
    companion object {
        private var pokemonOrder: ArrayList<Int> = arrayListOf()
    }

    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val onePokemon = v.findViewById<ConstraintLayout>(R.id.one_pokemon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.pokemon_items, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        var pokemon = list_pokemons[position]
        val infoPokmon = "Name: ${pokemon.name} \n" +
                "Species: ${pokemon.species}    Level: ${pokemon.level}\n" +
                "Attack: ${pokemon.baseStateAttack} Defense: ${pokemon.baseStatDefense} \n" +
                "Current HP: pokemon.curent not workong yet   Max HP: ${pokemon.baseStateMaxHp}"
        holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view).text = infoPokmon
        holder.onePokemon.findViewById<ImageView>(R.id.one_pokemon_image)
            .setImageBitmap(collectionPokesImgDictionary[pokemon.pokemonNumber])
        holder.onePokemon.findViewById<Button>(R.id.replace_pokemon).setOnClickListener {
            if (list_pokemons.size == 1) {
                Toast.makeText(holder.onePokemon.context, R.string.notRemoveInfo, Toast.LENGTH_SHORT).show()
            } else {
                println(position)
                list_pokemons.removeAt(position)
            }
            this.notifyItemRemoved(position)
        }

        var theme = holder.onePokemon.resources.newTheme()
        var color = holder.onePokemon.resources.getColor(R.color.poke_center_selected, theme)

        var flag = 0
        holder.onePokemon.setOnClickListener {
            if (flag % 2 == 0) {
                holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view)
                    .setBackgroundColor(color)
                holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view)
                    .setTextColor(Color.WHITE)
                flag++
                pokemonOrder.add(holder.adapterPosition)
                println(holder.adapterPosition.toString() + " -----layout-------->" + holder.layoutPosition)
                println(" -----old-------->" + holder.oldPosition)

            } else {
                flag++
                pokemonOrder.remove(holder.adapterPosition)
                holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view)
                    .setBackgroundColor(Color.WHITE)
                holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view)
                    .setTextColor(Color.GRAY)
            }

            if (pokemonOrder.size == 2) {
                var tmp = list_pokemons[pokemonOrder[0]]
                list_pokemons[pokemonOrder[0]] = list_pokemons[pokemonOrder[1]]
                list_pokemons[pokemonOrder[1]] = tmp
                this.notifyDataSetChanged()
                pokemonOrder.clear()
                holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view)
                    .setBackgroundColor(Color.WHITE)
                holder.onePokemon.findViewById<TextView>(R.id.one_pokemon_text_view)
                    .setTextColor(Color.GRAY)
            }
        }
    }

    override fun getItemCount(): Int = list_pokemons.size
    fun getCurrentTeam(): ArrayList<Poke> {
        return list_pokemons
    }

    fun orderPokemon(): ArrayList<Int> {
//        if(pokemonOrder.size >2){
//           pokemonOrder.subList(0, pokemonOrder.size-2).clear()
//        }
        return pokemonOrder
    }
}