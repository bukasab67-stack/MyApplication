#!/usr/bin/env kotlin
fun sum(x: Int, y: Int): Int {
    return x + y
}
fun soustr(x: Int, y: Int): Int {
    return x - y
}
fun multipl(x: Int, y: Int): Int {
    return x * y
}
fun div(x: Int, y: Int): Int {
    return try {
        x / y
    } catch (e: ArithmeticException) {
        println("Erreur : division par zéro impossible")
        0
    }
}
fun calculatrice(x: Int, y: Int, operateur: String): Int {
    return if (operateur == "+") {
        sum(x, y)
    } else if (operateur == "-") {
        soustr(x, y)
    } else if (operateur == "*") {
        multipl(x, y)
    } else if (operateur == "/") {
        div(x, y)
    } else {
        println("Opérande invalide")
        0
    }
}
fun main() {
    println(calculatrice(2,5,"+"))
    println(calculatrice(2,4,"-"))
    println(calculatrice(1,2,"*"))
    println(calculatrice(2,5,"/"))
}
