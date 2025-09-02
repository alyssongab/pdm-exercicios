package ex2

fun calcularMedia(notas: List<Int>): Double {
    if (notas.isEmpty()) {
        throw IllegalArgumentException("A lista de notas não pode estar vazia.");
    }

    var soma = 0;
    for (nota in notas) {
        soma += nota;
    }
    return soma.toDouble() / notas.size;
}

fun main() {
    val notasValidas = listOf(8, 7, 9, 6);
    val notasVazias = listOf<Int>();

    println("lista de notas validas");
    try {
        val media = calcularMedia(notasValidas);
        println("A média das notas é: $media");
    } catch (e: IllegalArgumentException) {
        println("Erro a o calcular a média: ${e.message}");
    }

    println("\nlista de notas vazia");
    try {
        val media = calcularMedia(notasVazias);
        println("A média das notas é: $media");
    } catch (e: IllegalArgumentException) {
        println("Erro a o calcular a média: ${e.message}");
    }
}
