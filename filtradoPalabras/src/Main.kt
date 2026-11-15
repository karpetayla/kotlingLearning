//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    /*Declara un ArrayList con varias palabras.
    Pide al usuario que introduzca un número N y filtra las palabras que tengan más de N caracteres.
    Muestra el resultado ordenado alfabéticamente.*/

    var palabras = arrayListOf<String>("casa", "ordenador", "sol", "programacion", "luz", "tecnologia")
    println("Introduce el numero minimo de caracteres: ")
    var num: Int = readln().toInt()
    var busqueda = palabras.filter { palabra -> palabra.length>num}.sorted()
    busqueda.forEach {
        println("Palabra con mas de $num caracteres (ordenadas): [$it]")
    }

}