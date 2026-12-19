package com.ismagi.tp.tp13

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.util.TypedValue
import android.view.View
import kotlin.math.min

/** TP13 — Indicateur circulaire de progression dessiné avec Canvas et Paint. */
class ProgressView(context: Context, attrs: AttributeSet?) : View(context, attrs) {

    // Paint créé une seule fois, en dehors de onDraw
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val bleu = Color.rgb(6, 73, 140)
    private val vert = Color.rgb(30, 140, 70)

    var progression = 0
        set(value) {
            field = value.coerceIn(0, 100)
            contentDescription = "Progression : $field %"
            invalidate()
        }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val density = resources.displayMetrics.density
        val cx = width / 2f
        val cy = height / 2f
        val stroke = 12f * density
        val radius = (min(width, height) / 2f - stroke).coerceAtLeast(0f)

        // Cercle gris
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = stroke
        paint.color = Color.LTGRAY
        canvas.drawCircle(cx, cy, radius, paint)

        // Arc de progression depuis -90° (point supérieur) ; bonus : vert à 100 %
        paint.color = if (progression >= 100) vert else bleu
        canvas.drawArc(
            cx - radius, cy - radius, cx + radius, cy + radius,
            -90f, 360f * progression / 100f, false, paint
        )

        // Texte centré
        paint.style = Paint.Style.FILL
        paint.color = bleu
        paint.textSize = TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_SP, 24f, resources.displayMetrics
        )
        paint.textAlign = Paint.Align.CENTER
        canvas.drawText("$progression %", cx, cy - (paint.ascent() + paint.descent()) / 2f, paint)
    }
}
