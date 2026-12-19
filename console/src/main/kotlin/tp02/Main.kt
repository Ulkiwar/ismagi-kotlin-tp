package tp02

/**
 * TP02 — Structures de contrôle et fonctions.
 */
fun main() {
    while (true) {
        println()
        println("=== TP02 — Structures de contrôle et fonctions ===")
        println("1) Exercice 1 — Mention")
        println("2) Exercice 2 — Table de multiplication")
        println("3) Exercice 3 — Statistiques de notes")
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

// Exercice 1 — Mention
fun mention(note: Double): String {
    return when {
        note >= 16 -> "Très bien"
        note >= 12 -> "Bien"
        note >= 10 -> "Passable"
        else -> "Ajourné"
    }
}

fun exercice1() {
    print("Note (0-20) : ")
    val note = readln().toDoubleOrNull()
    if (note == null || note !in 0.0..20.0) {
        println("Note invalide")
        return
    }
    println(mention(note))
}

// Exercice 2 — Table de multiplication
fun afficherTable(n: Int, decroissant: Boolean = false) {
    val plage = if (decroissant) 10 downTo 1 else 1..10
    for (i in plage) println("$n x $i = ${n.toLong() * i}")
}

fun exercice2() {
    print("Entier : ")
    val n = readln().toIntOrNull() ?: run {
        println("Saisie incorrecte")
        return
    }
    afficherTable(n)
    println("---")
    afficherTable(n, decroissant = true)
}

// Exercice 3 — Statistiques de notes (+ bonus : min / max sans minOrNull / maxOrNull)
fun moyenne(notes: DoubleArray): Double {
    var somme = 0.0
    for (n in notes) somme += n
    return somme / notes.size
}

fun minimum(notes: DoubleArray): Double {
    var min = notes[0]
    for (n in notes) if (n < min) min = n
    return min
}

fun maximum(notes: DoubleArray): Double {
    var max = notes[0]
    for (n in notes) if (n > max) max = n
    return max
}

fun exercice3() {
    val notes = DoubleArray(5)
    for (i in notes.indices) {
        while (true) {
            print("Note ${i + 1} : ")
            val note = readln().toDoubleOrNull()
            if (note != null && note in 0.0..20.0) {
                notes[i] = note
                break
            }
            println("Note invalide")
        }
    }

    var admis = 0
    for (n in notes) if (n >= 10) admis++

    println("Notes : " + notes.joinToString(", ") { if (it % 1.0 == 0.0) it.toInt().toString() else it.toString() })
    println("Moyenne : ${moyenne(notes)}")
    println("Admis : $admis / ${notes.size}")
    println("Minimum : ${minimum(notes)}") // bonus
    println("Maximum : ${maximum(notes)}") // bonus
}
