
/*Constantes*/

const val heroe = "Batman"

fun main() {

    /*Primer hola mundo*/

    println("Hola mundo");

    /*Declaracion de variables*/

    var nombre: String;
    var edad: Int;

    nombre = "Alexis";
    edad = 22;

    //Template String

    println("Hola mi nombre es: $nombre , mi edad es: $edad y mi superheroe favorito es: $heroe")

    /*Variables read-only*/

    val mensaje = "hola";

    //Concatenacion Normal
    
    val mensajeCompleto = mensaje + " como estas";

    println(mensajeCompleto)

    /*Llamada a la funcion*/

   getHeroes();

}

/*Declaracion de Funciones*/

fun getHeroes(){

    println("Heroes: Iroman, Thor, Hulk, Capitan America , Hawkeye")

}