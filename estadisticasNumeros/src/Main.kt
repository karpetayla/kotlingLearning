//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
/*Crea una función que reciba un ArrayList de números y devuelva tres valores:
la suma total, el promedio y el número mayor.
Usa parámetros de retorno múltiples (con Pair o Triple).*/
    var listanumeros: ArrayList<Double> = arrayListOf(5.0, 12.0, 8.0, 20.0, 3.0, 15.0)
    var suma = 0.0
    var promedio = 0.0
    var mayor = listanumeros[0]
    for (numero in listanumeros) {
        suma = suma + numero
        if (numero > mayor) {
            mayor = numero
        }
    }
    println("Suma total:  $suma")
    promedio = suma / listanumeros.size
    println("Promedio: $promedio")
    println("Número mayor: $mayor")
}