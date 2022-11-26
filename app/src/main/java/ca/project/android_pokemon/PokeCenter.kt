package ca.project.android_pokemon

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.navigation.Navigation
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ca.project.android_pokemon.data.Pokemon
//import ca.project.android_pokemon.databinding.FragmentChangeTeamBinding
import ca.project.android_pokemon.databinding.FragmentPokeCenterBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import org.json.JSONArray
import org.json.JSONObject

class PokeCenter : Fragment() {


    private var _binding: FragmentPokeCenterBinding? = null
    private lateinit var recyclerView: RecyclerView
    private lateinit var newPokemon: Pokemon
    private var gson = Gson()
    private lateinit var adapter:PokeCenterAdapter
    private var addPokes: ArrayList<Pokemon> = ArrayList()
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    private lateinit var defaultPokemon: Pokemon
    private lateinit var listCurrentPokemon: ArrayList<Pokemon>

    companion object{
        private var jsonData:String? = null
        private var flag:Int = 0;
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentPokeCenterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        listCurrentPokemon = ArrayList<Pokemon>()
        jsonData = arguments?.getString("defaultPokemon")
        var listPokeInTeam = arguments?.getString("listPokes")
        var listPokeInPokeCenter = arguments?.getString("AllPokemon")
        if(listPokeInPokeCenter != null){
            var allPokes = gson.fromJson<ArrayList<Pokemon>>(listPokeInPokeCenter, object : TypeToken<ArrayList<Pokemon>>() {}.type )
            if(allPokes !=null){
                listCurrentPokemon.addAll(allPokes)
            }
        }
        if(jsonData != null){
            var defaultPoke = gson.fromJson<Pokemon>(jsonData, object : TypeToken<Pokemon>() {}.type )
            listCurrentPokemon.add(defaultPoke as Pokemon)
        }
        recyclerView = binding.pokeCenterRecly
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = PokeCenterAdapter(listCurrentPokemon)
        recyclerView.adapter = adapter
        binding.addPokemon.setOnClickListener {
            addPokes = adapter.addToTeam()
            var bundle = Bundle()
            var addPokemon = gson.toJson(addPokes, object : TypeToken<ArrayList<Pokemon>>() {}.type )
            var allPokemon = gson.toJson(listCurrentPokemon, object : TypeToken<ArrayList<Pokemon>>() {}.type )
            bundle.putString("AddPokemon", addPokemon)
            bundle.putString("AllPokemon", allPokemon)

            println("poke center "+addPokemon)

           view.findNavController().navigate(R.id.action_PokeCenter_to_MainMenu, bundle)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
//    companion object {
//        /**
//         * Use this factory method to create a new instance of
//         * this fragment using the provided parameters.
//         *
//         * @param param1 Parameter 1.
//         * @param param2 Parameter 2.
//         * @return A new instance of fragment PokeCenter.
//         */
//        // TODO: Rename and change types and number of parameters
//        @JvmStatic
//        fun newInstance(param1: String, param2: String) =
//            PokeCenter().apply {
//                arguments = Bundle().apply {
//                    putString(ARG_PARAM1, param1)
//                    putString(ARG_PARAM2, param2)
//                }
//            }
//    }
}