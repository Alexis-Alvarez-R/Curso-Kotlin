fun main()
{

    var name1: String = "Maria";
    var name2 : String = "Alexis"

    var password : String = "jsldjfjfff"

    //Invocamos al metodo
    getLongestName(name1, name2);

    validatePassword(password);

}

//Estructura condicional if

fun getLongestName(name1 : String, name2: String) {

    var longestName : String = name1;

    if(name1.length < name2.length){
        longestName = name2;
        println("El nombre de mayor longitud es $longestName");

    }else if(name1.length == name2.length){
        longestName = "Ambos nombres tienen la misma longitud";
        println(longestName);

    }else{
        println("El nombre de mayor longitud es $longestName");
    }

}

// Estructura condicional When

fun validatePassword (pass : String){

    when(pass.length){
        0 -> println("password vacio");
        in 1..7 -> println("password muy poco seguro")
        else -> println("password seguro")

    }
}