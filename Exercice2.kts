#!/usr/bin/env kotlin
fun factorielle(n: Int): Long {
    require(n >= 0) { "Le nombre doit être positif ou nul." }
    var resultat = 1L
    for (i in 1..n) {
        resultat *= i
    }
    return resultat
}
val nombre = 5
val fact = factorielle(nombre)
println("$nombre! = $fact")