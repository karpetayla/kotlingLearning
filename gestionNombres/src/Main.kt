import kotlin.io.println

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    /*Crea un ArrayList de nombres. Permite al usuario añadir nombres mediante un bucle hasta que escriba "salir".
    Después, muestra todos los nombres en mayúsculas usando map.*/
    var listanombre = arrayListOf<String>()
    var salir: Boolean= false
    println("Introduce un nombre (o 'salir' para terminar): ")

    while (!salir){
        var nombre = readln()
        if (nombre.equals("salir", ignoreCase = true)){
            salir = true
            if (listanombre.isEmpty()){
                println("No hay nombres en la lista todavía")
            }
            else{
                listanombre
                    .map { it.uppercase() }
                    .forEach { println("Nombres en mayúsculas: [$it]") }
            }
        }
        else{
            listanombre.add(nombre)
        }


    }

}