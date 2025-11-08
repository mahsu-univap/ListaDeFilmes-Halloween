package data

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converters {

    private val gson = Gson()

    //converte as litas e mapas para valores manuseaveis no codigo (lists e maps criados em Movie.kt)
    // Converte List<String> para JSON e vice-versa
    @TypeConverter
    fun fromStringList(list: List<String>?): String {
        return gson.toJson(list ?: emptyList<String>())
    }

    @TypeConverter
    fun toStringList(json: String): List<String> {
        val type = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(json, type)
    }

    // Converte Map<String, Float> para JSON e vice-versa
    @TypeConverter
    fun fromStringFloatMap(map: Map<String, Float>?): String {
        return gson.toJson(map ?: emptyMap<String, Float>())
    }

    @TypeConverter
    fun toStringFloatMap(json: String): Map<String, Float> {
        val type = object : TypeToken<Map<String, Float>>() {}.type
        return gson.fromJson(json, type)
    }
}

