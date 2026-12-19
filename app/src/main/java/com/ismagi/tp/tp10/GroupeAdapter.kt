package com.ismagi.tp.tp10

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.ismagi.tp.R

data class Groupe(val code: String, val effectif: Int)

class GroupeAdapter(
    private val context: Context,
    private val groupes: List<Groupe>
) : BaseAdapter() {

    // Le holder évite de refaire findViewById à chaque ligne recyclée
    private data class Holder(val code: TextView, val effectif: TextView)

    override fun getCount(): Int = groupes.size
    override fun getItem(position: Int): Groupe = groupes[position]
    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val row: View
        val holder: Holder
        if (convertView == null) {
            row = LayoutInflater.from(context).inflate(R.layout.item_groupe, parent, false)
            holder = Holder(row.findViewById(R.id.txtCode), row.findViewById(R.id.txtEffectif))
            row.tag = holder
        } else {
            row = convertView
            holder = row.tag as Holder
        }
        val groupe = getItem(position)
        holder.code.text = groupe.code
        holder.effectif.text = "Effectif : ${groupe.effectif}"
        return row
    }
}
