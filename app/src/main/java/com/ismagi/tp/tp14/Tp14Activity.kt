package com.ismagi.tp.tp14

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.ismagi.tp.R

/** TP14 — Stockage local : nom dans SharedPreferences, note dans un fichier interne. */
class Tp14Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp14)

        val prefs = getSharedPreferences("profil", MODE_PRIVATE)
        val nom = findViewById<EditText>(R.id.editNom)
        val note = findViewById<EditText>(R.id.editNote)
        val statut = findViewById<TextView>(R.id.txtStatut)

        // Restauration au démarrage
        nom.setText(prefs.getString("nom", ""))
        try {
            if (fileList().contains("note.txt")) {
                note.setText(openFileInput("note.txt").bufferedReader().use { it.readText() })
            }
        } catch (e: java.io.IOException) {
            statut.text = "Lecture impossible"
        }

        // Enregistrer : fichier d'abord, préférences ensuite ; succès seulement sans exception
        findViewById<Button>(R.id.btnEnregistrer).setOnClickListener {
            try {
                openFileOutput("note.txt", MODE_PRIVATE).bufferedWriter().use {
                    it.write(note.text.toString())
                }
                prefs.edit().putString("nom", nom.text.toString()).apply()
                statut.text = "Enregistré"
            } catch (e: java.io.IOException) {
                statut.text = "Écriture impossible"
            }
        }

        // Effacer : fichier + préférences
        findViewById<Button>(R.id.btnEffacer).setOnClickListener {
            if (fileList().contains("note.txt") && !deleteFile("note.txt")) {
                statut.text = "Effacement impossible"
                return@setOnClickListener
            }
            prefs.edit().clear().apply()
            nom.text.clear()
            note.text.clear()
            statut.text = "Effacé"
        }
    }
}
