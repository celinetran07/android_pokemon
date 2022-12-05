package ca.project.android_pokemon.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PokeDao {
    @Query("SELECT * FROM poke_table ORDER BY pokemonNumber ASC")
    fun getAllPoke() : Flow<List<Poke>>

    @Query("SELECT * FROM sprites_table ORDER BY spritesPokeId ASC")
    fun getAllSprites() : Flow<List<Sprites>>

    //join
    @Transaction
    @Query("SELECT * FROM poke_table")
    fun getPokeAndSprites(): Flow<List<PokeAndSprites>>

    @Query("SELECT * FROM move_table ORDER BY movePokeId ASC")
    fun getAllMoves(): Flow<List<Move>>

    @Transaction
    @Query("SELECT * FROM poke_table")
    fun getPokeWithMoves(): Flow<List<PokeWithMoves>>


    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertPoke(poke: Poke)
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertMove(move: Move)
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertSprite(sprites: Sprites)


    @Query("SELECT * FROM poke_table WHERE pokemonNumber = :id")
    fun findByID(id:Int): Flow<Poke>?



    @Query("SELECT * FROM poke_table WHERE species = :specie")
    fun findBySpecies(specie:String): Flow<Poke>

    @Query("DELETE FROM poke_table")
    suspend fun deleteAll()


//    update level, name, experience
    @Query("UPDATE poke_table SET level=:level, name=:name WHERE species = :specie")
    suspend fun updateNewInfo(level: Int, name:String, specie:String)

    //   update level, name, experience
    @Query("UPDATE poke_table SET baseStateMaxHp =:hp WHERE name = :newname " )
    suspend fun updateHP(hp: Int, newname:String)

    @Query("UPDATE poke_table SET baseExperienceReward=:experience, baseStatDefense=:defense, " +
            "baseStatSpecialAttack=:specialAttack, baseStatSpecialDefense=:specialDefense, " +
            "baseStatSpeed=:speed, baseStateAttack=:attack, baseStateMaxHp=:hp " +
            "WHERE name=:newname ")
    suspend fun updateStatistic(experience: Int, defense:Int, specialAttack:Int, specialDefense:Int,
                                speed:Int, attack:Int, hp:Int, newname:String)
}