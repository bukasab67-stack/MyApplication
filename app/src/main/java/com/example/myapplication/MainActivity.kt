import java.util.HashMap

object Exercice {
    @kotlin.jvm.JvmStatic
    fun main(args: Array<String>) {
        val promotions: MutableMap<String?, Int?> = HashMap<String?, Int?>()
        promotions.put("L1Info", 350)
        promotions.put("L2Info", 200)
        promotions.put("L3Info", 100)
        promotions.put("M1Info", 50)
        promotions.put("M2Info", 35)

        val cles: MutableList<String?> = java.util.ArrayList<String?>(promotions.keys)
        val valeurs: MutableList<Int?> = java.util.ArrayList<Int?>(promotions.values)

        println("Clés (promotions) : " + cles)
        println("Valeurs (effectifs) : " + valeurs)
        println("Nombre d'items dans la Map : " + promotions.size)
        println("Nombre de clés : " + cles.size)
        println("Nombre de valeurs : " + valeurs.size)
    }
}