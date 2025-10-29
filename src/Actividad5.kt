fun clasificarNota(nota: Int): String {
    return when (nota) {
        in 90..100 -> "Excelente"
        in 70..89 -> "Buena"
        in 50..69 -> "Regular"
        else -> "Insuficiente"
    }
}

fun main() {
    print("Ingresa tu nota: ")
    val input = readLine() ?: "0"
    val nota = input.toInt()

    val resultado = clasificarNota(nota)
    println("Tu nota es: $resultado")
}