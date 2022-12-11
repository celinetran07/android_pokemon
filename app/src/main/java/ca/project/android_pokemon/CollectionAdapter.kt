package ca.project.android_pokemon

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


class CollectionAdapter(
    var collectionPokes: ArrayList<Poke>,
    var current_pokemons: ArrayList<Poke?>,
    var listCurrentPokemonImg: HashMap<Int, Bitmap?>

) : RecyclerView.Adapter<CollectionAdapter.ViewHolder>() {
    companion object {
        private var pokemons = ArrayList<Pokemon>()
    }


    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val pokeCenter = v.findViewById<ConstraintLayout>(R.id.poke_center)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        println(collectionPokes)
        val v =
            LayoutInflater.from(parent.context).inflate(R.layout.poke_center_items, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val pokemon = collectionPokes[position]

        val infoPokmon = "Name: ${pokemon.name} \n" +
                "Species: ${pokemon.species} \n" +
                "Attack: ${pokemon.baseStateAttack} Defense: ${pokemon.baseStatDefense} \n" +
                "Current HP: ${pokemon.baseStateMaxHp}    Max HP: ${pokemon.baseStateMaxHp}"
        holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).text = infoPokmon
        holder.pokeCenter.findViewById<ImageView>(R.id.pokecenterimage).setImageBitmap(listCurrentPokemonImg[pokemon.pokemonNumber])
//        pokemon.pokemonNumber
//        holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).background = BitmapDrawable(listCurrentPokemonImg[position])

        var theme = holder.pokeCenter.resources.newTheme()
        var color = holder.pokeCenter.resources.getColor(R.color.poke_center_selected, theme)

        var temp_team = current_pokemons
//        for (poke in temp_team){
//            poke.currentHP = poke.maxHP
//        }
        var flag = 0
        if (temp_team.contains(pokemon)) {
//            holder.pokeCenter.visibility = View.GONE
            holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view)
                .setBackgroundColor(Color.GRAY)
            holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view)
                .setTextColor(Color.BLACK)
        } else {
            holder.pokeCenter.setOnClickListener {
                if (flag == 0) {
                    // check the number of pokemon inside current team
                    if (current_pokemons.size < 6){
                        holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view)
                            .setBackgroundColor(color)
                        holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view)
                            .setTextColor(Color.WHITE)
                        current_pokemons.add(pokemon)
                    }else{
                        Toast.makeText(holder.pokeCenter.context, R.string.limitaionPokeNumber, Toast.LENGTH_SHORT).show()
                    }
                    flag = 1
                } else {
                    holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view)
                        .setBackgroundColor(Color.WHITE)
                    holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view)
                        .setTextColor(Color.BLACK)
                    current_pokemons.remove(pokemon)
                    flag = 0
                }
            }
        }
    }

    override fun getItemCount(): Int = collectionPokes.size

    fun addPoke(): ArrayList<Poke?> {
        return current_pokemons
    }
    fun pokeImage(): HashMap<Int, Bitmap?>{
        var bitMapHashMap = HashMap<Int, Bitmap?>()
        for ( poke in current_pokemons){
            if (poke != null) {
                bitMapHashMap[poke.pokemonNumber] = listCurrentPokemonImg[poke.pokemonNumber]
            }
        }
        return bitMapHashMap
    }
}

