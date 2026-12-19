package com.ismagi.tp.tp09

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.ismagi.tp.R

/** TP09 — Écran 2 : affiche « Bienvenue, <nom> » ; Retour ferme l'activité. */
class ProfilActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)

        val nom = intent.getStringExtra("nom") ?: "Étudiant"
        findViewById<TextView>(R.id.txtBienvenue).text = "Bienvenue, $nom"

        findViewById<Button>(R.id.btnRetour).setOnClickListener {
            finish()
        }
    }
}
