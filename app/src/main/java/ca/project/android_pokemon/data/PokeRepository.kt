package ca.project.android_pokemon.data

import androidx.annotation.WorkerThread
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import kotlinx.coroutines.flow.Flow

class PokeRepository(private val pokeDao: PokeDao)  {
    val allPoke : Flow<List<Poke>> = pokeDao.getAllPoke()
    val allSprites : Flow<List<Sprites>> = pokeDao.getAllSprites()
    val allMove : Flow<List<Move>> = pokeDao.getAllMoves()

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
    suspend fun updateNewInfo(level: Int, name:String, species:String){
        pokeDao.updateNewInfo(level, name,  species)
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
}   
