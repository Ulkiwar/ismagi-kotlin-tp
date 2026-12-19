package com.ismagi.tp.tp04

import com.ismagi.tp.R

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

/** TP04 — Carte étudiante (conservée telle quelle, ouverte depuis l'accueil). */
class Tp04Activity : AppCompatActivity() {

    fun nomComplet(prenom: String, nom: String): String {
        return "$prenom $nom"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp04)

        val txtNom = findViewById<TextView>(R.id.txtNom)
        txtNom.text = nomComplet("Salma", "Alami")
        Log.d("TP04", "Carte affichée")
    }
}
