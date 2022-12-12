package ca.project.android_pokemon

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.Poke

class PkmnAdapter(
    val list_pokemons: ArrayList<Poke>,
    var currentPokeImage: HashMap<Int, Bitmap?>
) : RecyclerView.Adapter<PkmnAdapter.ViewHolder>() {
    private lateinit var context: Context
    private var activePoke: Poke? = null
    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val pokeCenter: ConstraintLayout = v.findViewById<ConstraintLayout>(R.id.poke_center)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        context = parent.context
        val v =
            LayoutInflater.from(parent.context).inflate(R.layout.poke_center_items, parent, false)
        return ViewHolder(v)
    }

    override fun getItemCount(): Int = list_pokemons.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val pokemon = list_pokemons[position]
        val infoPokmon = "Name: ${pokemon.name} \n" +
                "Species: ${pokemon.species} \n" +
                "Attack: ${pokemon.baseStateAttack} Defense: ${pokemon.baseStatDefense} \n" +
                "Current HP: ${pokemon.currentHp}"
        holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view).text = infoPokmon
        holder.pokeCenter.findViewById<ImageView>(R.id.pokecenterimage)
            .setImageBitmap(currentPokeImage[pokemon.pokemonNumber])

        // get resource color
        var theme = holder.pokeCenter.resources.newTheme()
        var color = holder.pokeCenter.resources.getColor(R.color.poke_center_selected, theme)

        var flag = 0
        if(pokemon.currentHp == 0){
            holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view)
                .setBackgroundColor(Color.GRAY)
            holder.pokeCenter.setOnClickListener{
                Toast.makeText(context, R.string.activePokeImpossible, Toast.LENGTH_SHORT).show()
                holder.pokeCenter.isClickable = false
            }
        }
        if(holder.pokeCenter.isSelected){
            holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view)
                .setBackgroundColor(color)
            activePoke = pokemon
        }else{
            holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view)
                .setBackgroundColor(Color.WHITE)
            activePoke = null
        }
//        else{
//            holder.pokeCenter.setOnClickListener{
//                if(flag == 0){
//                    holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view)
//                        .setBackgroundColor(color)
//                    activePoke = pokemon
//                    flag = 1
//                }else{
//                    holder.pokeCenter.findViewById<TextView>(R.id.pokemon_center_text_view)
//                        .setBackgroundColor(Color.WHITE)
//                    activePoke = null
//                    flag = 0
//                }
//            }
//        }
    }

    // get active pokemon
    fun getActivePoke(): Poke? {
        if(activePoke != null){
            return activePoke
        }else{
            return list_pokemons[0]
        }
    }

}
