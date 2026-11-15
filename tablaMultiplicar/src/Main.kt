//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
   /*Crea una función llamada tablaMultiplicar que reciba un número y
   genere su tabla de multiplicar (del 1 al 10) guardándola en un ArrayList.
   Muestra la tabla formateada.*/
    println("Introduce un numero para ver su tabla de multiplicar: ")
    var num: Int = readln().toInt()
    var resultado = tablaMultiplicar(num)
    println("Tabla del $num: ")

    for (i in 1..10){
        println("$num x $i = ${resultado[i-1]} ")
    }
}

fun tablaMultiplicar (num: Int=0) : ArrayList<Int>{
var multiplicacion: ArrayList<Int> = arrayListOf()
    for(i in 1..10){
        multiplicacion.add(i*num)
    }
    return multiplicacion
}