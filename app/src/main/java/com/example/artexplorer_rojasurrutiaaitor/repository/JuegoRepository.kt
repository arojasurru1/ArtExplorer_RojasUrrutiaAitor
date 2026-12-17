package com.example.artexplorer_rojasurrutiaaitor.repository

import com.example.artexplorer_rojasurrutiaaitor.model.Juego
import kotlinx.serialization.json.Json

class JuegoRepository {

    private val jsonParser = Json {
        ignoreUnknownKeys = true
    }
    fun ParseJuegos(jsonString: String): List<Juego>{
        return jsonParser.decodeFromString(jsonString)
    }

}