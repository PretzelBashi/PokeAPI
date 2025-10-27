package mx.uacj.pokemon_api.ui.pantallas

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import mx.uacj.pokemon_api.modelos.Pokemon
import mx.uacj.pokemon_api.modelos.machines.Machine
import mx.uacj.pokemon_api.modelos.ubicaciones.ubicacion
import mx.uacj.pokemon_api.ui.molecula.MachineLista
import mx.uacj.pokemon_api.ui.molecula.PokemonLista
import mx.uacj.pokemon_api.ui.molecula.UbicacionLista
import mx.uacj.pokemon_api.viewmodels.MachinesViewModel
import mx.uacj.pokemon_api.viewmodels.PokemonesViewModel
import mx.uacj.pokemon_api.viewmodels.UbicacionesViewModel


@Composable
fun PantallaPrincipal(modificador: Modifier = Modifier,
                      controlador_navegacion:NavHostController,
                      controlador_pokemones: PokemonesViewModel = hiltViewModel(),
                      controlador_ubicaciones: UbicacionesViewModel = hiltViewModel(),
                      controlador_machines: MachinesViewModel = hiltViewModel()
) {
    var pokemon_seleccionado by remember { mutableStateOf<Pokemon?>(null) }
    var ubicacion_seleccionada by remember { mutableStateOf<ubicacion?>(null) }
    var machine_seleccionada by remember { mutableStateOf<Machine?>(null) }

    NavHost(navController = controlador_navegacion, startDestination = "lista_pokemones"){
        composable("lista_pokemones") {
            Column(modifier = modificador) {
                Column() {
                    Text("Pokemons cargados: ${controlador_pokemones.pokemones.value.size}")
                }

                Column(modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(start = 30.dp, top = 20.dp, end = 30.dp)) {
                    for (pokemon in controlador_pokemones.pokemones.value) {
                        PokemonLista(pokemon = pokemon, modificador = Modifier.clickable {
                            pokemon_seleccionado = pokemon
                            controlador_navegacion.navigate("pantalla_pokemones")
                        })
                    }
                }
            }
        }
        composable("pantalla_pokemones") {
            PantallaPokemon(modificador = modificador,pokemon = pokemon_seleccionado!!)
        }
        composable("lista_ubicaciones") {
            Column(modifier = modificador) {
                Column() {
                    Text("Ubicaciones cargadas: ${controlador_ubicaciones.ubicaciones.value.size}")
                }

                Column(modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(start = 30.dp, top = 20.dp, end = 30.dp)) {
                    for (ubicacion in controlador_ubicaciones.ubicaciones.value) {
                        UbicacionLista(ubicacion = ubicacion, modificador = Modifier.clickable {
                            ubicacion_seleccionada = ubicacion

                        })
                    }
                }
            }
        }
        composable("lista_machines") {
            Column(modifier = modificador) {
                Column() {
                    Text("Maquinas cargadas: ${controlador_ubicaciones.ubicaciones.value.size}")
                }

                Column(modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(start = 30.dp, top = 20.dp, end = 30.dp)) {
                    for (machine in controlador_machines.machines.value) {
                        MachineLista(machine = machine, modificador = Modifier.clickable {
                            machine_seleccionada = machine

                        })
                    }
                }
            }
        }
    }
}

