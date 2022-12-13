package ca.project.android_pokemon.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

/**
 * Query to access database
 * @author: Shirley Maa
 */

@Dao
interface PokeDao {
    @Query("SELECT * FROM poke_table ORDER BY pokemonNumber ASC")
    fun getAllPoke() : Flow<List<Poke>>

    @Query("SELECT * FROM sprites_table ORDER BY spritesPokeId ASC")
    fun getAllSprites() : Flow<List<Sprites>>

    @Query("SELECT * FROM move_table ORDER BY movePokeId ASC")
    fun getAllMoves(): Flow<List<Move>>

    @Query("SELECT * FROM moves_battle_table ORDER BY movesBattlePokeId ASC")
    fun getMovesBattle(): Flow<List<MovesBattle>>

    @Query("SELECT * FROM move_table WHERE movePokeId=:id")
    fun getMovesById(id:Int): Flow<List<Move>>

    @Query("SELECT * FROM move_table WHERE movePokeId=:id AND level_learned_at<:level")
    fun getMovesBaseOnLevelById(id:Int, level: Int): Flow<List<Move>>

    @Query("SELECT * FROM sprites_table WHERE spritesPokeId=:id")
    fun getSpritesById(id:Int) : Flow<Sprites>

    //join
    @Transaction
    @Query("SELECT * FROM poke_table")
    fun getPokeAndSprites(): Flow<List<PokeAndSprites>>

    @Transaction
    @Query("SELECT * FROM poke_table")
    fun getPokeWithMoves(): Flow<List<PokeWithMoves>>

    @Transaction
    @Query("SELECT * FROM moves_battle_table")
    fun getPokeAndMovesBattle(): Flow<List<MovesBattle>>


    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertPoke(poke: Poke)
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertMove(move: Move)
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertSprite(sprites: Sprites)
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertMovesBattle(movesBattle: MovesBattle)


    @Query("SELECT * FROM poke_table WHERE pokemonNumber = :id")
    fun findByID(id:Int): Flow<Poke>?

    @Query("SELECT * FROM poke_table WHERE species = :specie")
    fun findBySpecies(specie:String): Flow<Poke>

    @Query("SELECT * FROM poke_table WHERE name = :name")
    fun findByName(name:String): Flow<Poke>

    @Query("SELECT * FROM moves_battle_table WHERE movesBattlePokeId = :id")
    fun findMovesBattleByID(id: Int): Flow<MovesBattle>?

    @Query("SELECT * FROM moves_battle_table WHERE name = :name")
    fun findMovesBattleByName(name:String): Flow<MovesBattle>?


    @Query("DELETE FROM poke_table")
    suspend fun deleteAll()


//    update level
    @Query("UPDATE poke_table SET level=:level WHERE pokemonNumber=:id")
    suspend fun updateLevelByID(level: Int, id:Int)

    @Query("UPDATE poke_table SET level=:level WHERE name=:name")
    suspend fun updateLevel(level: Int, name:String)

    @Query("UPDATE poke_table SET name=:name WHERE species=:species")
    suspend fun updateName(name: String, species:String)


    @Query("UPDATE move_table SET learn=:learn WHERE move=:move")
    suspend fun updateMoveLearnByID(learn:Boolean, move:String)


    //   update current hp by name
    @Query("UPDATE poke_table SET currentHp =:hp WHERE name=:newname " )
    suspend fun updateHP(hp: Int, newname:String)

    @Query("UPDATE poke_table SET baseExperienceReward=:experience, baseStatDefense=:defense, " +
            "baseStatSpecialAttack=:specialAttack, baseStatSpecialDefense=:specialDefense, " +
            "baseStatSpeed=:speed, baseStateAttack=:attack, currentHp=:hp " +
            "WHERE name=:newname ")
    suspend fun updateStatistic(experience: Int, defense:Int, specialAttack:Int, specialDefense:Int,
                                speed:Int, attack:Int, hp:Int, newname:String)
}