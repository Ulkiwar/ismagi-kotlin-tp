package tp03.ex3

open class Personne(val nom: String) {
    open fun presentation(): String = nom
}

class Etudiant(nom: String, val filiere: String) : Personne(nom) {
    override fun presentation() = "${super.presentation()} — Étudiant : $filiere"
}

class Formateur(nom: String, val specialite: String) : Personne(nom) {
    override fun presentation() = "${super.presentation()} — Formateur : $specialite"
}

fun run() {
    val personnes: List<Personne> = listOf(
        Etudiant("Salma", "CI 2"),
        Formateur("Yassine", "Informatique")
    )
    for (p in personnes) println(p.presentation())
}
