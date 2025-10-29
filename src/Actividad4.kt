fun mayorDeTres(a: Int, b: Int, c: Int): Int {
    var mayor = a

    if (b > mayor) {
        mayor = b
    }

    if (c > mayor) {
        mayor = c
    }

    return mayor
}

fun main() {
    println(mayorDeTres(1, 2, 3))
}