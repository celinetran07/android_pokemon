package ca.project.android_pokemon.data

import androidx.annotation.WorkerThread
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import kotlinx.coroutines.flow.Flow

/**
 * room Repository
 * @author:Shirley Maa
 */

class PokeRepository(private val pokeDao: PokeDao)  {
    val allPoke : Flow<List<Poke>> = pokeDao.getAllPoke()
    val allSprites : Flow<List<Sprites>> = pokeDao.getAllSprites()
    val allMove : Flow<List<Move>> = pokeDao.getAllMoves()
    val allPokeAndSprites: Flow<List<PokeAndSprites>> = pokeDao.getPokeAndSprites()
    val allPokeWithMoves : Flow<List<PokeWithMoves>> = pokeDao.getPokeWithMoves()
    val allMovesBattles: Flow<List<MovesBattle>> = pokeDao.getMovesBattle()

    @Suppress("redundantSuspendModifier")
    @WorkerThread
    suspend fun insertPoke(poke: Poke){
        pokeDao.insertPoke(poke)
    }
    @Suppress("redundantSuspendModifier")
    @WorkerThread
    suspend fun insertSprite(sprites: Sprites){
        pokeDao.insertSprite(sprites)
    }
    @Suppress("redundantSuspendModifier")
    @WorkerThread
    suspend fun insertMove(move: Move){
        pokeDao.insertMove(move)
    }

    @Suppress("redundantSuspendModifier")
    @WorkerThread
    suspend fun  insertMovesBattle(movesBattle: MovesBattle){
        pokeDao.insertMovesBattle(movesBattle)
    }

    //retrieve Item from the respository
    @Suppress("redundantSuspendModifier")
    @WorkerThread
    fun findByID(id: Int): LiveData<Poke> {
        return pokeDao.findByID(id)?.asLiveData()!!
    }
    //retrieve Item from the respository
    @Suppress("redundantSuspendModifier")
    @WorkerThread
    fun findBySpecies(specie: String):LiveData<Poke>{
        return pokeDao.findBySpecies(specie).asLiveData()
    }
    @Suppress("redundantSuspendModifier")
    @WorkerThread
    fun findByName(name: String):LiveData<Poke>{
        return pokeDao.findByName(name).asLiveData()
    }
    @Suppress("redundantSuspendModifier")
    @WorkerThread
    fun getMovesById(id:Int): LiveData<List<Move>> {
        return pokeDao.getMovesById(id).asLiveData()
    }
    @Suppress("redundantSuspendModifier")
    @WorkerThread
    fun getMovesBaseOnLevelById(id:Int, level:Int): LiveData<List<Move>> {
        return pokeDao.getMovesBaseOnLevelById(id, level).asLiveData()
    }

    @Suppress("redundantSuspendModifier")
    @WorkerThread
    fun getSpritesById(id:Int): LiveData<Sprites> {
        return pokeDao.getSpritesById(id).asLiveData()
    }
    @Suppress("redundantSuspendModifier")
    @WorkerThread
    fun findMovesBattleByID(id: Int): LiveData<MovesBattle> {
        return pokeDao.findMovesBattleByID(id)?.asLiveData()!!
    }
    @Suppress("redundantSuspendModifier")
    @WorkerThread
    fun findMovesBattleByName(name: String): LiveData<MovesBattle> {
        return pokeDao.findMovesBattleByName(name)?.asLiveData()!!
    }

    @Suppress("redundantSuspendModifier")
    @WorkerThread
    suspend fun updateLevel(level: Int, name:String){
        pokeDao.updateLevel(level, name)
    }
    @Suppress("redundantSuspendModifier")
    @WorkerThread
    suspend fun updateLevelByID(level: Int,  id:Int){
        pokeDao.updateLevelByID(level, id)
    }
    @Suppress("redundantSuspendModifier")
    @WorkerThread
    suspend fun updateName( name:String,  species:String){
        pokeDao.updateName(name, species)
    }
    @Suppress("redundantSuspendModifier")
    @WorkerThread
    suspend fun updateHP(hp:Int, name:String){
        pokeDao.updateHP(hp, name)
    }
    @Suppress("redundantSuspendModifier")
    @WorkerThread
    suspend fun updateStatistic(experience: Int, defense:Int, specialAttack:Int, specialDefense:Int,
                                speed:Int, attack:Int, hp:Int, newname:String){
        pokeDao.updateStatistic(experience,defense,specialAttack,specialDefense,speed,attack,hp,newname)
    }

    @Suppress("redundantSuspendModifier")
    @WorkerThread
    suspend fun updateMoveLearnByID(learn:Boolean,move:String){
        pokeDao.updateMoveLearnByID(learn, move)
    }
}   
