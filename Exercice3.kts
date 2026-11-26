#!/usr/bin/env kotlin
val phrase = "Je suis etudiant en M1 Info a l'Universite de Mbujimayi"

val voyelles = mutableListOf<Char>()
val consonnes = mutableListOf<Char>()

val ensembleVoyelles = setOf('a', 'e', 'i', 'o', 'u', 'y')

for (c in phrase) {
    if (c.isLetter()) {
        val lettre = c.lowercaseChar()
        if (lettre in ensembleVoyelles) {
            voyelles.add(lettre)
        } else {
            consonnes.add(lettre)
        }
    }
}

println("Voyelles : $voyelles")
println("Nombre de voyelles : ${voyelles.size}")

println("Consonnes : $consonnes")
println("Nombre de consonnes : ${consonnes.size}")