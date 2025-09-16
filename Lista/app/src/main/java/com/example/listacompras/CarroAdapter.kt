package com.example.listacompras

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CarroAdapter(private val listaCarros: List<Carro>) : RecyclerView.Adapter<CarroAdapter.CarroViewHolder>() {

    class CarroViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvMarcaModelo: TextView = itemView.findViewById(R.id.tvMarcaModelo)
        val tvAno: TextView = itemView.findViewById(R.id.tvAno)
        val tvCor: TextView = itemView.findViewById(R.id.tvCor)
        val tvCombustivel: TextView = itemView.findViewById(R.id.tvCombustivel)
        val tvPreco: TextView = itemView.findViewById(R.id.tvPreco)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarroViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_carro, parent, false)
        return CarroViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarroViewHolder, position: Int) {
        val carro = listaCarros[position]
        
        holder.tvMarcaModelo.text = carro.getDescricaoCompleta()
        holder.tvAno.text = "Ano: ${carro.ano}"
        holder.tvCor.text = "Cor: ${carro.cor}"
        holder.tvCombustivel.text = "Combustível: ${carro.combustivel}"
        holder.tvPreco.text = carro.getPrecoFormatado()
    }

    override fun getItemCount(): Int {
        return listaCarros.size
    }
}