package ca.project.android_pokemon.data

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Bitmap
import android.os.Bundle
import android.os.Handler
import android.util.Log
import android.widget.Toast
import androidx.activity.viewModels
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import com.google.gson.Gson
import com.google.gson.JsonObject
import com.google.gson.reflect.TypeToken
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
        Log.d("connection status : ----------------",   response)
    }
    conn.disconnect()
    return response
}
public suspend fun handleThreading(species: String, name:String,  pokeViewModel: PokeViewModel, context: Context ){
    var gson = Gson()
    val apiurl = "https://pokeapi.co/api/v2/pokemon/${species}"

    withContext(Dispatchers.IO) {
        var data = getHttpConncetion(apiurl)
        var jObj = gson.fromJson(data, JsonObject::class.java)
        var pokemonJson = parsePokemonData(jObj)
        val pokeclass = gson.fromJson<Poke>(pokemonJson, Poke::class.java)
        pokeclass.level = 5
        pokeclass.name = name
        pokeclass.currentHp = 0
        var spritesJson = pokemonJson["sprites"]
        var spriteclass = gson.fromJson<Sprites>(spritesJson, Sprites::class.java)
        spriteclass.spritesPokeId = pokeclass.pokemonNumber
        var moveJson = pokemonJson["moves"]
        var movesclass = mutableListOf<Move>()
        moveJson.asJsonArray.forEach { type ->
            var move = gson.fromJson<Move>(type, Move::class.java)
            move.movePokeId = pokeclass.pokemonNumber
            move.learn = false;
            movesclass.add(move)
            pokeViewModel.insertMove(move)
        }
        pokeViewModel.insertPoke(pokeclass)
        pokeViewModel.insertSprite(spriteclass)
        fetchMoves(pokeclass.pokemonNumber, pokeViewModel, context)
//        return to main thread
        withContext(Dispatchers.Main) {
            if (data == null) {
                Toast.makeText(context, "no connection", Toast.LENGTH_LONG)
                    .show()
            }else if (name != ""){
                Toast.makeText(context, "Hi!  $name", Toast.LENGTH_LONG)
                    .show()
            }else{

//                Toast.makeText(context, "Pokemon created", Toast.LENGTH_LONG)
//                    .show()
            }
        }
    }
}

suspend fun fetchMoves(id: Int, pokeViewModel: PokeViewModel, context: Context){
    var gson = Gson()
    val apiurl = "https://pokeapi.co/api/v2/move/${id}"

    withContext(Dispatchers.IO) {
        var data = getHttpConncetion(apiurl)
        var json = gson.fromJson(data, JsonObject::class.java)
        var jsonMove = parseMoveData(json)
        val movesBattleClass = gson.fromJson<MovesBattle>(jsonMove, MovesBattle::class.java)
        movesBattleClass.movesBattlePokeId = id
        pokeViewModel.insertMovesBattle(movesBattleClass)
    }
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
// get image of current team poke
private fun getCurrentTeamImage(arguments:Bundle, gson:Gson): HashMap<Int, Bitmap?>? {
    var pokemonImg = arguments?.getString("teamPokesImgs")
    if (pokemonImg != null) {
        var collectionPokesImgDictionaryTemporal = gson.fromJson<HashMap<Int, Bitmap?>>(
            pokemonImg,
            object : TypeToken<HashMap<Int, Bitmap?>>() {}.type
        )
        return collectionPokesImgDictionaryTemporal
    }
    return null
}

// get pokemon of current team
private fun getCurrentTeamPoke(arguments:Bundle, gson:Gson): ArrayList<Poke>? {
    // get pokmon in current team
    var listPokeInTeam = arguments?.getString("teamPokes")
    if (listPokeInTeam != null) {
        var listPokesInCurrentTeam = gson.fromJson<ArrayList<Poke>>(
            listPokeInTeam,
            object : TypeToken<ArrayList<Poke>>() {}.type
        )
        if (listPokesInCurrentTeam != null) {
           return listPokesInCurrentTeam
        }
    }
    return null
}