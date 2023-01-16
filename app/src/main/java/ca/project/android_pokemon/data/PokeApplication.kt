package ca.project.android_pokemon.data

import android.app.Application
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

/**
 * room database appplication
 * @author: Shirley Maa
 */
class PokeApplication : Application() {

   val applicationScope = CoroutineScope(SupervisorJob())

    // Using by lazy so the database and the repository are only created when they're needed
    // rather than when the application starts
    val database by lazy { PokeRoomDatabase.getDatabase(this, applicationScope) }
    val repository by lazy { PokeRepository(database.pokeDao()) }
}