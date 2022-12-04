package ca.project.android_pokemon.data

import android.util.Log
import com.google.gson.Gson
import com.google.gson.JsonObject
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
public fun handleThreading(species: String){
    var gson = Gson()
//        lifecycleScope.launch(Dispatchers.IO) {
    var data = getHttpConncetion(species)
    var jObj = gson.fromJson(data, JsonObject::class.java)
    var pokemonJson = parsePokemonData(jObj)
    val pokeclass = gson.fromJson<Poke>(pokemonJson, Poke::class.java)
    Log.d("pocketfuls---------------------", pokeclass.toString())
    Log.d("moves-----------------------", pokeclass.moves.toString())
//
////        return to main thread
//            withContext(Dispatchers.Main) {
//                if (data == null) {
//                    Toast.makeText(this, "no connection",
//                        Toast.LENGTH_SHORT).show()
//                }
//            }
//        }
}