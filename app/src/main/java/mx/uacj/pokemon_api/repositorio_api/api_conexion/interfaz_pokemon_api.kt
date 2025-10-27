package mx.uacj.pokemon_api.repositorio_api.api_conexion

import mx.uacj.pokemon_api.modelos.Pokemon
import mx.uacj.pokemon_api.modelos.machines.Machine
import mx.uacj.pokemon_api.modelos.ubicaciones.ubicacion
import retrofit2.http.GET
import retrofit2.http.Path

interface InterfazPokemonAPI{
    ///@POST("/pokemon")

    @GET("pokemon/{id}")
    suspend fun descargar_pokemon(@Path("id") id: Int): Pokemon
}

interface InterfazUbicacionesAPI{
    ///@POST("/pokemon")

    @GET("location/{id}")
    suspend fun descargar_ubicacion(@Path("id") id: Int): ubicacion
}

interface InterfazMachinesAPI{
    ///@POST("/pokemon")

    @GET("machine/{id}")
    suspend fun descargar_machine(@Path("id") id: Int): Machine
}



