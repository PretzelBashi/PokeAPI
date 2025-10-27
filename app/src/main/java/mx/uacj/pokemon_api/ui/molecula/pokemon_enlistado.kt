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

@Composable
fun PokemonLista(pokemon: Pokemon, modificador: Modifier = Modifier){
    Column(modificador
        .fillMaxWidth()
        .padding(bottom = 10.dp)
        .clip(RoundedCornerShape(16.dp))
        .background(Color((0xFFff8f87)))
        .padding(10.dp)) {
        Text("Nombre: ${pokemon.name}")
        Text("Altura: ${pokemon.height}")
        Text("Peso: ${pokemon.weight}")
    }

}