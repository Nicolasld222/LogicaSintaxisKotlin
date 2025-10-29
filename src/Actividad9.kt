
data class Usuario(val nombre: String, val edad: Int)


fun descripcion(usuario: Usuario): String {
    // Usamos String Templates (plantillas de cadena) para insertar
    // directamente las propiedades del objeto en la cadena.
    return "${usuario.nombre} tiene ${usuario.edad} años."
}

fun main() {
    // Creamos una instancia de la data class
    val juan = Usuario("Juan", 22)
    val maria = Usuario("María", 30)

    println("--- Descripción de Usuarios ---")

    // Llamamos a la función con el objeto 'juan'
    val descripcionJuan = descripcion(juan)
    println(descripcionJuan) // Salida: Juan tiene 22 años.

    // Llamamos a la función con el objeto 'maria'
    val descripcionMaria = descripcion(maria)
    println(descripcionMaria) // Salida: María tiene 30 años.
}