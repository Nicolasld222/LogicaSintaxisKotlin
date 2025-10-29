fun operar(a: Int, b: Int, operacion: (Int, Int) -> Int): Int {
    // Simplemente llamamos a la función pasada como parámetro con los valores a y b
    return operacion(a, b)
}

fun main() {
    val num1 = 15
    val num2 = 7

    println("--- Prueba de la Función 'operar' ---")
    println("Operandos: a = $num1, b = $num2\n")

    // 1. Prueba con SUMA (Lambda: { x, y -> x + y })
    val resultadoSuma = operar(num1, num2) { x, y ->
        x + y
    }
    println("Suma ($num1 + $num2): $resultadoSuma") // Resultado: 22

    // 2. Prueba con RESTA (Lambda: { a, b -> a - b })
    // NOTA: Se pueden usar los nombres de variables a, b o x, y
    val resultadoResta = operar(num1, num2) { a, b ->
        a - b
    }
    println("Resta ($num1 - $num2): $resultadoResta") // Resultado: 8

    // 3. Prueba con MULTIPLICACIÓN (Lambda: { a, b -> a * b })
    val resultadoMultiplicacion = operar(num1, num2) { a, b ->
        a * b
    }
    println("Multiplicación ($num1 * $num2): $resultadoMultiplicacion") // Resultado: 105

    // 4. Prueba con una operación más compleja (e.g., a^2 + b)
    val resultadoCustom = operar(num1, num2) { a, b ->
        a * a + b // 15*15 + 7 = 225 + 7 = 232
    }
    println("Custom (a² + b): $resultadoCustom") // Resultado: 232
}