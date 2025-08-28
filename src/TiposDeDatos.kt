fun main() {

    /*Integers
    * -Long
    * -Int
    * -Short
    * -Byte
    * */

    var numberOne : Int = 15;
    var numberTwo : Int = 20;

    /*Floating-point
    * -Double
    * -Float
    * */

    var numberThree : Double = 6.9;
    var numberFour : Double = 4.5;

    /*Characters
    * -String
    * -Char
    * */

    var character : Char = 'H';
    var string : String = "ola Mundo"

    /*Booleans
    * -True
    * -False
    * */

    var llueve : Boolean = true;
    var nublado : Boolean = true;
    var haceFrio : Boolean =  false;

    //Array primitivo

    var arrayPares : IntArray = IntArray(5) { it * 2};

    //Operadores Logicos

    //OR

    if(llueve || haceFrio){

        println("No saldre");
    }

    //AND

    if(nublado && haceFrio){

        println("Seguramente llueva");
    }

    //NOT

    if(!llueve){

        println("saldre, no llovera");
    }


    //template string

    println("${character + string}")

    //llamadas a funciones

    println(sumaInt(numberOne, numberTwo))

    println(dividir(numberOne, numberTwo))

    println(sumaDouble(numberThree, numberFour))


    //recorrer el array

    for (item in arrayPares) {

        println(item);

    }

}

fun sumaInt(num1 : Int, num2 : Int) : Int{

    var result : Int = num1 + num2;

    return result
}

fun sumaDouble (num1 : Double, num2 : Double): Double{

    var result : Double = num1 + num2;

    return result
}


fun dividir(num1 : Int, num2 : Int) : Double{

    var result : Double = num1 / num2.toDouble(); //conversion de tipos

    return result
}


