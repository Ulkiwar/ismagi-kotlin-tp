package com.ismagi.tp.tp10

import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.ismagi.tp.R

/** TP10 — ListView + BaseAdapter personnalisé (code + effectif par ligne). */
class Tp10Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp10)

        // Étape 2 (liste simple) : ArrayAdapter(this, android.R.layout.simple_list_item_1, listOf("CI 1", "CI 2", "CI 3"))
        // Étapes 3 à 5 : adaptateur personnalisé
        val groupes = listOf(Groupe("CI 1", 28), Groupe("CI 2", 26), Groupe("CI 3", 24))

        val liste = findViewById<ListView>(R.id.groupesView)
        val adapter = GroupeAdapter(this, groupes)
        liste.adapter = adapter

        liste.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(this, "Groupe ${adapter.getItem(position).code}", Toast.LENGTH_SHORT).show()
        }
    }
}
