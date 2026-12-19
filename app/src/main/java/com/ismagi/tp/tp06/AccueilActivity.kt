package com.ismagi.tp.tp06

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.ismagi.tp.R
import com.ismagi.tp.tp04.Tp04Activity
import com.ismagi.tp.tp05.Tp05Activity
import com.ismagi.tp.tp07.Tp07Activity
import com.ismagi.tp.tp08.Tp08Activity
import com.ismagi.tp.tp09.Tp09Activity
import com.ismagi.tp.tp10.Tp10Activity
import com.ismagi.tp.tp11.Tp11Activity
import com.ismagi.tp.tp12.Tp12Activity
import com.ismagi.tp.tp13.Tp13Activity
import com.ismagi.tp.tp14.Tp14Activity

/** TP06 — Accueil : seule activité de lancement, ouvre chaque TP par Intent explicite. */
class AccueilActivity : AppCompatActivity() {

    // TP01 à TP03 : exercices console, boutons désactivés dans le XML
    private val destinations = mapOf(
        R.id.btnTp04 to Tp04Activity::class.java,
        R.id.btnTp05 to Tp05Activity::class.java,
        R.id.btnTp07 to Tp07Activity::class.java,
        R.id.btnTp08 to Tp08Activity::class.java,
        R.id.btnTp09 to Tp09Activity::class.java,
        R.id.btnTp10 to Tp10Activity::class.java,
        R.id.btnTp11 to Tp11Activity::class.java,
        R.id.btnTp12 to Tp12Activity::class.java,
        R.id.btnTp13 to Tp13Activity::class.java,
        R.id.btnTp14 to Tp14Activity::class.java
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_accueil)

        for ((id, activite) in destinations) {
            findViewById<Button>(id).setOnClickListener {
                startActivity(Intent(this, activite))
            }
        }
    }
}
