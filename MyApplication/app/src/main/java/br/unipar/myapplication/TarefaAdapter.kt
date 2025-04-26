package br.unipar.myapplication

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.CheckBox
import android.widget.TextView

class TarefaAdapter(
    private val context: Context,
    private val tarefas: MutableList<Tarefa>
) : ArrayAdapter<Tarefa>(context, 0, tarefas) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_tarefa, parent, false)

        val tarefa = tarefas[position]

        // Referencia os componentes do layout
        val tvDescricao = view.findViewById<TextView>(R.id.tvDescricao)
        val tvData = view.findViewById<TextView>(R.id.tvData)
        val cbConcluida = view.findViewById<CheckBox>(R.id.cbConcluida)

        // Define os valores nos componentes
        tvDescricao.text = tarefa.descricao
        tvData.text = tarefa.data
        cbConcluida.isChecked = tarefa.concluida

        // Adiciona um listener para o checkbox
        cbConcluida.setOnCheckedChangeListener { _, isChecked ->
            tarefa.concluida = isChecked
        }

        return view
    }
}