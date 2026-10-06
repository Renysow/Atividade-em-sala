fun main() {
    val notas = listOf(4.5, 7.0, 8.5, 5.0, 9.2, 6.8, 10.0)

    // filter utiliza uma função lambda anônima e o parâmetro implícito 'it'
    val notasAprovadas = notas.filter { it >= 7.0 }

    println("Notas acima da média (>= 7.0):")
    notasAprovadas.forEach { println("Nota: $it") }
}