package com.example.listacompras

data class Carro(
    val marca: String,
    val modelo: String,
    val ano: Int,
    val preco: Double,
    val cor: String = "Branco",
    val combustivel: String = "Flex"
) {
    fun getPrecoFormatado(): String {
        return "R$ ${String.format("%.2f", preco)}"
    }
    
    fun getDescricaoCompleta(): String {
        return "$marca $modelo $ano"
    }
}