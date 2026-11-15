fun main(){
    //Crea una función llamada calculadora que reciba dos números y
    //una operación (como String: "suma", "resta", "multiplicacion",
    // "division") y devuelva el resultado. Llama a la función usando parámetros nominales.
    println("Introduce el primer numero")
    var num1: Double = readln().toDouble()
    println("Introduce el segundo numero")
    var num2: Double = readln().toDouble()
    print("Introduce la operación (suma, resta, multiplicacion, division")
    var operacion: String = readln()
    var resultadoTotal: Double = calculadora(num1, num2, operacion)

    println("Resultado: $resultadoTotal")

}








fun calculadora (num1: Double=0.0, num2: Double=0.0, operacion: String?= "vacío"): Double {
    var resultado: Double = 0.0
    when(operacion){
        "suma" -> {resultado = num1 + num2}
        "resta" -> {if (num2>num1){resultado = num2 - num1}
                    else{resultado = num1 - num2}}
        "multiplicacion" -> {resultado = num1 * num2}
        "division" -> {resultado = num1 / num2}
       else -> 0.0
        }
    return resultado
    }




    /*var suma = num1 + num2
    println("La suma es $suma")
    return suma
    var resta = num1 - num2
    println("La resta es $resta")
    return resta
    var multiplicacion = num1 * num2
    println("La multiplicacion es $multiplicacion")
    return multiplicacion
    var division = num1 / num2
    println("La division es $division")
    return division*/

