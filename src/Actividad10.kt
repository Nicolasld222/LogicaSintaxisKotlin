data class Usuario(val nombre: String, val edad: Int)

fun descripcionUser(usuario: Usuario): String {
    return "${usuario.nombre} tiene ${usuario.edad} años."
}

fun main() {
    val listaUsuarios = listOf(
        Usuario("Ana", 28),
        Usuario("Carlos", 45),
        Usuario("Elena", 19)
    )

    println("--- Listado Textual de Usuarios ---")

    listaUsuarios.forEach { usuario ->
        val textoDescripcion = descripcionUser(usuario)
        println(textoDescripcion)
    }
}