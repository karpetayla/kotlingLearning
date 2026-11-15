//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    /*Crea dos funciones: celsiusAFahrenheit y fahrenheitACelsius.
    Pide al usuario que introduzca una temperatura y la unidad,
    y muestra la conversión correspondiente.*/

    println("Introduce la temperatura:")
    var num: Double = readln().toDouble()
    println("Introduce la unidad (C/F): ")
    var unidad: String = readln()
    if (unidad == "F"){
        var resultadoTotal: Double = celsiusAFahrenheit(num, unidad)
        println("$resultadoTotal")
    } else if (unidad == "C") {
        var resultadoTotal: Double = fahrenheitACelsius(num, unidad)
        println("$resultadoTotal")
    }
    else{
        println("Error")
    }

}

fun celsiusAFahrenheit (num: Double=0.0, unidad: String?="vacio" ) : Double {
    var resultado: Double = 0.0
    resultado = (num * 9/5) +32
    return resultado
}

fun fahrenheitACelsius (num: Double=0.0, unidad: String="vacio") : Double {
    var resultado: Double = 0.0
    resultado = ((num - 32) * 5/9)
    return resultado
}