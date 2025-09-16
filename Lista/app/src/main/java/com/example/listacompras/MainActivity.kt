package com.example.listacompras

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var carroAdapter: CarroAdapter
    private lateinit var listaCarros: List<Carro>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar RecyclerView
        recyclerView = findViewById(R.id.recyclerViewCarros)
        
        // Criar lista de carros de exemplo
        criarListaCarros()
        
        // Configurar adapter e layout manager
        carroAdapter = CarroAdapter(listaCarros)
        recyclerView.adapter = carroAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun criarListaCarros() {
        listaCarros = listOf(
            Carro("Toyota", "Corolla", 2023, 85000.0, "Branco", "Flex"),
            Carro("Honda", "Civic", 2022, 92000.0, "Prata", "Flex"),
            Carro("Volkswagen", "Jetta", 2023, 98000.0, "Preto", "TSI"),
            Carro("Chevrolet", "Onix", 2023, 65000.0, "Vermelho", "Flex"),
            Carro("Hyundai", "HB20", 2022, 58000.0, "Azul", "Flex"),
            Carro("Ford", "Ka", 2023, 52000.0, "Branco", "Flex"),
            Carro("Nissan", "Versa", 2022, 75000.0, "Prata", "Flex"),
            Carro("Renault", "Sandero", 2023, 62000.0, "Cinza", "Flex"),
            Carro("Fiat", "Argo", 2022, 59000.0, "Azul", "Flex"),
            Carro("Jeep", "Compass", 2023, 145000.0, "Preto", "Flex"),
            Carro("BMW", "320i", 2022, 180000.0, "Branco", "Turbo"),
            Carro("Audi", "A3", 2023, 165000.0, "Cinza", "TSI")
        )
    }
}