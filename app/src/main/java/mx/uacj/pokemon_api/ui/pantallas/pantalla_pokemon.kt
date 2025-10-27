package mx.uacj.pokemon_api.ui.pantallas

import android.widget.Space
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mx.uacj.pokemon_api.modelos.Pokemon

@Composable
fun PantallaPokemon(modificador: Modifier = Modifier, pokemon: Pokemon){
    Column(modifier = modificador
        .padding(start = 10.dp, end = 10.dp, top = 10.dp)
        .clip(RoundedCornerShape(16.dp))
        .background(Color((0xFFffdeb3)))
        .padding(start = 10.dp, end = 10.dp, top = 10.dp, bottom = 10.dp)) {
        Text("Nombre: ${pokemon.name}",)


        Row {
            Text("Tipos: ")
            for (tipos in pokemon.types){
                Text("${tipos.type.name} ")
            }
        }


        Text("Stats: ")
        for (estadistica in pokemon.stats){
            Row {
                Text("${estadistica.stat.name}")
                Spacer(Modifier.weight(0.8f))
                Text("${estadistica.base_stat}")
                Spacer(Modifier.weight(0.7f))
                Text("")
                Text("Esfuerzo: ${estadistica.effort}")
            }
        }
    }

}

@Preview
@Composable
fun previsualizacion_PK(){
    //PantallaPokemon()
}