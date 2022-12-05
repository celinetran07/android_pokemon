package ca.project.android_pokemon

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.os.PersistableBundle
import android.provider.Settings.Global
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.viewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import ca.project.android_pokemon.data.*
import ca.project.android_pokemon.databinding.ActivityMainBinding
import com.google.gson.Gson
import com.google.gson.JsonObject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL


class MainActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding
    private val pokeViewModel: PokeViewModel by viewModels {
        PokeViewModelFactory((application as PokeApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        //shirley-----------------------------call fetch data-------------------------------
//        GlobalScope.launch{
//                var check = checkDB("charmander");
//                if(!check) {
//                    handleThreading("charmander", pokeViewModel, this@MainActivity);
//                }
//            pokeViewModel.updateNewInfo(8, "Mary", 120,"charmander")
//
//        }
////        update level, experience, name in poke_table
//        GlobalScope.launch {
//            pokeViewModel.updateNewInfo(10, "william", 100,"bulbasaur")
//        }

    val navController = findNavController(R.id.nav_host_fragment_content_main)
        appBarConfiguration = AppBarConfiguration(navController.graph)
        setupActionBarWithNavController(navController, appBarConfiguration)

        binding.fab.setOnClickListener { view ->
            Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                .setAction("Action", null).show()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        // Inflate the menu; this adds items to the action bar if it is present.
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        return when (item.itemId) {
            R.id.action_settings -> true
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_main)
        return navController.navigateUp(appBarConfiguration)
                || super.onSupportNavigateUp()
    }

    override fun onSaveInstanceState(outState: Bundle, outPersistentState: PersistableBundle) {
        super.onSaveInstanceState(outState, outPersistentState)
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
    override fun getDefaultViewModelProviderFactory(): PokeViewModelFactory {
        return PokeViewModelFactory((application as PokeApplication).repository)
    }
}