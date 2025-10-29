fun mostrarNombres(lista: List<String>) {
    for (nombre in lista) {
        println(nombre.uppercase())
    }
}

fun main() {
    val nombres = listOf("Sebastian", "Camilo", "Julian", "Nicolás")
    mostrarNombres(nombres)
}