package com.ismagi.tp.tp11

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ismagi.tp.R

/** TP11 — RecyclerView : catalogue de produits (Adapter + ViewHolder + LayoutManager). */
class Tp11Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp11)

        val produits = listOf(
            Produit(1, "Clavier", 150.0),
            Produit(2, "Souris", 80.0),
            Produit(3, "Écran", 1200.0),
            Produit(4, "Casque", 200.0)
        )

        val recycler = findViewById<RecyclerView>(R.id.produitsView)
        recycler.layoutManager = LinearLayoutManager(this)
        // Bonus : GridLayoutManager(this, 2) pour comparer avec la liste verticale
        recycler.adapter = ProduitAdapter(produits) { produit ->
            Toast.makeText(this, "${produit.nom} : ${produit.prix} DH", Toast.LENGTH_SHORT).show()
        }
    }
}
