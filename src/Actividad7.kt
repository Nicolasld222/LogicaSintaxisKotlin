fun calcularOperaciones(numeros: List<Int>): Int {
    return numeros
        // 1. Devolver solo los pares (filter)
        .filter { it % 2 == 0 } // 'it' representa cada elemento de la lista.
        // Se queda solo con los que tienen residuo 0 al dividirse por 2.

        // 2. Elevar cada uno al cuadrado (map)
        .map { it * it }        // Transforma cada elemento 'it' en su cuadrado (it * it).

        // 3. Calcular la suma total (sum)
        .sum()                  // Calcula la suma de todos los elementos en la lista resultante.
}

fun main() {
    val listaOriginal = listOf(1, 2, 3, 4, 5, 6)

    val resultado = calcularOperaciones(listaOriginal)

    println("Lista original: $listaOriginal")
    println("--- Pasos de la operación ---")

    // Demostración de los pasos intermedios para mayor claridad:

    // 1. Después de Filter (Pares): [2, 4, 6]
    val pares = listaOriginal.filter { it % 2 == 0 }
    println("1. Solo Pares (filter): $pares")

    // 2. Después de Map (Al Cuadrado): [4, 16, 36]
    val cuadrados = pares.map { it * it }
    println("2. Al Cuadrado (map): $cuadrados")

    // 3. Suma Total: 56
    println("3. Suma Total (sum): $resultado")
}