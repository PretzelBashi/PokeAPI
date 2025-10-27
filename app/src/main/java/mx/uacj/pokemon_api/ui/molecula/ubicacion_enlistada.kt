package mx.uacj.pokemon_api.ui.molecula

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import mx.uacj.pokemon_api.modelos.ubicaciones.ubicacion

@Composable
fun UbicacionLista(ubicacion: ubicacion, modificador: Modifier = Modifier){
    Column(modificador

        .fillMaxWidth()
        .padding(bottom = 10.dp)
        .clip(RoundedCornerShape(16.dp))
        .background(Color((0xFF87b9ff)))
        .padding(10.dp)
        ) {
        Text("Nombre: ${ubicacion.name}")
        Text("Region: ${ubicacion.region?.name}")

        if (!ubicacion.game_indices.isEmpty()) {
            Text("Generacion: ${ubicacion.game_indices[0].generation.name}")
        } else {
            Text("Generacion: N/A")
        }
    }

}