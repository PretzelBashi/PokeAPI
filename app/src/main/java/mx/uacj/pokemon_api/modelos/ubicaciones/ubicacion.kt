package mx.uacj.pokemon_api.modelos.ubicaciones

data class ubicacion(
    val id: Int,
    val name: String,
    val region: regiones_region?,
    val game_indices: List<regiones_indices>,
    val areas: List<regiones_areas>,
)