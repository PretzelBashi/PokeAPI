package mx.uacj.pokemon_api.ui.controladores

import android.graphics.Path.Op
import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import mx.uacj.pokemon_api.ui.pantallas.PantallaPrincipal

data class OpcionesMenu(
    val titulo: String,
    val icono: String,
    val ruta: String
)

@Composable
fun OpcionesMenuInferior(
        opciones: List<OpcionesMenu>,
        ruta_actual: String,
        on_click: () -> Unit,
        controlador_navegacion:NavHostController
){
    BottomAppBar {
        Row(horizontalArrangement = Arrangement.SpaceAround, modifier = Modifier.fillMaxSize()) {
            for (opcion in opciones){
                Text(opcion.titulo, modifier = Modifier.clickable {
                    Log.v("NavegacionInferior",opcion.titulo)
                    controlador_navegacion.navigate(opcion.ruta)
                })
            }
        }
    }
}

@Composable
fun MenuPrincipal(){
    val controlador_navegacion_principal = rememberNavController()
    val lista_opciones_menu by remember { mutableStateOf(mutableStateListOf(
        OpcionesMenu("Pokemones","icono","lista_pokemones"),
        OpcionesMenu("Ubicaciones","icono","lista_ubicaciones"),
        OpcionesMenu("Maquinas","icono","lista_machines")
    )) }
    Scaffold(modifier = Modifier.fillMaxSize(),
        bottomBar = {
            OpcionesMenuInferior(
                lista_opciones_menu,
                ruta_actual = "TODO()",
                on_click = {},
                controlador_navegacion = controlador_navegacion_principal
            )
        }
    ) { innerPadding ->
        PantallaPrincipal(modificador = Modifier.padding(innerPadding),controlador_navegacion = controlador_navegacion_principal)
    }
}