package mx.uacj.pokemon_api.modelos.machines

data class Machine(
    val id: Int,
    val item: machine_item,
    val move: machine_move,
    val version_group: machine_versiones_grupo
)

