package com.ismagi.tp.tp08

import android.os.Bundle
import android.util.Patterns
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.ismagi.tp.R

/** TP08 — Formulaire d'inscription et validation. */
class Tp08Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp08)

        // Filières dans le Spinner
        val filieres = listOf("CI 1", "CI 2", "CI 3")
        val spinner = findViewById<Spinner>(R.id.spinnerFiliere)
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, filieres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        val nom = findViewById<EditText>(R.id.editNom)
        val email = findViewById<EditText>(R.id.editEmail)
        val modalite = findViewById<RadioGroup>(R.id.radioModalite)
        val conditions = findViewById<CheckBox>(R.id.checkConditions)

        findViewById<Button>(R.id.btnValider).setOnClickListener {
            val n = nom.text.toString().trim()
            val e = email.text.toString().trim()

            if (n.isBlank()) {
                nom.error = "Nom obligatoire"
                return@setOnClickListener
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(e).matches()) {
                email.error = "E-mail invalide"
                return@setOnClickListener
            }
            if (modalite.checkedRadioButtonId == -1 || !conditions.isChecked) {
                Toast.makeText(
                    this,
                    "Choisir une modalité et accepter les conditions",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            val choix = findViewById<RadioButton>(modalite.checkedRadioButtonId).text
            AlertDialog.Builder(this)
                .setTitle("Inscription validée")
                .setMessage("$n\n$e\n${spinner.selectedItem} — $choix")
                .setPositiveButton("OK", null)
                .show()
        }
    }
}
