fun main(){
//generación de variables:
    var nombre: String = "Ayla"
    var apellido: String = "Petrova"
    val edad: Int = 42
    var acierto: Boolean = true
    var correo: String? = "null"

    lateinit var direccion: String

    //Para encadenar variables
    println("Mi nombre es $nombre y mi apellido es $apellido, y mi nombre tiene ${nombre.length} letras")
    println("Mi correo es ${correo?.length ?: "vacío" }")
    //direccion
    println("Introduce tu nombre")
    var nombreSaludo: String = readln()
    println("Cuantas veces vas a saludar")
    var veces: Int = readln().toInt()
    //saludar() //A esto se le denomina parametros posicionales
    //saludar(nombreSaludo)
    //saludar(nombreSaludo, veces)
    saludar(nombre=nombreSaludo, veces=veces)
    //saludar(nombre=nombreSaludo)
}

//Creacion y llamada de metodos
fun saludar(nombre: String="Anónimo", veces: Int=1): Unit {
    println("Enhorabuena $nombre has completado el programa")
    println("el numero de veces pasado es $veces")

    //Condicional con if
   /* val resultado =
        if (veces > 9){
            5
        } else{
            0
        }

    when(veces){
        1 -> {1}
        2 -> {2}
        in 3..10 -> {5}
        else ->{10}
    }*/
    //Un for desde 0 hasta el numero de veces que pase el usuario por teclado
    /*for ( i in 0 until  veces ){
        println("Enhorabuena $nombre has completado el programa")
    }

    //En decremento
    for ( i in veces downTo  0 ){
        println("Enhorabuena $nombre has completado el programa")
    }*/
    //Esto hace el mismo trabajo que el for. Recorre una coleccion de datos y en cada vuelta ejecuta el mensaje
    (0..veces ).forEach{ println("Enhorabuena $nombre has completado el programa") }
}