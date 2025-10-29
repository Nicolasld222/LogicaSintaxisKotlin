//Actividad 2

fun convertirTemperatura(celsius: Double): Double {
    return (celsius * 9/5) + 32
}

fun main() {
    print("Ingresa la temperatura en Celsius: ")
    val input = readLine() ?: "0"   // Lee lo que ingresa el usuario
    val celsius = input.toDouble()  // Lo convierte a número

    val fahrenheit = convertirTemperatura(celsius)
    println("$celsius°C equivalen a $fahrenheit°F")
}


