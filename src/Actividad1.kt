fun main(){
    // Actividad 1
    var edad: Int = 21;
    var decimales: Double = 2.3234;
    var nombre: String = "Mi nombre es nicolas";
    var bandera: Boolean = true;


    println(edad)
    println(decimales)
    println(nombre)
    println(bandera)

    val mensaje : String = nombre + edad + " Mi salario es: "+ decimales + bandera;
    println(mensaje)


    val nombreComp: String = "Nicolas" //inmutable, no se puede remplazar
    var apellidoComp : String ="Londoño"// mutable se puede remplasar
    apellidoComp = "Cambio de apellido"
}