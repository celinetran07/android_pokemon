package ca.project.android_pokemon.data

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.activity.viewModels
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import com.google.gson.Gson
import com.google.gson.JsonObject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

//--------------------fetch from API-----------------------
private fun getHttpConncetion(apiurl: String) : String? {

    val url = URL(apiurl)
    val conn = url.openConnection() as HttpURLConnection
    conn.requestMethod = "GET"
    conn.connect()
    var response : String? = null
    if( conn.responseCode == HttpURLConnection.HTTP_OK){
        response = conn.inputStream.reader().readText()
        Log.d("connection status : ",   response)
    }
    conn.disconnect()
    return response
}
public suspend fun handleThreading(species: String, pokeViewModel: PokeViewModel, context: Context ){
    var gson = Gson()
    val apiurl = "https://pokeapi.co/api/v2/pokemon/${species}"

    withContext(Dispatchers.IO) {
        var data = getHttpConncetion(apiurl)
        var jObj = gson.fromJson(data, JsonObject::class.java)
        var pokemonJson = parsePokemonData(jObj)
        val pokeclass = gson.fromJson<Poke>(pokemonJson, Poke::class.java)
        pokeclass.level = 5
        pokeclass.name = ""
        var spritesJson = pokemonJson["sprites"]
        var spriteclass = gson.fromJson<Sprites>(spritesJson, Sprites::class.java)
        spriteclass.spritesPokeId = pokeclass.pokemonNumber
        Log.d("spriteJson---------------------", spriteclass.toString())
        var moveJson = pokemonJson["moves"]
        Log.d("moveJson---------------------", moveJson.isJsonArray.toString())
        var movesclass = mutableListOf<Move>()
        moveJson.asJsonArray.forEach { type ->
            var move = gson.fromJson<Move>(type, Move::class.java)
            move.movePokeId = pokeclass.pokemonNumber
            movesclass.add(move)
            pokeViewModel.insertMove(move)
        }
        pokeViewModel.insertPoke(pokeclass)
        pokeViewModel.insertSprite(spriteclass)
//        return to main thread
        withContext(Dispatchers.Main) {
            if (data == null) {
                Toast.makeText(context, "no connection", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }
}

public suspend fun fetchMoves(id: Int, pokeViewModel: PokeViewModel, context: Context){
    var gson = Gson()
    val apiurl = "https://pokeapi.co/api/v2/move/${id}"

    withContext(Dispatchers.IO) {
        var data = getHttpConncetion(apiurl)
        var json = gson.fromJson(data, JsonObject::class.java)
        var jsonMove = parseMoveData(json)
        val movesBattleClass = gson.fromJson<MovesBattle>(jsonMove, MovesBattle::class.java)
        movesBattleClass.movesBattlePokeId = id
        pokeViewModel.insertMovesBattle(movesBattleClass)

        Log.d("moves api---------", jsonMove.toString())
        Log.d("moves battle---------", movesBattleClass.damageClass)


        withContext(Dispatchers.Main) {
            if (data == null) {
                Toast.makeText(context, "no connection", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }
    //        return to main thread

}


//     suspend fun checkDB(name: String): Boolean{
//        var isCheck = false
//        lifecycleScope.launch {
//            pokeViewModel.findBySpecies("charmander").observe(this@MainActivity){
//                poke-> Log.d("findBySpecies---------",poke.name+", "+poke.types.toString())
//            }
//            pokeViewModel.allPoke.observe(this@MainActivity) { pokes ->
//                // Update the cached copy of the words in the adapter.
//                pokes.forEach { poke ->
//                    if (poke.species == name) {
//                        isCheck = true
//                        Log.d("isCheck cheDB--------------",name+":"+ isCheck.toString())
//                        Log.d("poke------------------------", poke.types.toString())
//
//                    }
//                }
//            }
//        }
//         withContext(Dispatchers.Main) {
//             if(isCheck == false){
//                 Toast.makeText(this@MainActivity, "Pokemon does not exist", Toast.LENGTH_SHORT).show()
//             }
//         }
//        return isCheck
//    }
