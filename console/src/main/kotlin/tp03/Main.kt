package tp03

/**
 * TP03 — Classes, objets et héritage.
 * Chaque exercice vit dans son propre sous-package (ex1, ex2, ex3, ex3bonus)
 * car les classes Etudiant / Personne y sont définies plusieurs fois.
 */
fun main() {
    while (true) {
        println()
        println("=== TP03 — Classes, objets et héritage ===")
        println("1) Exercice 1 — Etudiant")
        println("2) Exercice 2 — Compte bancaire")
        println("3) Exercice 3 — Personnel ISMAGI")
        println("4) Bonus — Personne abstraite")
        println("0) Quitter")
        print("Choix : ")
        when (readlnOrNull()?.trim()) {
            "1" -> tp03.ex1.run()
            "2" -> tp03.ex2.run()
            "3" -> tp03.ex3.run()
            "4" -> tp03.ex3bonus.run()
            "0", null -> return
            else -> println("Choix invalide")
        }
    }
}
