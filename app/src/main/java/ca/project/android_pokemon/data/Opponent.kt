package ca.project.android_pokemon.data

import android.content.Context
import android.widget.Toast
import ca.project.android_pokemon.IntroSequence
import com.google.gson.Gson
import com.google.gson.JsonObject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * create new pokemon
 * @author: Shirley Maa
 */
class Opponent(){
    var poke : Poke? = null
    var moves : MutableList<Move> = mutableListOf()
    var movesBattle: MovesBattle? = null
    var sprites: Sprites? = null

  public fun saveToDatabase(pokeViewModel: PokeViewModel, name:String){
      poke?.name  =name
      poke?.let { pokeViewModel.insertPoke(it) }
      sprites?.let { pokeViewModel.insertSprite(it) }
      movesBattle?.let { pokeViewModel.insertMovesBattle(it) }
      for (move in moves){
          pokeViewModel.insertMove(move)
      }
    }

    /**
     * fetch data from api and save it to Poke class, Move class, MovesBattle class and
     * Sprites class
     */

    public suspend fun fetchOpponent(species: String){
        var gson = Gson()
        val apiurl = "https://pokeapi.co/api/v2/pokemon/${species}"

        withContext(Dispatchers.IO) {
            var data = getHttpConncetion(apiurl)
            var jObj = gson.fromJson(data, JsonObject::class.java)
            var pokemonJson = parsePokemonData(jObj)
            val poke = gson.fromJson<Poke>(pokemonJson, Poke::class.java)
            poke.level = 5
            poke.name = "opponent"
            poke.currentHp = 0
            var spritesJson = pokemonJson["sprites"]
            var sprites = gson.fromJson<Sprites>(spritesJson, Sprites::class.java)
            sprites.spritesPokeId = poke.pokemonNumber
            var moveJson = pokemonJson["moves"]
//            moves= mutableListOf<Move>()
            moveJson.asJsonArray.forEach { type ->
                var move = gson.fromJson<Move>(type, Move::class.java)
                move.movePokeId = poke.pokemonNumber
                move.learn = false;
                moves.add(move)
                println("-----------------opponenet-----------------${poke?.species}")
            }
            fetchMoves(poke.pokemonNumber)
        }
    }

    /**
     * fetch moves and save to MoveBattle class
     * help method
     */
    suspend fun fetchMoves(id: Int){
        var gson = Gson()
        val apiurl = "https://pokeapi.co/api/v2/move/${id}"

        withContext(Dispatchers.IO) {
            var data = getHttpConncetion(apiurl)
            var json = gson.fromJson(data, JsonObject::class.java)
            var jsonMove = parseMoveData(json)
            val movesBattle = gson.fromJson<MovesBattle>(jsonMove, MovesBattle::class.java)
            movesBattle.movesBattlePokeId = id

        }
    }
}