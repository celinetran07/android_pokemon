package ca.project.android_pokemon

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import ca.project.android_pokemon.data.addMove
import org.json.JSONObject
import java.util.ArrayList



class BattleFragment : Fragment() {
    private val statusFragment = BattleStatusFragment()
    private val fightFragment = FightFragment()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //add BattleStatusFragment in current fragment's FragmentLayout
        val ft = childFragmentManager.beginTransaction()
        ft.replace(R.id.stateFly, statusFragment)//
        ft.commit()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        return inflater.inflate(R.layout.fragment_battle, container, false)

    }

    @SuppressLint("SuspiciousIndentation")
    public fun openDialog(moveObj: JSONObject) {
        val move = moveObj.get("move") as String
        val builder = AlertDialog.Builder(activity)
        builder.setTitle(getString(R.string.newMove) + move)
        //prompt player with name of move and ask if they want to learn it
        builder.setMessage(getString(R.string.newMoveMsg))
        //if he player accepts
        builder.setPositiveButton(getString(R.string.yes)) { dialog, _ ->
            //get total moves in current list
            val totalMoves = IntroSequence().newPokemon.moves.size
            // if total moves is less than 4 moves, simply add the move to the pokemon’s list of moves.
            if (totalMoves < 4) {
                IntroSequence().readFile(move, "move")
                val jsonObject = IntroSequence().outputJsonMoves as JSONObject
                IntroSequence().newPokemon.moves.add(addMove(jsonObject))
                Toast.makeText(this.context, R.string.moveAddedMgs, Toast.LENGTH_SHORT).show()
                dialog.cancel()
            }
            //else, prompt player to choose one of the pokemon’s existing moves to replace with.
            else {
                test(move)
            }
            dialog.cancel()
        }
        //If the player refuses to learn the move, nothing happens.
        builder.setNegativeButton(getString(R.string.no)) { dialog, _ -> dialog.cancel() }
        val alert = builder.create()
        alert.show()
    }

    private fun test(move: String) {
        val pokemon = IntroSequence().newPokemon
        val arrLOptions: ArrayList<String> = ArrayList()
        //get existing list of moves print it
        for (i in 0 until pokemon.moves.size) {
            arrLOptions.add(pokemon.moves[i].Name)
        }
        val alertDialog = AlertDialog.Builder(activity)
        alertDialog.setTitle("${getString(R.string.changeMoveMsg)} $move")
        alertDialog.setSingleChoiceItems(arrLOptions.toTypedArray(), 0) { dialog, i ->
            IntroSequence().readFile(move, "move")
            val jsonObject = IntroSequence().outputJsonMoves as JSONObject
            pokemon.moves.add(addMove(jsonObject))
            pokemon.moves.removeAt(i)
            Toast.makeText(
                this.context,
                "${arrLOptions[i]}${getString(R.string.replaceMoveMsg)} $move",
                Toast.LENGTH_SHORT
            ).show()
            dialog.dismiss()
        }
        val customAlertDialog = alertDialog.create()
        customAlertDialog.show()
    }

}