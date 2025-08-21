fun main(){

    var arrayPares : IntArray = IntArray(5) { it * 2};

    printNumeros(arrayPares)

    printNumerosConWhile()



}

//Bucle for

fun printNumeros(arrayPares : IntArray){

    println("************* BUCLE FOR ****************");


    for ((indice, valor) in arrayPares.withIndex() ){

        println("Indice = $indice  Valor = $valor \n");

    }

}

//Bucle while y Do while

fun printNumerosConWhile (){

    println("************* While ****************");

    var num : Int = 0;

    while(num <= 10){
        println(num)
        num++
    }

    println("************* Do While ****************")

    do{
        println(num);
        num--;
    }while(num >= 0)

}