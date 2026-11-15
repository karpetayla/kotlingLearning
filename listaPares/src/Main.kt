//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    /*Declara un ArrayList con 10 números enteros.
      Utiliza la función filter para crear una nueva lista que contenga solo los números pares
     y muéstrala por pantalla.*/
    val listaNumeros = arrayListOf<Int>(1,2,3,4,5,6,7,8,9,10)
    val listaPares = listaNumeros.filter { it -> it%2==0 }
    println("Lista original: $listaNumeros")
    println("Lista numeros pares: $listaPares")
}