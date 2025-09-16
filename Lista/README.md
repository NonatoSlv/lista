# Lista de Compras - Carros

Uma aplicação Android simples desenvolvida em Kotlin que exibe uma lista de carros disponíveis para compra.

## Funcionalidades

- Lista de carros com informações detalhadas
- Interface moderna usando Material Design
- RecyclerView para exibição eficiente da lista
- Dados de exemplo com 12 carros diferentes

## Estrutura do Projeto

### Arquivos Principais

- `Carro.kt` - Modelo de dados para representar um carro
- `MainActivity.kt` - Activity principal com RecyclerView
- `CarroAdapter.kt` - Adapter para gerenciar a lista no RecyclerView
- `activity_main.xml` - Layout da tela principal
- `item_carro.xml` - Layout de cada item da lista

### Informações dos Carros

Cada carro contém:
- Marca
- Modelo
- Ano
- Preço (formatado em reais)
- Cor
- Tipo de combustível

## Como Executar

1. Abra o projeto no Android Studio
2. Sincronize o projeto com os arquivos Gradle
3. Execute o aplicativo em um dispositivo ou emulador Android

## Requisitos

- Android Studio
- SDK Android 24 ou superior
- Kotlin 1.9.0

## Tecnologias Utilizadas

- Kotlin
- Android SDK
- RecyclerView
- Material Design Components
- CardView