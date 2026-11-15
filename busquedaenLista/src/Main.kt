//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    /*Declara un ArrayList con nombres de ciudades.
    Pide al usuario que introduzca una ciudad y verifica si existe en la lista usando contains.
    Muestra un mensaje apropiado.*/

    val listaciudad = arrayListOf<String>("Madrid", "Barcelona", "Valencia", "Sevilla", "Bilbao")
    print("Introduce una ciudad para buscar: ")
    var nombre = readln()
    if (listaciudad.contains(nombre)) {
        print("La ciudad $nombre está en la lista")
    }
    else{
        print("La ciudad $nombre no esta en la lista")
    }

}