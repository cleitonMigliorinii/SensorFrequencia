package br.unipar.myapplication

data class Tarefa(
    val descricao: String,
    val data: String,
    var concluida: Boolean = false
)