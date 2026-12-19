package tp03.ex1

class Etudiant(val nom: String, val prenom: String, val moyenne: Double) {

    // Constructeur secondaire : moyenne initialisée à 0
    constructor(nom: String, prenom: String) : this(nom, prenom, 0.0)

    fun estAdmis() = moyenne >= 10

    fun afficher() {
        val statut = if (estAdmis()) "Admis" else "Ajourné"
        println("$prenom $nom : $moyenne — $statut")
    }
}

fun run() {
    Etudiant("Alami", "Salma", 14.0).afficher()
    Etudiant("Bennani", "Ali").afficher()
}
