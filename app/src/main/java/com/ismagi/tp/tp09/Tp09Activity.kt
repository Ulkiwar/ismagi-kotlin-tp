package com.ismagi.tp.tp09

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.ismagi.tp.R

/** TP09 — Écran 1 : saisie du nom, ouverture de ProfilActivity avec un extra. */
class Tp09Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp09)

        val edit = findViewById<EditText>(R.id.editNom)
        findViewById<Button>(R.id.btnOuvrir).setOnClickListener {
            val nom = edit.text.toString().trim()
            if (nom.isEmpty()) {
                edit.error = "Nom obligatoire"
                return@setOnClickListener
            }
            val intention = Intent(this, ProfilActivity::class.java)
            intention.putExtra("nom", nom)
            startActivity(intention)
        }
    }

    // Observer le cycle de vie : filtrer Logcat avec le tag TP09
    override fun onStart() { super.onStart(); Log.d("TP09", "onStart") }
    override fun onResume() { super.onResume(); Log.d("TP09", "onResume") }
    override fun onPause() { super.onPause(); Log.d("TP09", "onPause") }
    override fun onStop() { super.onStop(); Log.d("TP09", "onStop") }
}
