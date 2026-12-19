package tp03.ex2

class Compte(val titulaire: String, initial: Double) {

    var solde = initial
        private set

    fun deposer(montant: Double) {
        if (montant > 0 && montant.isFinite() && (solde + montant).isFinite()) {
            solde += montant
        }
    }

    fun retirer(montant: Double): Boolean {
        if (montant <= 0 || montant > solde || !montant.isFinite()) return false
        solde -= montant
        return true
    }
}

fun run() {
    val compte = Compte("Salma", 1000.0)
    compte.deposer(200.0)
    compte.retirer(300.0)
    val retraitExcessif = compte.retirer(1000.0)
    println("Solde = ${compte.solde} DH ; retrait supplémentaire : $retraitExcessif")
}
