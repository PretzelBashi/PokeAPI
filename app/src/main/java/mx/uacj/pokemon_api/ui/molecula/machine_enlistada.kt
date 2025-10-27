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
import mx.uacj.pokemon_api.modelos.Pokemon
import mx.uacj.pokemon_api.modelos.machines.Machine

@Composable
fun MachineLista(machine: Machine, modificador: Modifier = Modifier){
    Column(modificador
        .fillMaxWidth()
        .padding(bottom = 10.dp)
        .clip(RoundedCornerShape(16.dp))
        .background(Color((0xFFdadb95)))
        .padding(10.dp)) {
        Text("Movimiento: ${machine.move.name}")
        Text("Nombre: ${machine.item.name}")
        Text("Version de origen: ${machine.version_group.name}")
    }

}
