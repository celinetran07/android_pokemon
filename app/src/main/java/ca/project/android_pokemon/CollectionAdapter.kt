package ca.project.android_pokemon

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.BitmapDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.drawToBitmap
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.*


/**
 * @author : Wanting Huang
 */
class CollectionAdapter(
    var collectionPokes: ArrayList<Poke>,
    var current_pokemons: ArrayList<Poke?>,
    var listCurrentPokemonImg: HashMap<Int, Bitmap?>,
    private var tempPoke: ArrayList<Poke?> = ArrayList<Poke?>(current_pokemons)
) : RecyclerView.Adapter<CollectionAdapter.ViewHolder>() {
    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val pokeCenter = v.findViewById<ConstraintLayout>(R.id.poke_center)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v =
            LayoutInflater.from(parent.context).inflate(R.layout.poke_center_items, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val pokemon = collectionPokes[position]

        val infoPokmon = "Name: ${pokemon.name} \n" +
                "Level: ${pokemon.level}" +
                "Species: ${pokemon.species} \n" +
                "Attack: ${pokemon.baseStateAttack}\n" +
                "Defense: ${pokemon.baseStatDefense} \n" +
                "Max HP: ${pokemon.baseStateMaxHp}"

        holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).text = infoPokmon
        holder.pokeCenter.findViewById<ImageView>(R.id.pokecenterimage)
            .setImageBitmap(listCurrentPokemonImg[pokemon.pokemonNumber])

        // get resource color
        var theme = holder.pokeCenter.resources.newTheme()
        var color = holder.pokeCenter.resources.getColor(R.color.poke_center_selected, theme)


        var flag = 0

        if (tempPoke.contains(pokemon)) {
            holder.pokeCenter.isClickable = false
            setPokeCardColor(holder, Color.WHITE, Color.GRAY)

        } else {
            holder.pokeCenter.setOnClickListener {
                println("hello ?????????????? ")
                if (flag == 0) {
                    // check the number of pokemon inside current team
                    if (current_pokemons.size < 6) {
                        setPokeCardColor(holder, Color.WHITE, color)
                        current_pokemons.add(pokemon)
                    } else {
                        Toast.makeText(
                            holder.pokeCenter.context,
                            R.string.limitaionPokeNumber,
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    flag = 1
                } else {
                    setPokeCardColor(holder, Color.GRAY, Color.WHITE)
                    current_pokemons.remove(pokemon)
                    flag = 0
                }
            }
        }
    }

    override fun getItemCount(): Int = collectionPokes.size

    // set pokemon card color
    private fun setPokeCardColor(holder: ViewHolder, textColor: Int, bgdColor: Int) {
        holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view)
            .setBackgroundColor(bgdColor)
        holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view)
            .setTextColor(textColor)
    }

    // return pokemons that user selected to current team
    fun addPoke(): ArrayList<Poke?> {
        return current_pokemons
    }

    // get pokemon images for current poke
    fun pokeImage(): HashMap<Int, Bitmap?> {
        var bitMapHashMap = HashMap<Int, Bitmap?>()
        for (poke in current_pokemons) {
            if (poke != null) {
                bitMapHashMap[poke.pokemonNumber] = listCurrentPokemonImg[poke.pokemonNumber]
            }
        }
        return bitMapHashMap
    }
}

