package mx.uacj.pokemon_api.repositorio_api

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import mx.uacj.pokemon_api.modelos.Pokemon
import mx.uacj.pokemon_api.modelos.machines.Machine
import mx.uacj.pokemon_api.modelos.ubicaciones.ubicacion
import java.util.Collections.emptyList


class AlmacenDatosPokemon(
    override val pokemones: MutableState<List<Pokemon>> = mutableStateOf(emptyList<Pokemon>())
) :RepositorioPokemones{
}


interface RepositorioPokemones{
    val pokemones: MutableState<List<Pokemon>>
}

class AlmacenDatosUbicaciones(
    override val ubicaciones: MutableState<List<ubicacion>> = mutableStateOf(emptyList<ubicacion>())
) :RepositorioUbicaciones{
}

interface RepositorioUbicaciones{
    val ubicaciones: MutableState<List<ubicacion>>
}

class AlmacenDatosMachines(
    override val machines: MutableState<List<Machine>> = mutableStateOf(emptyList<Machine>())
) :RepositorioMachines{
}

interface RepositorioMachines{
    val machines: MutableState<List<Machine>>
}