package br.unipar.projetoteste

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AtletaAdapter(private val atletas: List<Atleta>)
    : RecyclerView.Adapter<AtletaAdapter.AtletaViewHolder>() {

    class AtletaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nomeAtleta: TextView = view.findViewById(R.id.nomeAtleta)
        val posicaoAtleta: TextView = view.findViewById(R.id.posicaoAtleta)
        val periodoAtleta: TextView = view.findViewById(R.id.periodoAtleta)
        val avaliacaoAtleta: TextView = view.findViewById(R.id.avaliacaoAtleta)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AtletaViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_atletas, parent, false)
        return AtletaViewHolder(view)
    }

    override fun onBindViewHolder(holder: AtletaViewHolder, position: Int) {
        val atleta = atletas[position]
        holder.nomeAtleta.text = atleta.nome
        holder.posicaoAtleta.text = atleta.posicao
        holder.periodoAtleta.text = atleta.periodo
        holder.avaliacaoAtleta.text = atleta.avaliacao
    }

    override fun getItemCount(): Int {
        return atletas.size
    }
}