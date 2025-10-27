package mx.uacj.pokemon_api.viewmodels

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.toMutableStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import mx.uacj.pokemon_api.modelos.Pokemon
import mx.uacj.pokemon_api.repositorio_api.RepositorioPokemones
import mx.uacj.pokemon_api.repositorio_api.api_conexion.InterfazPokemonAPI
import javax.inject.Inject
import androidx.compose.runtime.State
import mx.uacj.pokemon_api.modelos.machines.Machine
import mx.uacj.pokemon_api.modelos.ubicaciones.ubicacion
import mx.uacj.pokemon_api.repositorio_api.RepositorioMachines
import mx.uacj.pokemon_api.repositorio_api.RepositorioUbicaciones
import mx.uacj.pokemon_api.repositorio_api.api_conexion.InterfazMachinesAPI
import mx.uacj.pokemon_api.repositorio_api.api_conexion.InterfazUbicacionesAPI

@HiltViewModel
class PokemonesViewModel @Inject constructor(
    private val repositorio: RepositorioPokemones,
    private val conexion_server: InterfazPokemonAPI
): ViewModel(){
    private var estado = mutableStateOf("cargando")
    public val pokemones: State<List<Pokemon>> = repositorio.pokemones

    init {
        for(indice_pokemon in 1..100) {
            descargar_pokemon(indice_pokemon)
        }
    }

    fun descargar_pokemon(id: Int){
       var pokemon: Pokemon? = null

        viewModelScope.launch {
            pokemon = conexion_server.descargar_pokemon(id)
            //pokemon_cache = mutableStateOf(pokemon_descargado)
            val lista = repositorio.pokemones.value.toMutableStateList()

            if(pokemon != null) {
                lista.add(pokemon!!)
            }

            repositorio.pokemones.value = lista
        }

        //return pokemon
    }
}

@HiltViewModel
class UbicacionesViewModel @Inject constructor(
    private val repositorio: RepositorioUbicaciones,
    private val conexion_server: InterfazUbicacionesAPI
): ViewModel(){
    private var estado = mutableStateOf("cargando")

    public val ubicaciones: State<List<ubicacion>> = repositorio.ubicaciones



    init {
        for(indice_ubicacion in 1..100) {
            descargar_ubicacion(indice_ubicacion)
        }
    }

    fun descargar_ubicacion(id: Int){
        viewModelScope.launch {
            try {
                val ubicacion = conexion_server.descargar_ubicacion(id)
                val lista = repositorio.ubicaciones.value.toMutableStateList()
                lista.add(ubicacion)
                repositorio.ubicaciones.value = lista
            } catch (e: Exception) {
                Log.e("UbicacionesViewModel", "No se encontró la ubicación $id")
            }
        }
    }
}

@HiltViewModel
class MachinesViewModel @Inject constructor(
    private val repositorio: RepositorioMachines,
    private val conexion_server: InterfazMachinesAPI
): ViewModel(){
    private var estado = mutableStateOf("cargando")

    public val machines: State<List<Machine>> = repositorio.machines



    init {
        for(indice_machine in 1..100) {
            descargar_machine(indice_machine)
        }
    }

    fun descargar_machine(id: Int){
        viewModelScope.launch {
            try {
                val machine = conexion_server.descargar_machine(id)
                val lista = repositorio.machines.value.toMutableStateList()
                lista.add(machine)
                repositorio.machines.value = lista
            } catch (e: Exception) {
                Log.e("UbicacionesViewModel", "No se encontró la Maquina $id")
            }
        }
    }
}

