package tp01

/**
 * TP01 — Premiers programmes Kotlin.
 * Lancer : triangle vert à gauche de main(), puis saisir les valeurs dans la console Run.
 */
fun main() {
    while (true) {
        println()
        println("=== TP01 — Premiers programmes Kotlin ===")
        println("1) Exercice 1 — Fiche étudiant")
        println("2) Exercice 2 — Facture")
        println("3) Exercice 3 — Conversion Celsius → Fahrenheit")
        println("0) Quitter")
        print("Choix : ")
        when (readlnOrNull()?.trim()) {
            "1" -> exercice1()
            "2" -> exercice2()
            "3" -> exercice3()
            "0", null -> return
            else -> println("Choix invalide")
        }
    }
}

// Exercice 1 — Fiche étudiant
fun exercice1() {
    val nom = "Alami"
    val prenom = "Salma"
    val filiere = "CI 2"
    var age = 20
    age++
    println("$prenom $nom — $filiere — $age ans")
}

// Exercice 2 — Facture (HT, TVA 20 %, TTC) + bonus : remise de 10 % si HT >= 500 DH
fun exercice2() {
    print("Produit : ")
    val produit = readln()
    print("Prix : ")
    val prix = readln().toDoubleOrNull()
    print("Quantité : ")
    val quantite = readln().toIntOrNull()

    if (prix == null || prix < 0 || quantite == null || quantite <= 0) {
        println("Saisie incorrecte")
        return
    }

    val htBrut = prix * quantite
    val remise = if (htBrut >= 500) htBrut * 0.10 else 0.0 // bonus
    val ht = htBrut - remise
    val tva = ht * 0.20
    val ttc = ht + tva

    println("Produit : $produit")
    println("Prix : ${prix.toString().removeSuffix(".0")}")
    println("Quantité : $quantite")
    if (remise > 0) println("Remise 10 % : -$remise DH")
    println("HT : $ht DH")
    println("TVA : $tva DH")
    println("TTC : $ttc DH")
}

// Exercice 3 — Conversion
fun exercice3() {
    print("Celsius : ")
    val c = readln().toDoubleOrNull()
    if (c == null || !c.isFinite()) {
        println("Saisie incorrecte")
        return
    }
    val f = c * 9.0 / 5.0 + 32
    println("$c °C = $f °F")
}
