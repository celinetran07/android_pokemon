package ca.project.android_pokemon.data

import androidx.lifecycle.*
import kotlinx.coroutines.launch

/**
 * room database ViewModel
 * @author: Shirley Maa
 */

class PokeViewModel( private val repository : PokeRepository): ViewModel() {
    val allPoke: LiveData<List<Poke>> = repository.allPoke.asLiveData()
    val allSprites: LiveData<List<Sprites>> = repository.allSprites.asLiveData()
    val allMove: LiveData<List<Move>> = repository.allMove.asLiveData()
    val allPokeAndSprites: LiveData<List<PokeAndSprites>> = repository.allPokeAndSprites.asLiveData()
    val allPokeWithMoves: LiveData<List<PokeWithMoves>> = repository.allPokeWithMoves.asLiveData()


    fun insertPoke(poke: Poke) = viewModelScope.launch {
        repository.insertPoke(poke)
    }

    fun insertMove(move: Move) = viewModelScope.launch {
        repository.insertMove(move)
    }

    fun insertSprite(sprites: Sprites) = viewModelScope.launch {
        repository.insertSprite(sprites)
    }
    fun insertMovesBattle(movesBattle: MovesBattle) = viewModelScope.launch {
        repository.insertMovesBattle(movesBattle)
    }
    fun getMovesById(id:Int): LiveData<List<Move>> {
        return repository.getMovesById(id)
    }
    fun getMovesBaseOnLevelById(id:Int, level:Int): LiveData<List<Move>> {
        return repository.getMovesBaseOnLevelById(id, level)
    }
    fun getSpritesById(id:Int): LiveData<Sprites> {
        return repository.getSpritesById(id)
    }
    fun findByID(id: Int): LiveData<Poke> {
        return repository.findByID(id)
    }

    fun findBySpecies(specie:String):LiveData<Poke> {
        return repository.findBySpecies(specie)
    }
    fun findByName(name:String):LiveData<Poke> {
        return repository.findByName(name)
    }
    fun findMovesBattleByID(id: Int): LiveData<MovesBattle> {
        return repository.findMovesBattleByID(id)
    }
    fun findMovesBattleByName(name: String): LiveData<MovesBattle> {
        return repository.findMovesBattleByName(name)
    }
    fun updateLevel(level: Int, name:String) = viewModelScope.launch {
        repository.updateLevel(level, name)
    }
    fun updateLevelID(level: Int, id:Int) = viewModelScope.launch {
        repository.updateLevelByID(level, id)
    }

    fun updateName( name:String,  species:String) = viewModelScope.launch {
        repository.updateName(name, species)
    }
    fun updateHp(HP: Int, name:String ) = viewModelScope.launch {
        repository.updateHP(HP, name)
    }
    fun updateStatistic(experience: Int, defense:Int, specialAttack:Int, specialDefense:Int,
                        speed:Int, attack:Int, hp:Int, newname:String) =viewModelScope.launch {
         repository.updateStatistic(experience,defense,specialAttack,specialDefense,speed,attack,hp,newname)
    }
    fun updateMoveLearnByID(learn:Boolean, move:String) = viewModelScope.launch {
        repository.updateMoveLearnByID(learn,move)
    }


}

class PokeViewModelFactory(private val repository: PokeRepository) :
    ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PokeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PokeViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}