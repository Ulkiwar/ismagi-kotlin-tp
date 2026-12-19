package com.ismagi.tp.tp07

import com.ismagi.tp.R

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Tp07Activity : AppCompatActivity() {

    companion object {
        private const val CLE_SCORE = "score"
        private const val MAX = 100 // Bonus : le compteur ne dépasse jamais 100
    }

    // Le compteur est dans la classe pour être sauvegardé / restauré
    private var compteur = 0
    private lateinit var txt: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp07)

        txt = findViewById(R.id.txtCompteur)
        val plus = findViewById<Button>(R.id.btnPlus)
        val plus5 = findViewById<Button>(R.id.btnPlus5)
        val moins = findViewById<Button>(R.id.btnMoins)
        val reset = findViewById<Button>(R.id.btnReset)

        // Restauration après rotation
        compteur = savedInstanceState?.getInt(CLE_SCORE) ?: 0
        afficher()

        // Clic : +1
        plus.setOnClickListener {
            ajouter(1)
        }

        // Clic long : +10 (true = événement consommé)
        plus.setOnLongClickListener {
            ajouter(10)
            true
        }

        // Bonus : +5
        plus5.setOnClickListener {
            ajouter(5)
        }

        // −1 sans descendre sous 0
        moins.setOnClickListener {
            compteur = (compteur - 1).coerceAtLeast(0)
            afficher()
        }

        // Réinitialiser + Toast
        reset.setOnClickListener {
            compteur = 0
            afficher()
            Toast.makeText(this, "Compteur réinitialisé", Toast.LENGTH_SHORT).show()
        }
    }

    private fun ajouter(valeur: Int) {
        compteur = (compteur + valeur).coerceAtMost(MAX)
        afficher()
    }

    private fun afficher() {
        txt.text = compteur.toString()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(CLE_SCORE, compteur)
        super.onSaveInstanceState(outState)
    }
}
