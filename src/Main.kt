fun main() {
    /*=========================================================================================*/

//Ex 1 Verificando número ímpar:
    val numerosEx1 = arrayOf(1,3,4,5,6,7,8,18,9,23,33,22)
    //statusNumeros(numerosEx1)

    /*=========================================================================================*/

//Ex 2:
    val numerosEx2 = arrayOf(1,3,-10,4,-1,-3,0,2,5,6,7,8,8,9,23,-33,22,0)
    //classificarNumero(numerosEx2)

    /*=========================================================================================*/

//Ex 3:
    //Crie uma variável idade e diga "Criança" caso seja menor de 12, "Adolescente" entre 12 e 17, "Adulto" entre 18 e 59 e "Idoso" se 60 ou mais
    val idades = arrayOf(1,3,4,5,6,7,8,18,9,23,33,22,54,23,25,17,18,86,98)
//    classificarIdade(idades)

//Ex 4:
//    val numerosTabuada = 1..5
//    for (multiplicador in numerosTabuada ){
//        println("Tabuada do $multiplicador")
//        for (multiplicando in 1 ..10 ){
//            println("$multiplicador X $multiplicando = ${multiplicador * multiplicando}")
//        }
//    }

//Ex 5:
//    val numerosSomados = arrayOf(1,3,4,5,6,7,8,18,9,23,33,22,54,23,25,17,18,86,98)
//    println(numerosSomados.sum())

//Ex 6: Exercício de verificar o maior número dentro de um array
    val numerosAleatorios = arrayOf(1,3,4,5,6,7,8,18,9,23,33,22,54,23,25,17,18,86,98,107)
//    val NumMaior = numerosAleatorios.maxOrNull()
//    println("O maior número do array é $NumMaior")

//Ex 7: Crie uma variável numérica e exiba uma contagem regressiva até zero
    val contagemRegressiva = 30
//    for (i in contagemRegressiva downTo 0) {
//        println(i)
//    }

//Ex 8:Dado um array de números, calcule somente a soma dos números pares (ex:
//[1,2,3,4] → 6)
    val numeros = arrayOf(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16)
//    var total = 0
//    for (numero in numeros){
//        if (numero % 2 == 0){
//            total += numero
//        }
//    }
//    println(total)

//    dobrar(30)

//    println(mediaFinal(4.0 , 4.0, 9.0))

//println(calcularFahrenheit(50.0))

}

fun classificarIdade( idades: Array<Int> ) {

    val crianca = 1..12
    val adolescente = 12 ..17
    val adulto = 18..59

    for (idade in idades){
        when (idade) {
            in crianca -> println("É uma criança por ter $idade anos")
            in adolescente -> println("É um adolescente por ter $idade anos")
            in adulto -> println("É um adulto por ter $idade anos")
            else -> println("É um idoso por ter $idade anos")
        }

    }

}

fun classificarNumero(numeros: Array<Int>) : Int{
    for (i in numeros) {
        if (i <0){
            println("o número $i é negativo")
        } else if (i>0){
            println("o número $i é positivo")
        } else {
            println("Esse número é $i ")
        }
    }
    return numeros[0]
}

fun statusNumeros(numeros: Array<Int>): Int {
    for (i in numeros) {

        if (i%2 == 1) {
            println("o número $i é ímpar")
        } else
            println("o número $i é par")
    }
    return numeros[0]
}

fun dobrar(numero: Int){

    return println(numero * 2)

}

fun mediaFinal (nota1 : Double, nota2 : Double, nota3 : Double) : Double{

    return (nota1 + nota2 + nota3) / 3

}

fun calcularFahrenheit (celsius: Double) : Double{
    val  fahrenheit = (celsius * 1.8 + 32)
    return fahrenheit
}