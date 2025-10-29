fun esPar(numero: Int): Boolean {
    return numero % 2 == 0
}

fun main() {
    print("Ingresa un número: ")
    val input = readLine() ?: "0"
    val numero = input.toInt()

    if (esPar(numero)) {
        println("El número $numero es par")
    } else {
        println("El número $numero es impar")
    }
}