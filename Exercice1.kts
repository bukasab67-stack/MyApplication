#!/usr/bin/env kotlin
val promotions: MutableMap<String, Int> = mutableMapOf(
    "L1Info" to 350,
    "L2Info" to 200,
    "L3Info" to 100
)

promotions["M1Info"] = 50
promotions["M2Info"] = 35

val cles: List<String> = promotions.keys.toList()
val valeurs: List<Int> = promotions.values.toList()

println("Clés : $cles")
println("Valeurs : $valeurs")
println("Nombre d'items : ${promotions.size}")
println("Nombre de clés : ${cles.size}")
println("Nombre de valeurs : ${valeurs.size}")
