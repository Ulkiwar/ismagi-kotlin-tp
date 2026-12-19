package tp03.ex3bonus

// Bonus : Personne abstraite + méthode abstraite role()
abstract class Personne(val nom: String) {
    abstract fun role(): String
    open fun presentation(): String = "$nom — ${role()}"
}

class Etudiant(nom: String, val filiere: String) : Personne(nom) {
    override fun role() = "Étudiant : $filiere"
}

class Formateur(nom: String, val specialite: String) : Personne(nom) {
    override fun role() = "Formateur : $specialite"
}

fun run() {
    val personnes: List<Personne> = listOf(
        Etudiant("Salma", "CI 2"),
        Formateur("Yassine", "Informatique")
    )
    for (p in personnes) println(p.presentation())
}
