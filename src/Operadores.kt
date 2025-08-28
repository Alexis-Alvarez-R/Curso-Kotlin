fun main(){

    /*Operadores de Asignacion
    * +=
    * -=
    * *=
    * /=
    * */

    var num1 = 10;
    var num2 = 15;

    //Operadores de Incremento y Decremento

    num1++;
    num2--

    println("El resultado de la suma de $num1 y $num2 es: ${suma(num1, num2)}")
    println("El resultado de la resta de $num1 y $num2 es: ${resta(num1, num2)}")
    println("El resultado de la Multiplicacion de $num1 y $num2 es: ${multiplicacion(num1, num2)}")
    println("El resultado de la division de $num1 y $num2 es: ${division(num1, num2)}")

    println("\n")

    if(isPar(num1)){
        println("$num1 Es un numero par")
    }
    else{
        println("$num1 Es un numero impar")

    }

    if(isPar(num2)){
        println("$num2 Es un numero par")
    }
    else{
        println("$num2 Es un numero impar")

    }



}

fun suma(num1:Int, num2:Int) : Int{

    return num1 + num2;

}

fun resta(num1:Int, num2:Int) : Int{
    return num1 - num2;

}

fun multiplicacion(num1:Int, num2:Int) : Int{

    return num1 * num2;

}

fun division(num1:Int, num2:Int) : Double{

    return num1 / num2.toDouble();

}

fun isPar(num : Int): Boolean{

    if(num % 2 == 0){
        return true;
    }

    return false;

}