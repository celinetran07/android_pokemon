package ca.project.android_pokemon.data

import android.util.Log
import android.widget.Toast
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import com.google.gson.Gson
import com.google.gson.JsonObject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

//--------------------fetch from API-----------------------
private fun getHttpConncetion(species: String) : String? {

    val url = URL("https://pokeapi.co/api/v2/pokemon/${species}")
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
public suspend fun handleThreading(species: String, pokeViewModel: PokeViewModel ){
//    var gson = Gson()
////        lifecycleScope.launch(Dispatchers.IO) {
//    var data = getHttpConncetion(species)
//    var jObj = gson.fromJson(data, JsonObject::class.java)
//    var pokemonJson = parsePokemonData(jObj)
//    val pokeclass = gson.fromJson<Poke>(pokemonJson, Poke::class.java)
//    Log.d("pocketfuls---------------------", pokeclass.toString())
//    Log.d("moves-----------------------", pokeclass.moves.toString())

//    new version-----------------------------------------------------
    var gson = Gson()
//    lifecycleScope.launch(Dispatchers.IO) {
//    val pokeViewModel: PokeViewModel by viewModels {
//    PokemonViewModelFactory(( application as PokeApplication).repository)
//    }
    withContext(Dispatchers.IO) {
        var data = getHttpConncetion(species)
        var jObj = gson.fromJson(data, JsonObject::class.java)
        var pokemonJson = parsePokemonData(jObj)
        val pokeclass = gson.fromJson<Poke>(pokemonJson, Poke::class.java)
//        pokemons = pokeclass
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
//        withContext(Dispatchers.Main) {
//            if (pokemons == null) {
//                Toast.makeText(context, "no connection", Toast.LENGTH_SHORT)
//                    .show()
//            }
//        }
    }
}