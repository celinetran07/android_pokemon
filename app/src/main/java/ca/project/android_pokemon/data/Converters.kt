package ca.project.android_pokemon.data

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

/**
 * type converter
 * @author: Shirley Maa
 */

class Converters {
    @TypeConverter
    fun stringToListOfStrings(value: String): List<String> {
        val gson = Gson()
        val listType = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(value, listType)
    }
    @TypeConverter
    fun listToString(list: List<String>): String {
        val gson = Gson()
        return gson.toJson(list)
    }

    @TypeConverter
    fun listOfMoveToString(listOfMove: List<Move>): String {
        val gson = Gson()
        return gson.toJson(listOfMove).toString()
    }

    @TypeConverter
    fun stringToListOfMove(value: String): List<Move> {
        val gson = Gson()
        val listOfMoves = object : TypeToken<List<Move>>() {}.type
        return gson.fromJson(value, listOfMoves)
    }
}